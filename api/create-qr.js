export default async function handler(req, res) {
  res.setHeader('Access-Control-Allow-Origin', '*');
  res.setHeader('Access-Control-Allow-Methods', 'POST, OPTIONS');
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type');

  if (req.method === 'OPTIONS') {
    return res.status(200).end();
  }

  if (req.method !== 'POST') {
    return res.status(405).json({ error: 'Method not allowed' });
  }

  try {
    const { name, email, mobile, amount = 599 } = req.body || {};

    if (!email && !mobile) {
      return res.status(400).json({ error: 'Email or mobile is required' });
    }

    const keyId = process.env.RAZORPAY_KEY_ID;
    const keySecret = process.env.RAZORPAY_KEY_SECRET;

    if (!keyId || !keySecret) {
      return res.status(500).json({ error: 'Razorpay API keys are not configured on Vercel' });
    }

    const auth = Buffer.from(`${keyId}:${keySecret}`).toString('base64');
    const cleanEmail = email ? String(email).trim().toLowerCase() : '';
    const cleanMobile = mobile ? String(mobile).replace(/\D/g, '').slice(-10) : '';
    const closeBy = Math.floor(Date.now() / 1000) + 1800;

    const rzpResponse = await fetch('https://api.razorpay.com/v1/payments/qr_codes', {
      method: 'POST',
      headers: {
        'Authorization': `Basic ${auth}`,
        'Content-Type': 'application/json',
      },
      body: JSON.stringify({
        type: 'upi_qr',
        name: 'Gurukul SSC Exam Pro',
        usage: 'single_use',
        fixed_amount: true,
        payment_amount: Math.round(Number(amount) * 100),
        description: 'Gurukul SSC 180-Day Pro Subscription',
        close_by: closeBy,
        notes: {
          name: name || 'Student',
          email: cleanEmail,
          mobile: cleanMobile,
          plan: '180_days_pro',
        },
      }),
    });

    const data = await rzpResponse.json();

    if (!rzpResponse.ok) {
      return res.status(rzpResponse.status).json({
        error: data?.error?.description || 'Failed to create QR code',
      });
    }

    return res.status(200).json({
      qrId: data.id,
      imageUrl: data.image_url,
      closeBy: data.close_by,
    });
  } catch (err) {
    return res.status(500).json({ error: err.message || 'Internal Server Error' });
  }
}
