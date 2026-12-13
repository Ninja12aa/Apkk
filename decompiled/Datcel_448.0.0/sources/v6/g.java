package v6;

import H1.E;
import android.os.SystemClock;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final class g extends E4.g {

    /* renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f17163A = 0;

    /* renamed from: c, reason: collision with root package name */
    public Socket f17164c;

    /* renamed from: d, reason: collision with root package name */
    public InetAddress f17165d;

    /* renamed from: f, reason: collision with root package name */
    public int f17167f;

    /* renamed from: t, reason: collision with root package name */
    public final Y6.f f17168t;

    /* renamed from: w, reason: collision with root package name */
    public E f17171w;

    /* renamed from: e, reason: collision with root package name */
    public int f17166e = 0;

    /* renamed from: u, reason: collision with root package name */
    public f f17169u = null;

    /* renamed from: v, reason: collision with root package name */
    public C1396b f17170v = null;

    /* renamed from: x, reason: collision with root package name */
    public final byte[] f17172x = new byte[128];

    /* renamed from: y, reason: collision with root package name */
    public final Object f17173y = new Object();

    /* renamed from: z, reason: collision with root package name */
    public final ByteArrayOutputStream f17174z = new ByteArrayOutputStream();

    public g(E e9) {
        this.f17167f = 0;
        this.f17168t = null;
        this.f17171w = e9;
        this.f17168t = (Y6.f) e9.f2523f;
        this.f17167f = e9.f2519b;
    }

    @Override // E4.g
    public final synchronized boolean e() {
        try {
            try {
                this.f17171w = null;
                this.f17167f = 0;
                f fVar = this.f17169u;
                if (fVar != null) {
                    fVar.f17160a = false;
                    if (!fVar.isInterrupted()) {
                        this.f17169u.interrupt();
                    }
                    this.f17169u = null;
                }
                C1396b c1396b = this.f17170v;
                if (c1396b != null) {
                    c1396b.f17141b = false;
                    if (!c1396b.isInterrupted()) {
                        this.f17170v.interrupt();
                    }
                    this.f17170v = null;
                }
                OutputStream outputStream = (OutputStream) this.f2063b;
                if (outputStream != null) {
                    outputStream.flush();
                    ((OutputStream) this.f2063b).close();
                }
                InputStream inputStream = (InputStream) this.f2062a;
                if (inputStream != null) {
                    inputStream.close();
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f17174z;
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                Socket socket = this.f17164c;
                if (socket != null) {
                    socket.close();
                    this.f17164c = null;
                }
            } catch (IOException e9) {
                AbstractC1422b.b("g", 5, "Close port error!" + e9.getMessage());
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
        try {
            if (this.f17164c == null || (outputStream = (OutputStream) this.f2063b) == null || bArr == null || bArr.length <= 0) {
                return false;
            }
            outputStream.write(bArr, 0, bArr.length);
            ((OutputStream) this.f2063b).flush();
            return true;
        } catch (IOException e9) {
            AbstractC1422b.b("g", 5, "EthernetPort.class writeDataImmediately method error!" + e9.getMessage());
            if (this.f17168t != null) {
                E2.e.B(new d(this, 4));
            }
            throw e9;
        }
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
        } else if (this.f17168t != null) {
            E2.e.B(new d(this, 3));
        }
    }

    public final int t(int i9) {
        if (i9 == 0) {
            return -1;
        }
        if (((InputStream) this.f2062a) == null) {
            throw new IOException("Please connect Printer first...");
        }
        synchronized (this.f17173y) {
            try {
                if (this.f17174z.size() > 0) {
                    this.f17174z.reset();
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
        if (this.f17170v == null) {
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
            synchronized (this.f17173y) {
                if (i9 == 4) {
                    while (elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            this.f17173y.wait(1000L);
                        } catch (InterruptedException unused2) {
                        }
                    }
                } else {
                    while (this.f17174z.size() == 0 && elapsedRealtime > SystemClock.elapsedRealtime()) {
                        try {
                            this.f17173y.wait(500L);
                        } catch (InterruptedException unused3) {
                        }
                    }
                }
                ByteArrayOutputStream byteArrayOutputStream = this.f17174z;
                if (byteArrayOutputStream != null && byteArrayOutputStream.size() > 0) {
                    i10 = this.f17174z.size();
                    bArr = this.f17174z.toByteArray();
                }
            }
        }
        if (i10 > 0) {
            return D2.e.z(bArr, i9);
        }
        return -1;
    }

    public final void u(int i9) {
        this.f17167f = i9;
        this.f17171w.f2519b = i9;
        if (this.f17168t != null) {
            E2.e.B(new d(this, 2));
        }
    }
}
