package v6;

import H1.E;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.os.SystemClock;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.UUID;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final class c extends E4.g {

    /* renamed from: B, reason: collision with root package name */
    public static final UUID f17143B = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB");

    /* renamed from: A, reason: collision with root package name */
    public final ByteArrayOutputStream f17144A;

    /* renamed from: d, reason: collision with root package name */
    public BluetoothDevice f17146d;

    /* renamed from: e, reason: collision with root package name */
    public BluetoothSocket f17147e;

    /* renamed from: t, reason: collision with root package name */
    public String f17149t;

    /* renamed from: u, reason: collision with root package name */
    public final Y6.f f17150u;

    /* renamed from: v, reason: collision with root package name */
    public int f17151v;

    /* renamed from: w, reason: collision with root package name */
    public final byte[] f17152w;

    /* renamed from: x, reason: collision with root package name */
    public C1396b f17153x;

    /* renamed from: y, reason: collision with root package name */
    public final Object f17154y;

    /* renamed from: z, reason: collision with root package name */
    public E f17155z;

    /* renamed from: c, reason: collision with root package name */
    public BluetoothAdapter f17145c = null;

    /* renamed from: f, reason: collision with root package name */
    public int f17148f = -1;

    public c(E e9) {
        new ArrayList();
        this.f17151v = 0;
        this.f17152w = new byte[128];
        this.f17153x = null;
        this.f17154y = new Object();
        this.f17155z = null;
        this.f17144A = new ByteArrayOutputStream();
        this.f17155z = e9;
        this.f17149t = (String) e9.f2521d;
        this.f17150u = (Y6.f) e9.f2523f;
        this.f17151v = e9.f2519b;
    }

    @Override // E4.g
    public final synchronized boolean e() {
        try {
            try {
                this.f17155z = null;
                this.f17151v = 0;
                if (this.f17145c != null) {
                    this.f17145c = null;
                }
                C1396b c1396b = this.f17153x;
                if (c1396b != null) {
                    c1396b.f17141b = false;
                    c1396b.interrupt();
                    this.f17153x = null;
                }
                BluetoothSocket bluetoothSocket = this.f17147e;
                if (bluetoothSocket != null) {
                    bluetoothSocket.close();
                }
                if (this.f17146d != null) {
                    this.f17146d = null;
                }
                InputStream inputStream = (InputStream) this.f2062a;
                if (inputStream != null) {
                    inputStream.close();
                }
                OutputStream outputStream = (OutputStream) this.f2063b;
                if (outputStream != null) {
                    outputStream.close();
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f17144A;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                this.f17149t = null;
                AbstractC1422b.b("c", 5, "close success");
            } catch (IOException e9) {
                AbstractC1422b.b("c", 5, "close error" + e9);
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    @Override // E4.g
    public final boolean r(byte[] bArr) {
        OutputStream outputStream;
        if (this.f17147e == null || (outputStream = (OutputStream) this.f2063b) == null || bArr == null) {
            return false;
        }
        try {
            outputStream.write(bArr, 0, bArr.length);
            ((OutputStream) this.f2063b).flush();
            return true;
        } catch (IOException e9) {
            Log.e("c", "Exception occur while sending data immediately: ", e9);
            if (this.f17150u != null) {
                E2.e.B(new RunnableC1395a(this, 4));
            }
            throw e9;
        }
    }

    public final int s(int i9) {
        if (i9 == 0) {
            return -1;
        }
        synchronized (this.f17154y) {
            try {
                if (this.f17144A.size() > 0) {
                    this.f17144A.reset();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            r(new byte[]{16, 4, 2});
        } else if (d4 == 1) {
            r(new byte[]{27, 33, 63, 13, 10});
        } else if (d4 == 2) {
            r(new byte[]{27, 104});
        } else if (d4 == 3) {
            r("~HS".getBytes());
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() + 2000;
        byte[] bArr = null;
        int i10 = 0;
        if (this.f17153x == null) {
            do {
                InputStream inputStream = (InputStream) this.f2062a;
                if (inputStream != null && inputStream.available() > 0) {
                    if (bArr == null) {
                        bArr = new byte[((InputStream) this.f2062a).available()];
                    }
                    i10 = ((InputStream) this.f2062a).read(bArr);
                }
                if (i10 > 0) {
                    break;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            } while (elapsedRealtime > SystemClock.elapsedRealtime());
        } else {
            synchronized (this.f17154y) {
                if (i9 == 4) {
                    while (elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            this.f17154y.wait(1000L);
                        } catch (InterruptedException unused2) {
                        }
                    }
                } else {
                    while (this.f17144A.size() == 0 && elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            this.f17154y.wait(500L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f17144A;
                if (byteArrayOutputStream != null && byteArrayOutputStream.size() > 0) {
                    i10 = this.f17144A.size();
                    bArr = this.f17144A.toByteArray();
                }
            }
        }
        if (i10 > 0) {
            return D2.e.z(bArr, i9);
        }
        return -1;
    }

    public final void t() {
        if (this.f17150u != null) {
            E2.e.B(new RunnableC1395a(this, 3));
        }
    }

    public final void u(int i9) {
        this.f17151v = i9;
        this.f17155z.f2519b = i9;
        if (this.f17150u != null) {
            E2.e.B(new RunnableC1395a(this, 2));
        }
    }
}
