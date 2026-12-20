package HTTPClient;

import HTTPClient.u0;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketException;

/* loaded from: classes.dex */
public class x0 {

    /* renamed from: j, reason: collision with root package name */
    private static u0 f292j;

    /* renamed from: k, reason: collision with root package name */
    private static Object f293k;

    /* renamed from: a, reason: collision with root package name */
    private int f294a;

    /* renamed from: b, reason: collision with root package name */
    private r f295b;

    /* renamed from: c, reason: collision with root package name */
    private e f296c;

    /* renamed from: e, reason: collision with root package name */
    private n0 f298e;

    /* renamed from: h, reason: collision with root package name */
    private long f301h;

    /* renamed from: d, reason: collision with root package name */
    private Socket f297d = null;

    /* renamed from: f, reason: collision with root package name */
    private u0.a f299f = null;

    /* renamed from: i, reason: collision with root package name */
    private int f302i = 0;

    /* renamed from: g, reason: collision with root package name */
    private a0 f300g = new a0();

    class a {

        /* renamed from: a, reason: collision with root package name */
        private final u0 f303a = x0.f292j;

        a() {
        }

        protected void finalize() {
            this.f303a.a();
        }
    }

    static {
        u0 u0Var = new u0(60);
        f292j = u0Var;
        u0Var.start();
        f293k = new a();
    }

    x0(int i10, Socket socket, r rVar) {
        this.f294a = i10;
        this.f295b = rVar;
        i(socket);
    }

