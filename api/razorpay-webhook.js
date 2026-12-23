import crypto from "crypto";
import admin from "firebase-admin";

if (!admin.apps.length) {
  const serviceAccount = JSON.parse(process.env.FIREBASE_SERVICE_ACCOUNT_KEY);
  admin.initializeApp({
    credential: admin.credential.cert(serviceAccount),
  });
}

const db = admin.firestore();

export default async function handler(req, res) {
  if (req.method !== "POST") {
    return res.status(405).json({ error: "Method Not Allowed" });
  }

  try {
    const secret = process.env.RAZORPAY_WEBHOOK_SECRET;
    const signature = req.headers["x-razorpay-signature"];
    const bodyString = typeof req.body === "string" ? req.body : JSON.stringify(req.body);

    if (secret && signature) {
      const expectedSignature = crypto
        .createHmac("sha256", secret)
        .update(bodyString)
        .digest("hex");

      if (expectedSignature !== signature) {
        return res.status(400).json({ error: "Invalid signature" });
      }
    }

    const event = typeof req.body === "string" ? JSON.parse(req.body) : req.body;
    const eventType = event.event;

    if (
      eventType === "qr_code.credited" ||
      eventType === "payment.captured" ||
      eventType === "order.paid"
    ) {
      const payment = event.payload?.payment?.entity || {};
      const qrCode = event.payload?.qr_code?.entity || {};
      const order = event.payload?.order?.entity || {};

      // सबसे पहले QR कोड या Payment के notes से असली email और mobile निकालें
      const notes = {
        ...(order.notes || {}),
        ...(payment.notes || {}),
        ...(qrCode.notes || {}),
      };

      let email = (notes.email || payment.email || "").trim().toLowerCase();
      let mobile = (notes.mobile || notes.phone || notes.contact || payment.contact || "")
        .toString()
        .replace(/\D/g, "")
        .slice(-10);

      // Razorpay के डमी (default) email/mobile को हटाएं
      if (email === "void@razorpay.com") email = "";
      if (mobile === "9999999999") mobile = "";

      const now = new Date();
      const expiresAt = new Date(now.getTime() + 180 * 24 * 60 * 60 * 1000).toISOString();

      const subData = {
        isPro: true,
        status: "paid",
        amount: payment.amount ? Math.round(payment.amount / 100) : 299,
        paymentId: payment.id || "",
        email: email || "",
        mobile: mobile || "",
        activatedAt: now.toISOString(),
        expiresAt: expiresAt,
      };

      const writes = [];
      if (email) {
        writes.push(
          db.collection("subscriptions").doc(`email_${email}`).set(subData, { merge: true })
        );
      }
      if (mobile) {
        writes.push(
          db.collection("subscriptions").doc(`mobile_${mobile}`).set(subData, { merge: true })
        );
      }

      if (writes.length > 0) {
        await Promise.all(writes);
      } else {
        console.log("No valid student email/mobile found in notes:", JSON.stringify(notes));
      }
    }

    return res.status(200).json({ status: "ok" });
  } catch (err) {
    console.error("Webhook error:", err);
    return res.status(500).json({ error: err.message });
  }
}
