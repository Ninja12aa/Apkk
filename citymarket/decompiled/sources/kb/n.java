package kb;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* loaded from: classes3.dex */
public final class n implements d0 {

    /* renamed from: a, reason: collision with root package name */
    private byte f30254a;

    /* renamed from: b, reason: collision with root package name */
    private final x f30255b;

    /* renamed from: c, reason: collision with root package name */
    private final Inflater f30256c;

    /* renamed from: d, reason: collision with root package name */
    private final o f30257d;

    /* renamed from: e, reason: collision with root package name */
    private final CRC32 f30258e;

    public n(d0 d0Var) {
        aa.k.f(d0Var, "source");
        x xVar = new x(d0Var);
        this.f30255b = xVar;
        Inflater inflater = new Inflater(true);
        this.f30256c = inflater;
        this.f30257d = new o((h) xVar, inflater);
        this.f30258e = new CRC32();
    }

    private final void a(String str, int i10, int i11) {
        if (i11 == i10) {
            return;
        }
        String format = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3));
        aa.k.e(format, "java.lang.String.format(this, *args)");
        throw new IOException(format);
    }

    private final void b() {
        this.f30255b.M0(10L);
        byte h10 = this.f30255b.f30281a.h(3L);
        boolean z10 = ((h10 >> 1) & 1) == 1;
        if (z10) {
            d(this.f30255b.f30281a, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f30255b.readShort());
        this.f30255b.skip(8L);
        if (((h10 >> 2) & 1) == 1) {
            this.f30255b.M0(2L);
            if (z10) {
                d(this.f30255b.f30281a, 0L, 2L);
            }
            long w10 = this.f30255b.f30281a.w();
            this.f30255b.M0(w10);
            if (z10) {
                d(this.f30255b.f30281a, 0L, w10);
            }
            this.f30255b.skip(w10);
        }
        if (((h10 >> 3) & 1) == 1) {
            long a10 = this.f30255b.a((byte) 0);
            if (a10 == -1) {
                throw new EOFException();
            }
            if (z10) {
                d(this.f30255b.f30281a, 0L, a10 + 1);
            }
            this.f30255b.skip(a10 + 1);
        }
        if (((h10 >> 4) & 1) == 1) {
            long a11 = this.f30255b.a((byte) 0);
            if (a11 == -1) {
                throw new EOFException();
            }
            if (z10) {
                d(this.f30255b.f30281a, 0L, a11 + 1);
            }
            this.f30255b.skip(a11 + 1);
        }
        if (z10) {
            a("FHCRC", this.f30255b.g(), (short) this.f30258e.getValue());
            this.f30258e.reset();
        }
    }

    private final void c() {
        a("CRC", this.f30255b.f(), (int) this.f30258e.getValue());
        a("ISIZE", this.f30255b.f(), (int) this.f30256c.getBytesWritten());
    }

    private final void d(f fVar, long j10, long j11) {
        y yVar = fVar.f30232a;
        while (true) {
            aa.k.c(yVar);
            int i10 = yVar.f30288c;
            int i11 = yVar.f30287b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= i10 - i11;
            yVar = yVar.f30291f;
        }
        while (j11 > 0) {
            int min = (int) Math.min(yVar.f30288c - r7, j11);
            this.f30258e.update(yVar.f30286a, (int) (yVar.f30287b + j10), min);
            j11 -= min;
            yVar = yVar.f30291f;
            aa.k.c(yVar);
            j10 = 0;
        }
    }

    @Override // kb.d0
    public long G0(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f30254a == 0) {
            b();
            this.f30254a = (byte) 1;
        }
        if (this.f30254a == 1) {
            long N = fVar.N();
            long G0 = this.f30257d.G0(fVar, j10);
            if (G0 != -1) {
                d(fVar, N, G0);
                return G0;
            }
            this.f30254a = (byte) 2;
        }
        if (this.f30254a == 2) {
            c();
            this.f30254a = (byte) 3;
            if (!this.f30255b.K()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30257d.close();
    }

    @Override // kb.d0
    public e0 m() {
        return this.f30255b.m();
    }
}
