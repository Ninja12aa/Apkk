package v6;

import H1.E;
import android.os.SystemClock;
import android.util.Log;
import com.gprinter.utils.SerialPortControl;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i extends E4.g {

    /* renamed from: c, reason: collision with root package name */
    public SerialPortControl f17177c;

    /* renamed from: t, reason: collision with root package name */
    public int f17181t;

    /* renamed from: u, reason: collision with root package name */
    public final Y6.f f17182u;

    /* renamed from: z, reason: collision with root package name */
    public E f17187z;

    /* renamed from: d, reason: collision with root package name */
    public int f17178d = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17179e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17180f = false;

    /* renamed from: v, reason: collision with root package name */
    public final byte[] f17183v = new byte[128];

    /* renamed from: w, reason: collision with root package name */
    public C1396b f17184w = null;

    /* renamed from: x, reason: collision with root package name */
    public final Object f17185x = new Object();

    /* renamed from: y, reason: collision with root package name */
    public final ByteArrayOutputStream f17186y = new ByteArrayOutputStream();

    public i(E e9) {
        this.f17181t = 0;
        this.f17187z = e9;
        this.f17182u = (Y6.f) e9.f2523f;
        this.f17181t = e9.f2519b;
    }

    @Override // E4.g
    public final synchronized boolean e() {
        try {
            try {
                this.f17187z = null;
                this.f17181t = 0;
                C1396b c1396b = this.f17184w;
                if (c1396b != null) {
                    c1396b.f17141b = false;
                    c1396b.interrupt();
                    this.f17184w = null;
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f17186y;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                InputStream inputStream = (InputStream) this.f2062a;
                if (inputStream != null) {
                    inputStream.close();
                }
                OutputStream outputStream = (OutputStream) this.f2063b;
                if (outputStream != null) {
                    outputStream.flush();
                    ((OutputStream) this.f2063b).close();
                }
                SerialPortControl serialPortControl = this.f17177c;
                if (serialPortControl != null) {
                    serialPortControl.close();
                    this.f17177c = null;
                }
                this.f17179e = false;
            } catch (IOException e9) {
                Log.e("i", "Close the steam or serial port error!", e9);
                return false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        android.util.Log.e("i", "Interrupt transmission");
     */
    @Override // E4.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean r(byte[] bArr) {
        ArrayList J8 = D3.c.J(bArr);
        int i9 = 0;
        while (true) {
            try {
                try {
                    if (i9 >= J8.size()) {
                        break;
                    }
                    if (this.f17180f) {
                        Thread.sleep(1000L);
                        Log.e("i", "Waiting to send..");
                    } else {
                        ((OutputStream) this.f2063b).write((byte[]) J8.get(i9), 0, ((byte[]) J8.get(i9)).length);
                        ((OutputStream) this.f2063b).flush();
                        i9++;
                        Thread.sleep(10L);
                    }
                    if (!this.f17179e) {
                        break;
                    }
                } catch (InterruptedException e9) {
                    e9.printStackTrace();
                    if (i9 == J8.size()) {
                        J8.clear();
                        Log.e("i", "send success");
                        return true;
                    }
                }
            } catch (Throwable th) {
                if (i9 != J8.size()) {
                    J8.clear();
                    throw th;
                }
                J8.clear();
                Log.e("i", "send success");
                return true;
            }
        }
        if (i9 == J8.size()) {
            J8.clear();
            Log.e("i", "send success");
            return true;
        }
        J8.clear();
        return false;
    }

    public final void s() {
        if (t(1) != -1) {
            u(1);
            return;
        }
        if (t(3) != -1) {
            u(3);
            return;
        }
        if (t(2) != -1) {
            u(2);
        } else if (t(4) != -1) {
            u(4);
        } else if (this.f17182u != null) {
            E2.e.B(new h(this, 3));
        }
    }

    public final int t(int i9) {
        if (i9 == 0) {
            return -1;
        }
        if (((OutputStream) this.f2063b) == null || ((InputStream) this.f2062a) == null) {
            throw new IOException("Please connect the printer first");
        }
        synchronized (this.f17185x) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = this.f17186y;
                if (byteArrayOutputStream != null && byteArrayOutputStream.size() > 0) {
                    this.f17186y.reset();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            ((OutputStream) this.f2063b).write(new byte[]{16, 4, 2});
        } else if (d4 == 1) {
            ((OutputStream) this.f2063b).write(new byte[]{27, 33, 63, 13, 10});
        } else if (d4 == 2) {
            ((OutputStream) this.f2063b).write(new byte[]{27, 104});
        } else if (d4 == 3) {
            r("~HS".getBytes());
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() + 2000;
        byte[] bArr = null;
        int i10 = 0;
        if (this.f17184w == null) {
            do {
                if (((InputStream) this.f2062a).available() > 0) {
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
            synchronized (this.f17185x) {
                if (i9 == 4) {
                    while (elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            this.f17185x.wait(1000L);
                        } catch (InterruptedException unused2) {
                        }
                    }
                } else {
                    while (this.f17186y.size() == 0 && elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            this.f17185x.wait(500L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream2 = this.f17186y;
                if (byteArrayOutputStream2 != null && byteArrayOutputStream2.size() > 0) {
                    i10 = this.f17186y.size();
                    bArr = this.f17186y.toByteArray();
                }
            }
        }
        if (i10 > 0) {
            return D2.e.z(bArr, i9);
        }
        return -1;
    }

    public final void u(int i9) {
        this.f17181t = i9;
        this.f17187z.f2519b = i9;
        if (this.f17182u != null) {
            E2.e.B(new h(this, 2));
        }
    }
}
