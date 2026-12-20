package HTTPClient;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
final class l0 extends InputStream {

    /* renamed from: k, reason: collision with root package name */
    private static boolean f142k = false;

    /* renamed from: a, reason: collision with root package name */
    private x0 f143a;

    /* renamed from: b, reason: collision with root package name */
    private n0 f144b;

    /* renamed from: c, reason: collision with root package name */
    boolean f145c = false;

    /* renamed from: d, reason: collision with root package name */
    private boolean f146d = false;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f147e = null;

    /* renamed from: f, reason: collision with root package name */
    private boolean f148f = false;

    /* renamed from: g, reason: collision with root package name */
    private int f149g = 0;

    /* renamed from: h, reason: collision with root package name */
    private int f150h = 0;

    /* renamed from: i, reason: collision with root package name */
    int f151i = 0;

    /* renamed from: j, reason: collision with root package name */
    private byte[] f152j = new byte[1];

    static {
        try {
            boolean z10 = Boolean.getBoolean("HTTPClient.dontTimeoutRespBody");
            f142k = z10;
            if (z10) {
                b0.c(4, "RspIS: disabling timeouts when reading response body");
            }
        } catch (Exception unused) {
        }
    }

    l0(x0 x0Var, n0 n0Var) {
        this.f143a = x0Var;
        this.f144b = n0Var;
    }

    synchronized void a() {
        this.f146d = true;
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        if (this.f145c) {
            return 0;
        }
        if (this.f147e != null) {
            int i10 = this.f150h;
            int i11 = this.f149g;
            if (i10 - i11 != 0 || !this.f148f) {
                return i10 - i11;
            }
        }
        return this.f143a.c(this.f144b);
    }

    void b(int i10) {
        b0.c(4, "RspIS: Read-all on stream " + hashCode());
        synchronized (this.f144b.f187b) {
            try {
                m0 m0Var = this.f144b.f187b;
                if (!m0Var.f173u) {
                    int i11 = m0Var.f156d;
                    m0Var.f156d = i10;
                    m0Var.getStatusCode();
                    this.f144b.f187b.f156d = i11;
                }
            } finally {
            }
        }
        synchronized (this) {
            byte[] bArr = this.f147e;
            if (bArr == null || this.f148f) {
                try {
                    try {
                        if (this.f145c) {
                            this.f147e = new byte[ModuleDescriptor.MODULE_VERSION];
                            int i12 = 0;
                            do {
                                this.f151i += i12;
                                x0 x0Var = this.f143a;
                                byte[] bArr2 = this.f147e;
                                i12 = x0Var.k(bArr2, 0, bArr2.length, this.f144b, i10);
                            } while (i12 != -1);
                            this.f147e = null;
                        } else {
                            if (bArr == null) {
                                this.f147e = new byte[ModuleDescriptor.MODULE_VERSION];
                                this.f149g = 0;
                                this.f150h = 0;
                            }
                            while (true) {
                                x0 x0Var2 = this.f143a;
                                byte[] bArr3 = this.f147e;
                                int i13 = this.f150h;
                                int k10 = x0Var2.k(bArr3, i13, bArr3.length - i13, this.f144b, i10);
                                if (k10 < 0) {
                                    break;
                                }
                                this.f151i += k10;
                                int i14 = this.f150h + k10;
                                this.f150h = i14;
                                this.f147e = b1.p(this.f147e, i14 + ModuleDescriptor.MODULE_VERSION);
                            }
                        }
                    } catch (IOException unused) {
                        this.f147e = null;
                    }
                    this.f148f = false;
                } catch (InterruptedIOException e10) {
                    this.f148f = true;
                    throw e10;
                }
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (!this.f145c) {
                this.f145c = true;
                if (this.f146d) {
                    if (this.f147e != null) {
                        if (this.f148f) {
                        }
                    }
                    b(this.f144b.f187b.f156d);
                }
                b0.c(4, "RspIS: User closed stream " + hashCode());
                this.f143a.f();
                if (this.f146d) {
                    try {
                        this.f144b.f187b.f155c.k(false);
                    } catch (g0 e10) {
                        throw new IOException(e10.toString());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void finalize() {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        if (read(this.f152j, 0, 1) != 1) {
            return -1;
        }
        return this.f152j[0] & UnsignedBytes.MAX_VALUE;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long j10) {
        try {
            if (this.f145c) {
                return 0L;
            }
            int i10 = this.f150h;
            int i11 = this.f149g;
            int i12 = i10 - i11;
            if (this.f147e == null || (i12 == 0 && this.f148f)) {
                long o10 = this.f143a.o(j10, this.f144b);
                if (this.f144b.f187b.f173u) {
                    this.f151i = (int) (this.f151i + o10);
                }
                return o10;
            }
            long j11 = i12;
            if (j10 > j11) {
                j10 = j11;
            }
            this.f149g = (int) (i11 + j10);
            return j10;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i10, int i11) {
        int k10;
        if (this.f145c) {
            return -1;
        }
        int i12 = this.f150h;
        int i13 = this.f149g;
        int i14 = i12 - i13;
        byte[] bArr2 = this.f147e;
        if (bArr2 != null && (i14 != 0 || !this.f148f)) {
            if (i14 == 0) {
                return -1;
            }
            if (i11 > i14) {
                i11 = i14;
            }
            System.arraycopy(bArr2, i13, bArr, i10, i11);
            this.f149g += i11;
            return i11;
        }
        if (this.f144b.f187b.f170r != 1) {
            b0.c(4, "RspIS: Reading stream " + hashCode());
        }
        if (f142k) {
            n0 n0Var = this.f144b;
            if (n0Var.f187b.f170r != 1) {
                k10 = this.f143a.k(bArr, i10, i11, n0Var, 0);
                if (k10 != -1 && this.f144b.f187b.f173u) {
                    this.f151i += k10;
                }
                return k10;
            }
        }
        x0 x0Var = this.f143a;
        n0 n0Var2 = this.f144b;
        k10 = x0Var.k(bArr, i10, i11, n0Var2, n0Var2.f187b.f156d);
        if (k10 != -1) {
            this.f151i += k10;
        }
        return k10;
    }
}