    private void d(n0 n0Var) {
        synchronized (this.f300g) {
            try {
                if (n0Var != ((n0) this.f300g.c())) {
                    return;
                }
                b0.c(4, "Demux: Closing stream " + n0Var.f186a.hashCode());
                n0Var.f189d = true;
                this.f300g.e(n0Var);
                if (n0Var == this.f298e) {
                    e(new IOException("Premature end of Keep-Alive"), false);
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void i(Socket socket) {
        b0.c(4, "Demux: Initializing Stream Demultiplexor (" + hashCode() + ")");
        this.f297d = socket;
        this.f296c = new e(socket.getInputStream());
        this.f298e = null;
        this.f301h = -1L;
        u0.a b10 = f292j.b(this);
        this.f299f = b10;
        b10.a();
    }

    private void n(IOException iOException, boolean z10) {
        n0 n0Var = (n0) this.f300g.b();
        o0 o0Var = null;
        o0 o0Var2 = null;
        while (n0Var != null) {
            if (n0Var.f187b.f173u) {
                n0Var.f190e = iOException;
            } else {
                o0 o0Var3 = new o0(iOException.getMessage());
                if (o0Var == null) {
                    o0Var = o0Var3;
                }
                o0Var3.f200a = n0Var.f188c;
                o0Var3.f201b = n0Var.f187b;
                o0Var3.f204e = iOException;
                o0Var3.f205f = z10;
                o0Var3.f202c = o0Var;
                o0Var3.a(o0Var2);
                n0Var.f190e = o0Var3;
                o0Var2 = o0Var3;
            }
            this.f300g.e(n0Var);
            n0Var = (n0) this.f300g.d();
        }
    }

    void a() {
        b0.c(4, "Demux: Aborting socket (" + hashCode() + ")");
        synchronized (this.f300g) {
            try {
                Object b10 = this.f300g.b();
                while (true) {
                    n0 n0Var = (n0) b10;
                    if (n0Var == null) {
                        break;
                    }
                    s sVar = n0Var.f187b.f155c;
                    if (sVar != null) {
                        sVar.l();
                    }
                    if (n0Var.f190e == null) {
                        n0Var.f190e = new IOException("Request aborted by user");
                    }
                    b10 = this.f300g.d();
                }
                Socket socket = this.f297d;
                if (socket != null) {
                    try {
                        try {
                            socket.setSoLinger(false, 0);
                        } catch (NullPointerException unused) {
                        }
                    } catch (SocketException unused2) {
                    }
                    try {
                        this.f296c.close();
                    } catch (IOException unused3) {
                    }
                    try {
                        this.f297d.close();
                    } catch (IOException unused4) {
                    }
                    this.f297d = null;
                    u0.a aVar = this.f299f;
                    if (aVar != null) {
                        aVar.b();
                        this.f299f = null;
                    }
                    this.f295b.f222n.e(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    synchronized int c(n0 n0Var) {
        if (n0Var != null) {
            try {
                IOException iOException = n0Var.f190e;
                if (iOException != null) {
                    iOException.fillInStackTrace();
                    throw n0Var.f190e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (n0Var != null && n0Var.f189d) {
            return 0;
        }
        int available = this.f296c.available();
        if (n0Var == null) {
            return available;
        }
        m0 m0Var = n0Var.f187b;
        switch (m0Var.f170r) {
            case 1:
                return available > 0 ? 1 : 0;
            case 2:
                return 0;
            case 3:
                return available;
            case 4:
                int i10 = m0Var.f169q - n0Var.f186a.f151i;
                if (available >= i10) {
                    available = i10;
                }
                return available;
            case 5:
                return available;
            case 6:
                return available;
            default:
                throw new Error("Internal Error in StreamDemultiplexor: Invalid cd_type " + n0Var.f187b.f170r);
        }
    }

    synchronized void e(IOException iOException, boolean z10) {
        if (this.f297d == null) {
            return;
        }
        b0.c(4, "Demux: Closing all streams and socket (" + hashCode() + ")");
        try {
            this.f296c.close();
        } catch (IOException unused) {
        }
        try {
            this.f297d.close();
        } catch (IOException unused2) {
        }
        this.f297d = null;
        u0.a aVar = this.f299f;
        if (aVar != null) {
            aVar.b();
            this.f299f = null;
        }
        this.f295b.f222n.e(this);
        if (iOException != null) {
            synchronized (this.f300g) {
                n(iOException, z10);
            }
        }
    }

    synchronized void f() {
        n0 n0Var;
        synchronized (this.f300g) {
            Object b10 = this.f300g.b();
            while (true) {
                n0 n0Var2 = (n0) b10;
                if (n0Var2 == null || !n0Var2.f186a.f145c) {
                    break;
                }
                if (n0Var2 == this.f298e) {
                    do {
                        n0Var = (n0) this.f300g.c();
                        this.f300g.e(n0Var);
                    } while (n0Var != n0Var2);
                    e(new IOException("Premature end of Keep-Alive"), false);
                    return;
                }
                b10 = this.f300g.d();
            }
        }
    }

    protected void finalize() {
        e(null, false);
        super.finalize();
    }

    synchronized Socket g() {
        try {
            if (this.f298e != null) {
                return null;
            }
            u0.a aVar = this.f299f;
            if (aVar != null) {
                aVar.a();
            }
            return this.f297d;
        } catch (Throwable th) {
            throw th;
        }
    }

    l0 h(m0 m0Var) {
        n0 n0Var;
        synchronized (this.f300g) {
            try {
                Object b10 = this.f300g.b();
                while (true) {
                    n0Var = (n0) b10;
                    if (n0Var == null || n0Var.f187b == m0Var) {
                        break;
                    }
                    b10 = this.f300g.d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (n0Var != null) {
            return n0Var.f186a;
        }
        return null;
    }

    synchronized void j(m0 m0Var) {
        synchronized (this.f300g) {
            if (this.f300g.c() == null) {
                e(new IOException("Premature end of Keep-Alive"), false);
                return;
            }
            u0.a aVar = this.f299f;
            n0 n0Var = null;
            if (aVar != null) {
                aVar.b();
                this.f299f = null;
            }
            Object b10 = this.f300g.b();
            while (true) {
                n0 n0Var2 = n0Var;
                n0Var = (n0) b10;
                if (n0Var == null) {
                    if (n0Var2 == null) {
                        return;
                    }
                    this.f298e = n0Var2;
                    f();
                    b0.c(4, "Demux: stream " + n0Var2.f186a.hashCode() + " marked for close");
                    return;
                }
                if (n0Var.f187b == m0Var) {
                    this.f298e = n0Var;
                    b0.c(4, "Demux: stream " + m0Var.f157e.hashCode() + " marked for close");
                    f();
                    return;
                }
                if (this.f298e == n0Var) {
                    return;
                } else {
                    b10 = this.f300g.d();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0151, code lost:
    
        if ((r21.f186a.f151i + r0) == r5) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    int k(byte[] bArr, int i10, int i11, n0 n0Var, int i12) {
        int read;
        int i13 = i11;
        IOException iOException = n0Var.f190e;
        if (iOException != null) {
            iOException.fillInStackTrace();
            throw n0Var.f190e;
        }
        int i14 = -1;
        if (n0Var.f189d) {
            return -1;
        }
        while (true) {
            n0 n0Var2 = (n0) this.f300g.c();
            if (n0Var2 == null || n0Var2 == n0Var) {
                break;
            }
            try {
                n0Var2.f186a.b(i12);
            } catch (IOException e10) {
                if (e10 instanceof InterruptedIOException) {
                    throw e10;
                }
                n0Var.f190e.fillInStackTrace();
                throw n0Var.f190e;
            }
        }
        synchronized (this) {
            try {
                IOException iOException2 = n0Var.f190e;
                if (iOException2 != null) {
                    iOException2.fillInStackTrace();
                    throw n0Var.f190e;
                }
                if (n0Var.f187b.f170r != 1) {
                    b0.c(4, "Demux: Reading for stream " + n0Var.f186a.hashCode());
                }
                u0.a aVar = this.f299f;
                if (aVar != null) {
                    aVar.a();
                }
                try {
                    if (i12 != this.f302i) {
                        b0.c(4, "Demux: Setting timeout to " + i12 + " ms");
                        this.f297d.setSoTimeout(i12);
                        this.f302i = i12;
                    }
                    m0 m0Var = n0Var.f187b;
                    switch (m0Var.f170r) {
                        case 1:
                            read = this.f296c.read(bArr, i10, i13);
                            if (read == -1) {
                                throw new EOFException("Premature EOF encountered");
                            }
                            i14 = read;
                            m();
                            break;
                        case 2:
                            d(n0Var);
                            m();
                            break;
                        case 3:
                            read = this.f296c.read(bArr, i10, i13);
                            if (read == -1) {
                                d(n0Var);
                            }
                            i14 = read;
                            m();
                            break;
                        case 4:
                            int i15 = m0Var.f169q;
                            int i16 = n0Var.f186a.f151i;
                            if (i13 > i15 - i16) {
                                i13 = i15 - i16;
                            }
                            read = this.f296c.read(bArr, i10, i13);
                            if (read == -1) {
                                throw new EOFException("Premature EOF encountered");
                            }
                            break;
                        case 5:
                            if (this.f301h == -1) {
                                this.f301h = j.e(this.f296c);
                            }
                            long j10 = this.f301h;
                            if (j10 > 0) {
                                if (i13 > j10) {
                                    i13 = (int) j10;
                                }
                                read = this.f296c.read(bArr, i10, i13);
                                if (read == -1) {
                                    throw new EOFException("Premature EOF encountered");
                                }
                                long j11 = this.f301h - read;
                                this.f301h = j11;
                                if (j11 == 0) {
                                    this.f296c.read();
                                    this.f296c.read();
                                    this.f301h = -1L;
                                }
                                i14 = read;
                                m();
                                break;
                            } else {
                                n0Var.f187b.s(this.f296c);
                                d(n0Var);
                                this.f301h = -1L;
                                m();
                            }
                        case 6:
                            byte[] a10 = n0Var.a(this.f296c);
                            int[] b10 = n0Var.b(this.f296c);
                            read = this.f296c.read(bArr, i10, i13);
                            if (read == -1) {
                                throw new EOFException("Premature EOF encountered");
                            }
                            int c10 = this.f296c.c(a10, b10);
                            if (c10 != -1) {
                                i14 = read - c10;
                                d(n0Var);
                                m();
                                break;
                            }
                            i14 = read;
                            m();
                        default:
                            throw new Error("Internal Error in StreamDemultiplexor: Invalid cd_type " + n0Var.f187b.f170r);
                    }
                } catch (i0 e11) {
                    b0.e(4, "Demux: ", e11);
                    e(new IOException(e11.toString()), true);
                    throw n0Var.f190e;
                } catch (InterruptedIOException e12) {
                    m();
                    throw e12;
                } catch (IOException e13) {
                    b0.e(4, "Demux: ", e13);
                    e(e13, true);
                    throw n0Var.f190e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i14;
    }

    void l(m0 m0Var, k0 k0Var) {
        synchronized (this.f300g) {
            try {
                if (this.f297d == null) {
                    throw new o0();
                }
                this.f300g.a(new n0(m0Var, k0Var, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void m() {
        u0.a aVar = this.f299f;
        if (aVar != null) {
            aVar.c();
        }
    }

    synchronized long o(long j10, n0 n0Var) {
        IOException iOException = n0Var.f190e;
        if (iOException != null) {
            iOException.fillInStackTrace();
            throw n0Var.f190e;
        }
        if (n0Var.f189d) {
            return 0L;
        }
        int i10 = (int) j10;
        int k10 = k(new byte[i10], 0, i10, n0Var, 0);
        if (k10 == -1) {
            return 0L;
        }
        return k10;
    }

    public String toString() {
        String str;
        int i10 = this.f294a;
        if (i10 == 0) {
            str = "HTTP";
        } else if (i10 == 1) {
            str = "HTTPS";
        } else if (i10 == 2) {
            str = "SHTTP";
        } else {
            if (i10 != 3) {
                throw new Error("HTTPClient Internal Error: invalid protocol " + this.f294a);
            }
            str = "HTTP_NG";
        }
        return getClass().getName() + "[Protocol=" + str + "]";
    }
}
