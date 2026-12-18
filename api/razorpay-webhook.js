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
    const bodyString = JSON.stringify(req.body);

    const expectedSignature = crypto
      .createHmac("sha256", secret)
      .update(bodyString)
      .digest("hex");

    if (signature !== expectedSignature) {
      return res.status(400).json({ error: "Invalid signature" });
    }

    const event = req.body.event;
    if (event === "payment.captured") {
      const payment = req.body.payload.payment.entity;
      const email = (payment.email || "").trim().toLowerCase();
      const mobile = (payment.contact || "").replace(/\D/g, "").slice(-10);

      const now = new Date();
      const expiresAt = new Date(now.getTime() + 180 * 24 * 60 * 60 * 1000);

      const data = {
        email,
        mobile,
        amount: payment.amount / 100,
        paymentId: payment.id,
        status: "paid",
        isPro: true,
        activatedAt: now.toISOString(),
        expiresAt: expiresAt.toISOString(),
      };

      if (email) {
        await db.collection("subscriptions").doc(`email_${email}`).set(data, { merge: true });
      }
      if (mobile) {
        await db.collection("subscriptions").doc(`mobile_${mobile}`).set(data, { merge: true });
      }
    }

    return res.status(200).json({ received: true });
  } catch (err) {
    console.error("Webhook Error:", err);
    return res.status(500).json({ error: "Internal Server Error" });
  }
}