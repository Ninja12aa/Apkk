package kb;

import com.google.android.gms.common.api.Api;
import com.google.common.primitives.UnsignedBytes;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class x implements h {

    /* renamed from: a, reason: collision with root package name */
    public final f f30281a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f30282b;

    /* renamed from: c, reason: collision with root package name */
    public final d0 f30283c;

    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() {
            x xVar = x.this;
            if (xVar.f30282b) {
                throw new IOException("closed");
            }
            return (int) Math.min(xVar.f30281a.N(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            x.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            x xVar = x.this;
            if (xVar.f30282b) {
                throw new IOException("closed");
            }
            if (xVar.f30281a.N() == 0) {
                x xVar2 = x.this;
                if (xVar2.f30283c.G0(xVar2.f30281a, 8192) == -1) {
                    return -1;
                }
            }
            return x.this.f30281a.readByte() & UnsignedBytes.MAX_VALUE;
        }

        public String toString() {
            return x.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            aa.k.f(bArr, "data");
            if (x.this.f30282b) {
                throw new IOException("closed");
            }
            c.b(bArr.length, i10, i11);
            if (x.this.f30281a.N() == 0) {
                x xVar = x.this;
                if (xVar.f30283c.G0(xVar.f30281a, 8192) == -1) {
                    return -1;
                }
            }
            return x.this.f30281a.read(bArr, i10, i11);
        }
    }

    public x(d0 d0Var) {
        aa.k.f(d0Var, "source");
        this.f30283c = d0Var;
        this.f30281a = new f();
    }

    @Override // kb.h
    public byte[] A0(long j10) {
        M0(j10);
        return this.f30281a.A0(j10);
    }

    @Override // kb.d0
    public long G0(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (!(true ^ this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f30281a.N() == 0 && this.f30283c.G0(this.f30281a, 8192) == -1) {
            return -1L;
        }
        return this.f30281a.G0(fVar, Math.min(j10, this.f30281a.N()));
    }

    @Override // kb.h
    public long H0(i iVar) {
        aa.k.f(iVar, "targetBytes");
        return d(iVar, 0L);
    }

    @Override // kb.h
    public byte[] I() {
        this.f30281a.S0(this.f30283c);
        return this.f30281a.I();
    }

    @Override // kb.h
    public long J0(i iVar) {
        aa.k.f(iVar, "bytes");
        return c(iVar, 0L);
    }

    @Override // kb.h
    public boolean K() {
        if (!this.f30282b) {
            return this.f30281a.K() && this.f30283c.G0(this.f30281a, (long) 8192) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // kb.h
    public void L(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        try {
            M0(j10);
            this.f30281a.L(fVar, j10);
        } catch (EOFException e10) {
            fVar.S0(this.f30281a);
            throw e10;
        }
    }

    @Override // kb.h
    public void M0(long j10) {
        if (!t0(j10)) {
            throw new EOFException();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        if (r4 == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append("Expected leading [0-9] or '-' character but was 0x");
        r2 = ha.b.a(16);
        r2 = ha.b.a(r2);
        r2 = java.lang.Integer.toString(r8, r2);
        aa.k.e(r2, "java.lang.Integer.toStri…(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // kb.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long R() {
        M0(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!t0(j11)) {
                break;
            }
            byte h10 = this.f30281a.h(j10);
            if ((h10 < ((byte) 48) || h10 > ((byte) 57)) && !(j10 == 0 && h10 == ((byte) 45))) {
                break;
            }
            j10 = j11;
        }
        return this.f30281a.R();
    }

    @Override // kb.h
    public String S(long j10) {
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        byte b10 = (byte) 10;
        long b11 = b(b10, 0L, j11);
        if (b11 != -1) {
            return lb.a.c(this.f30281a, b11);
        }
        if (j11 < Long.MAX_VALUE && t0(j11) && this.f30281a.h(j11 - 1) == ((byte) 13) && t0(1 + j11) && this.f30281a.h(j11) == b10) {
            return lb.a.c(this.f30281a, j11);
        }
        f fVar = new f();
        f fVar2 = this.f30281a;
        fVar2.e(fVar, 0L, Math.min(32, fVar2.N()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f30281a.N(), j10) + " content=" + fVar.u().j() + "…");
    }

    @Override // kb.h
    public long T0() {
        byte h10;
        int a10;
        int a11;
        M0(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!t0(i11)) {
                break;
            }
            h10 = this.f30281a.h(i10);
            if ((h10 < ((byte) 48) || h10 > ((byte) 57)) && ((h10 < ((byte) 97) || h10 > ((byte) 102)) && (h10 < ((byte) 65) || h10 > ((byte) 70)))) {
                break;
            }
            i10 = i11;
        }
        if (i10 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
            a10 = ha.b.a(16);
            a11 = ha.b.a(a10);
            String num = Integer.toString(h10, a11);
            aa.k.e(num, "java.lang.Integer.toStri…(this, checkRadix(radix))");
            sb2.append(num);
            throw new NumberFormatException(sb2.toString());
        }
        return this.f30281a.T0();
    }

    @Override // kb.h
    public InputStream V0() {
        return new a();
    }

    public long a(byte b10) {
        return b(b10, 0L, Long.MAX_VALUE);
    }

    public long b(byte b10, long j10, long j11) {
        if (!(!this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (!(0 <= j10 && j11 >= j10)) {
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        while (j10 < j11) {
            long i10 = this.f30281a.i(b10, j10, j11);
            if (i10 != -1) {
                return i10;
            }
            long N = this.f30281a.N();
            if (N >= j11 || this.f30283c.G0(this.f30281a, 8192) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, N);
        }
        return -1L;
    }

    public long c(i iVar, long j10) {
        aa.k.f(iVar, "bytes");
        if (!(!this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long j11 = this.f30281a.j(iVar, j10);
            if (j11 != -1) {
                return j11;
            }
            long N = this.f30281a.N();
            if (this.f30283c.G0(this.f30281a, 8192) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, (N - iVar.t()) + 1);
        }
    }

    @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30282b) {
            return;
        }
        this.f30282b = true;
        this.f30283c.close();
        this.f30281a.a();
    }

    public long d(i iVar, long j10) {
        aa.k.f(iVar, "targetBytes");
        if (!(!this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long k10 = this.f30281a.k(iVar, j10);
            if (k10 != -1) {
                return k10;
            }
            long N = this.f30281a.N();
            if (this.f30283c.G0(this.f30281a, 8192) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, N);
        }
    }

    public boolean e(long j10, i iVar, int i10, int i11) {
        int i12;
        aa.k.f(iVar, "bytes");
        if (!(!this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j10 >= 0 && i10 >= 0 && i11 >= 0 && iVar.t() - i10 >= i11) {
            while (i12 < i11) {
                long j11 = i12 + j10;
                i12 = (t0(1 + j11) && this.f30281a.h(j11) == iVar.e(i10 + i12)) ? i12 + 1 : 0;
            }
            return true;
        }
        return false;
    }

    public int f() {
        M0(4L);
        return this.f30281a.v();
    }

    public short g() {
        M0(2L);
        return this.f30281a.w();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f30282b;
    }

    @Override // kb.h
    public String k0(Charset charset) {
        aa.k.f(charset, "charset");
        this.f30281a.S0(this.f30283c);
        return this.f30281a.k0(charset);
    }

    @Override // kb.h, kb.g
    public f l() {
        return this.f30281a;
    }

    @Override // kb.d0
    public e0 m() {
        return this.f30283c.m();
    }

    @Override // kb.h
    public int o(t tVar) {
        aa.k.f(tVar, "options");
        if (!(!this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            int d10 = lb.a.d(this.f30281a, tVar, true);
            if (d10 != -2) {
                if (d10 != -1) {
                    this.f30281a.skip(tVar.q()[d10].t());
                    return d10;
                }
            } else if (this.f30283c.G0(this.f30281a, 8192) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // kb.h
    public h peek() {
        return q.d(new v(this));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        aa.k.f(byteBuffer, "sink");
        if (this.f30281a.N() == 0 && this.f30283c.G0(this.f30281a, 8192) == -1) {
            return -1;
        }
        return this.f30281a.read(byteBuffer);
    }

    @Override // kb.h
    public byte readByte() {
        M0(1L);
        return this.f30281a.readByte();
    }

    @Override // kb.h
    public void readFully(byte[] bArr) {
        aa.k.f(bArr, "sink");
        try {
            M0(bArr.length);
            this.f30281a.readFully(bArr);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f30281a.N() > 0) {
                f fVar = this.f30281a;
                int read = fVar.read(bArr, i10, (int) fVar.N());
                if (read == -1) {
                    throw new AssertionError();
                }
                i10 += read;
            }
            throw e10;
        }
    }

    @Override // kb.h
    public int readInt() {
        M0(4L);
        return this.f30281a.readInt();
    }

    @Override // kb.h
    public long readLong() {
        M0(8L);
        return this.f30281a.readLong();
    }

    @Override // kb.h
    public short readShort() {
        M0(2L);
        return this.f30281a.readShort();
    }

    @Override // kb.h
    public void skip(long j10) {
        if (!(!this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (j10 > 0) {
            if (this.f30281a.N() == 0 && this.f30283c.G0(this.f30281a, 8192) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j10, this.f30281a.N());
            this.f30281a.skip(min);
            j10 -= min;
        }
    }

    @Override // kb.h
    public f t() {
        return this.f30281a;
    }

    @Override // kb.h
    public boolean t0(long j10) {
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (!(!this.f30282b)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.f30281a.N() < j10) {
            if (this.f30283c.G0(this.f30281a, 8192) == -1) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "buffer(" + this.f30283c + PolyshapeWriter.KEY_ARG_END;
    }

    @Override // kb.h
    public i x(long j10) {
        M0(j10);
        return this.f30281a.x(j10);
    }

    @Override // kb.h
    public String x0() {
        return S(Long.MAX_VALUE);
    }

    @Override // kb.h
    public boolean y(long j10, i iVar) {
        aa.k.f(iVar, "bytes");
        return e(j10, iVar, 0, iVar.t());
    }
}
