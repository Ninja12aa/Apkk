package kb;

import com.google.android.gms.common.api.Api;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import com.medallia.digital.mobilesdk.j3;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class f implements h, g, Cloneable, ByteChannel {

    /* renamed from: a, reason: collision with root package name */
    public y f30232a;

    /* renamed from: b, reason: collision with root package name */
    private long f30233b;

    public static final class a implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        public f f30234a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f30235b;

        /* renamed from: c, reason: collision with root package name */
        private y f30236c;

        /* renamed from: e, reason: collision with root package name */
        public byte[] f30238e;

        /* renamed from: d, reason: collision with root package name */
        public long f30237d = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f30239f = -1;

        /* renamed from: g, reason: collision with root package name */
        public int f30240g = -1;

        public final int a() {
            long j10 = this.f30237d;
            f fVar = this.f30234a;
            aa.k.c(fVar);
            if (!(j10 != fVar.N())) {
                throw new IllegalStateException("no more bytes".toString());
            }
            long j11 = this.f30237d;
            return c(j11 == -1 ? 0L : j11 + (this.f30240g - this.f30239f));
        }

        public final long b(long j10) {
            f fVar = this.f30234a;
            if (fVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (!this.f30235b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
            }
            long N = fVar.N();
            int i10 = 1;
            if (j10 <= N) {
                if (!(j10 >= 0)) {
                    throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                }
                long j11 = N - j10;
                while (true) {
                    if (j11 <= 0) {
                        break;
                    }
                    y yVar = fVar.f30232a;
                    aa.k.c(yVar);
                    y yVar2 = yVar.f30292g;
                    aa.k.c(yVar2);
                    int i11 = yVar2.f30288c;
                    long j12 = i11 - yVar2.f30287b;
                    if (j12 > j11) {
                        yVar2.f30288c = i11 - ((int) j11);
                        break;
                    }
                    fVar.f30232a = yVar2.b();
                    z.b(yVar2);
                    j11 -= j12;
                }
                this.f30236c = null;
                this.f30237d = j10;
                this.f30238e = null;
                this.f30239f = -1;
                this.f30240g = -1;
            } else if (j10 > N) {
                long j13 = j10 - N;
                boolean z10 = true;
                while (j13 > 0) {
                    y X = fVar.X(i10);
                    int min = (int) Math.min(j13, 8192 - X.f30288c);
                    int i12 = X.f30288c + min;
                    X.f30288c = i12;
                    j13 -= min;
                    if (z10) {
                        this.f30236c = X;
                        this.f30237d = N;
                        this.f30238e = X.f30286a;
                        this.f30239f = i12 - min;
                        this.f30240g = i12;
                        z10 = false;
                    }
                    i10 = 1;
                }
            }
            fVar.M(j10);
            return N;
        }

        public final int c(long j10) {
            y yVar;
            f fVar = this.f30234a;
            if (fVar == null) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            if (j10 < -1 || j10 > fVar.N()) {
                aa.x xVar = aa.x.f550a;
                String format = String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{Long.valueOf(j10), Long.valueOf(fVar.N())}, 2));
                aa.k.e(format, "java.lang.String.format(format, *args)");
                throw new ArrayIndexOutOfBoundsException(format);
            }
            if (j10 == -1 || j10 == fVar.N()) {
                this.f30236c = null;
                this.f30237d = j10;
                this.f30238e = null;
                this.f30239f = -1;
                this.f30240g = -1;
                return -1;
            }
            long N = fVar.N();
            y yVar2 = fVar.f30232a;
            y yVar3 = this.f30236c;
            long j11 = 0;
            if (yVar3 != null) {
                long j12 = this.f30237d;
                int i10 = this.f30239f;
                aa.k.c(yVar3);
                long j13 = j12 - (i10 - yVar3.f30287b);
                if (j13 > j10) {
                    yVar = yVar2;
                    yVar2 = this.f30236c;
                    N = j13;
                } else {
                    yVar = this.f30236c;
                    j11 = j13;
                }
            } else {
                yVar = yVar2;
            }
            if (N - j10 > j10 - j11) {
                while (true) {
                    aa.k.c(yVar);
                    int i11 = yVar.f30288c;
                    int i12 = yVar.f30287b;
                    if (j10 < (i11 - i12) + j11) {
                        break;
                    }
                    j11 += i11 - i12;
                    yVar = yVar.f30291f;
                }
            } else {
                while (N > j10) {
                    aa.k.c(yVar2);
                    yVar2 = yVar2.f30292g;
                    aa.k.c(yVar2);
                    N -= yVar2.f30288c - yVar2.f30287b;
                }
                j11 = N;
                yVar = yVar2;
            }
            if (this.f30235b) {
                aa.k.c(yVar);
                if (yVar.f30289d) {
                    y f10 = yVar.f();
                    if (fVar.f30232a == yVar) {
                        fVar.f30232a = f10;
                    }
                    yVar = yVar.c(f10);
                    y yVar4 = yVar.f30292g;
                    aa.k.c(yVar4);
                    yVar4.b();
                }
            }
            this.f30236c = yVar;
            this.f30237d = j10;
            aa.k.c(yVar);
            this.f30238e = yVar.f30286a;
            int i13 = yVar.f30287b + ((int) (j10 - j11));
            this.f30239f = i13;
            int i14 = yVar.f30288c;
            this.f30240g = i14;
            return i14 - i13;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (!(this.f30234a != null)) {
                throw new IllegalStateException("not attached to a buffer".toString());
            }
            this.f30234a = null;
            this.f30236c = null;
            this.f30237d = -1L;
            this.f30238e = null;
            this.f30239f = -1;
            this.f30240g = -1;
        }
    }

    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(f.this.N(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (f.this.N() > 0) {
                return f.this.readByte() & UnsignedBytes.MAX_VALUE;
            }
            return -1;
        }

        public String toString() {
            return f.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i10, int i11) {
            aa.k.f(bArr, "sink");
            return f.this.read(bArr, i10, i11);
        }
    }

    public static final class c extends OutputStream {
        c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return f.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            f.this.writeByte(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            aa.k.f(bArr, "data");
            f.this.write(bArr, i10, i11);
        }
    }

    public static /* synthetic */ a r(f fVar, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = new a();
        }
        return fVar.p(aVar);
    }

    @Override // kb.h
    public byte[] A0(long j10) {
        if (!(j10 >= 0 && j10 <= ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER))) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (N() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    @Override // kb.g
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public f g0(String str) {
        aa.k.f(str, "string");
        return o0(str, 0, str.length());
    }

    public String C(long j10, Charset charset) {
        aa.k.f(charset, "charset");
        if (!(j10 >= 0 && j10 <= ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER))) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f30233b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        y yVar = this.f30232a;
        aa.k.c(yVar);
        int i10 = yVar.f30287b;
        if (i10 + j10 > yVar.f30288c) {
            return new String(A0(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(yVar.f30286a, i10, i11, charset);
        int i12 = yVar.f30287b + i11;
        yVar.f30287b = i12;
        this.f30233b -= j10;
        if (i12 == yVar.f30288c) {
            this.f30232a = yVar.b();
            z.b(yVar);
        }
        return str;
    }

    @Override // kb.g
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public f o0(String str, int i10, int i11) {
        long N;
        long j10;
        aa.k.f(str, "string");
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (!(i11 >= i10)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (!(i11 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + str.length()).toString());
        }
        while (i10 < i11) {
            char charAt = str.charAt(i10);
            if (charAt < 128) {
                y X = X(1);
                byte[] bArr = X.f30286a;
                int i12 = X.f30288c - i10;
                int min = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) charAt;
                while (i13 < min) {
                    char charAt2 = str.charAt(i13);
                    if (charAt2 >= 128) {
                        break;
                    }
                    bArr[i13 + i12] = (byte) charAt2;
                    i13++;
                }
                int i14 = X.f30288c;
                int i15 = (i12 + i13) - i14;
                X.f30288c = i14 + i15;
                M(N() + i15);
                i10 = i13;
            } else {
                if (charAt < 2048) {
                    y X2 = X(2);
                    byte[] bArr2 = X2.f30286a;
                    int i16 = X2.f30288c;
                    bArr2[i16] = (byte) ((charAt >> 6) | 192);
                    bArr2[i16 + 1] = (byte) ((charAt & '?') | 128);
                    X2.f30288c = i16 + 2;
                    N = N();
                    j10 = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    y X3 = X(3);
                    byte[] bArr3 = X3.f30286a;
                    int i17 = X3.f30288c;
                    bArr3[i17] = (byte) ((charAt >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (charAt >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((charAt & '?') | 128);
                    X3.f30288c = i17 + 3;
                    N = N();
                    j10 = 3;
                } else {
                    int i18 = i10 + 1;
                    char charAt3 = i18 < i11 ? str.charAt(i18) : (char) 0;
                    if (charAt > 56319 || 56320 > charAt3 || 57343 < charAt3) {
                        writeByte(63);
                        i10 = i18;
                    } else {
                        int i19 = (((charAt & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        y X4 = X(4);
                        byte[] bArr4 = X4.f30286a;
                        int i20 = X4.f30288c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        X4.f30288c = i20 + 4;
                        M(N() + 4);
                        i10 += 2;
                    }
                }
                M(N + j10);
                i10++;
            }
        }
        return this;
    }

    public f E0(int i10) {
        long N;
        long j10;
        if (i10 < 128) {
            writeByte(i10);
        } else {
            if (i10 < 2048) {
                y X = X(2);
                byte[] bArr = X.f30286a;
                int i11 = X.f30288c;
                bArr[i11] = (byte) ((i10 >> 6) | 192);
                bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
                X.f30288c = i11 + 2;
                N = N();
                j10 = 2;
            } else if (55296 <= i10 && 57343 >= i10) {
                writeByte(63);
            } else if (i10 < 65536) {
                y X2 = X(3);
                byte[] bArr2 = X2.f30286a;
                int i12 = X2.f30288c;
                bArr2[i12] = (byte) ((i10 >> 12) | 224);
                bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
                bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
                X2.f30288c = i12 + 3;
                N = N();
                j10 = 3;
            } else {
                if (i10 > 1114111) {
                    throw new IllegalArgumentException("Unexpected code point: 0x" + kb.c.f(i10));
                }
                y X3 = X(4);
                byte[] bArr3 = X3.f30286a;
                int i13 = X3.f30288c;
                bArr3[i13] = (byte) ((i10 >> 18) | 240);
                bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
                X3.f30288c = i13 + 4;
                N = N();
                j10 = 4;
            }
            M(N + j10);
        }
        return this;
    }

    public String F() {
        return C(this.f30233b, ha.d.f28723b);
    }

    public String G(long j10) {
        return C(j10, ha.d.f28723b);
    }

    @Override // kb.d0
    public long G0(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (N() == 0) {
            return -1L;
        }
        if (j10 > N()) {
            j10 = N();
        }
        fVar.s0(this, j10);
        return j10;
    }

    @Override // kb.h
    public long H0(i iVar) {
        aa.k.f(iVar, "targetBytes");
        return k(iVar, 0L);
    }

    @Override // kb.h
    public byte[] I() {
        return A0(N());
    }

    public int J() {
        int i10;
        int i11;
        int i12;
        if (N() == 0) {
            throw new EOFException();
        }
        byte h10 = h(0L);
        if ((h10 & UnsignedBytes.MAX_POWER_OF_TWO) == 0) {
            i10 = h10 & Ascii.DEL;
            i11 = 1;
            i12 = 0;
        } else if ((h10 & 224) == 192) {
            i10 = h10 & Ascii.US;
            i11 = 2;
            i12 = 128;
        } else if ((h10 & 240) == 224) {
            i10 = h10 & Ascii.SI;
            i11 = 3;
            i12 = 2048;
        } else {
            if ((h10 & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i10 = h10 & 7;
            i11 = 4;
            i12 = 65536;
        }
        long j10 = i11;
        if (N() < j10) {
            throw new EOFException("size < " + i11 + ": " + N() + " (to read code point prefixed 0x" + kb.c.e(h10) + PolyshapeWriter.KEY_ARG_END);
        }
        for (int i13 = 1; i13 < i11; i13++) {
            long j11 = i13;
            byte h11 = h(j11);
            if ((h11 & 192) != 128) {
                skip(j11);
                return 65533;
            }
            i10 = (i10 << 6) | (h11 & 63);
        }
        skip(j10);
        if (i10 > 1114111) {
            return 65533;
        }
        if ((55296 <= i10 && 57343 >= i10) || i10 < i12) {
            return 65533;
        }
        return i10;
    }

    @Override // kb.h
    public long J0(i iVar) {
        aa.k.f(iVar, "bytes");
        return j(iVar, 0L);
    }

    @Override // kb.h
    public boolean K() {
        return this.f30233b == 0;
    }

    @Override // kb.h
    public void L(f fVar, long j10) {
        aa.k.f(fVar, "sink");
        if (N() >= j10) {
            fVar.s0(this, j10);
        } else {
            fVar.s0(this, N());
            throw new EOFException();
        }
    }

    public final void M(long j10) {
        this.f30233b = j10;
    }

    @Override // kb.h
    public void M0(long j10) {
        if (this.f30233b < j10) {
            throw new EOFException();
        }
    }

    public final long N() {
        return this.f30233b;
    }

    public final i O() {
        if (N() <= ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER)) {
            return P((int) N());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + N()).toString());
    }

    public final i P(int i10) {
        if (i10 == 0) {
            return i.f30243d;
        }
        kb.c.b(N(), 0L, i10);
        y yVar = this.f30232a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            aa.k.c(yVar);
            int i14 = yVar.f30288c;
            int i15 = yVar.f30287b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            yVar = yVar.f30291f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        y yVar2 = this.f30232a;
        int i16 = 0;
        while (i11 < i10) {
            aa.k.c(yVar2);
            bArr[i16] = yVar2.f30286a;
            i11 += yVar2.f30288c - yVar2.f30287b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = yVar2.f30287b;
            yVar2.f30289d = true;
            i16++;
            yVar2 = yVar2.f30291f;
        }
        return new a0(bArr, iArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b6 A[EDGE_INSN: B:46:0x00b6->B:40:0x00b6 BREAK  A[LOOP:0: B:4:0x0013->B:45:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    @Override // kb.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long R() {
        if (N() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        long j10 = -7;
        boolean z10 = false;
        long j11 = 0;
        boolean z11 = false;
        do {
            y yVar = this.f30232a;
            aa.k.c(yVar);
            byte[] bArr = yVar.f30286a;
            int i11 = yVar.f30287b;
            int i12 = yVar.f30288c;
            while (i11 < i12) {
                byte b10 = bArr[i11];
                byte b11 = (byte) 48;
                if (b10 >= b11 && b10 <= ((byte) 57)) {
                    int i13 = b11 - b10;
                    if (j11 < -922337203685477580L || (j11 == -922337203685477580L && i13 < j10)) {
                        f writeByte = new f().N0(j11).writeByte(b10);
                        if (!z10) {
                            writeByte.readByte();
                        }
                        throw new NumberFormatException("Number too large: " + writeByte.F());
                    }
                    j11 = (j11 * 10) + i13;
                } else if (b10 == ((byte) 45) && i10 == 0) {
                    j10--;
                    z10 = true;
                } else {
                    if (i10 == 0) {
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + kb.c.e(b10));
                    }
                    z11 = true;
                    if (i11 != i12) {
                        this.f30232a = yVar.b();
                        z.b(yVar);
                    } else {
                        yVar.f30287b = i11;
                    }
                    if (!z11) {
                        break;
                    }
                }
                i11++;
                i10++;
            }
            if (i11 != i12) {
            }
            if (!z11) {
            }
        } while (this.f30232a != null);
        M(N() - i10);
        return z10 ? j11 : -j11;
    }

    @Override // kb.g
    public OutputStream R0() {
        return new c();
    }

    @Override // kb.h
    public String S(long j10) {
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        byte b10 = (byte) 10;
        long i10 = i(b10, 0L, j11);
        if (i10 != -1) {
            return lb.a.c(this, i10);
        }
        if (j11 < N() && h(j11 - 1) == ((byte) 13) && h(j11) == b10) {
            return lb.a.c(this, j11);
        }
        f fVar = new f();
        e(fVar, 0L, Math.min(32, N()));
        throw new EOFException("\\n not found: limit=" + Math.min(N(), j10) + " content=" + fVar.u().j() + (char) 8230);
    }

    @Override // kb.g
    public long S0(d0 d0Var) {
        aa.k.f(d0Var, "source");
        long j10 = 0;
        while (true) {
            long G0 = d0Var.G0(this, 8192);
            if (G0 == -1) {
                return j10;
            }
            j10 += G0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae A[EDGE_INSN: B:39:0x00ae->B:36:0x00ae BREAK  A[LOOP:0: B:4:0x000d->B:38:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6  */
    @Override // kb.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long T0() {
        int i10;
        if (N() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        long j10 = 0;
        boolean z10 = false;
        do {
            y yVar = this.f30232a;
            aa.k.c(yVar);
            byte[] bArr = yVar.f30286a;
            int i12 = yVar.f30287b;
            int i13 = yVar.f30288c;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                byte b11 = (byte) 48;
                if (b10 < b11 || b10 > ((byte) 57)) {
                    byte b12 = (byte) 97;
                    if ((b10 >= b12 && b10 <= ((byte) 102)) || (b10 >= (b12 = (byte) 65) && b10 <= ((byte) 70))) {
                        i10 = (b10 - b12) + 10;
                    } else {
                        if (i11 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + kb.c.e(b10));
                        }
                        z10 = true;
                        if (i12 != i13) {
                            this.f30232a = yVar.b();
                            z.b(yVar);
                        } else {
                            yVar.f30287b = i12;
                        }
                        if (!z10) {
                            break;
                        }
                    }
                } else {
                    i10 = b10 - b11;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new f().p0(j10).writeByte(b10).F());
                }
                j10 = (j10 << 4) | i10;
                i12++;
                i11++;
            }
            if (i12 != i13) {
            }
            if (!z10) {
            }
        } while (this.f30232a != null);
        M(N() - i11);
        return j10;
    }

    @Override // kb.h
    public InputStream V0() {
        return new b();
    }

    public final y X(int i10) {
        if (!(i10 >= 1 && i10 <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        y yVar = this.f30232a;
        if (yVar != null) {
            aa.k.c(yVar);
            y yVar2 = yVar.f30292g;
            aa.k.c(yVar2);
            return (yVar2.f30288c + i10 > 8192 || !yVar2.f30290e) ? yVar2.c(z.c()) : yVar2;
        }
        y c10 = z.c();
        this.f30232a = c10;
        c10.f30292g = c10;
        c10.f30291f = c10;
        return c10;
    }

    @Override // kb.g
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public f q0(i iVar) {
        aa.k.f(iVar, "byteString");
        iVar.A(this, 0, iVar.t());
        return this;
    }

    public final void a() {
        skip(N());
    }

    @Override // kb.g
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public f write(byte[] bArr) {
        aa.k.f(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f clone() {
        return d();
    }

    @Override // kb.g
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public f write(byte[] bArr, int i10, int i11) {
        aa.k.f(bArr, "source");
        long j10 = i11;
        kb.c.b(bArr.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            y X = X(1);
            int min = Math.min(i12 - i10, 8192 - X.f30288c);
            int i13 = i10 + min;
            o9.j.c(bArr, X.f30286a, X.f30288c, i10, i13);
            X.f30288c += min;
            i10 = i13;
        }
        M(N() + j10);
        return this;
    }

    public final long c() {
        long N = N();
        if (N == 0) {
            return 0L;
        }
        y yVar = this.f30232a;
        aa.k.c(yVar);
        y yVar2 = yVar.f30292g;
        aa.k.c(yVar2);
        if (yVar2.f30288c < 8192 && yVar2.f30290e) {
            N -= r3 - yVar2.f30287b;
        }
        return N;
    }

    @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public final f d() {
        f fVar = new f();
        if (N() != 0) {
            y yVar = this.f30232a;
            aa.k.c(yVar);
            y d10 = yVar.d();
            fVar.f30232a = d10;
            d10.f30292g = d10;
            d10.f30291f = d10;
            for (y yVar2 = yVar.f30291f; yVar2 != yVar; yVar2 = yVar2.f30291f) {
                y yVar3 = d10.f30292g;
                aa.k.c(yVar3);
                aa.k.c(yVar2);
                yVar3.c(yVar2.d());
            }
            fVar.M(N());
        }
        return fVar;
    }

    @Override // kb.g
    /* renamed from: d0, reason: merged with bridge method [inline-methods] */
    public f writeByte(int i10) {
        y X = X(1);
        byte[] bArr = X.f30286a;
        int i11 = X.f30288c;
        X.f30288c = i11 + 1;
        bArr[i11] = (byte) i10;
        M(N() + 1);
        return this;
    }

    public final f e(f fVar, long j10, long j11) {
        aa.k.f(fVar, "out");
        kb.c.b(N(), j10, j11);
        if (j11 != 0) {
            fVar.M(fVar.N() + j11);
            y yVar = this.f30232a;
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
                aa.k.c(yVar);
                y d10 = yVar.d();
                int i12 = d10.f30287b + ((int) j10);
                d10.f30287b = i12;
                d10.f30288c = Math.min(i12 + ((int) j11), d10.f30288c);
                y yVar2 = fVar.f30232a;
                if (yVar2 == null) {
                    d10.f30292g = d10;
                    d10.f30291f = d10;
                    fVar.f30232a = d10;
                } else {
                    aa.k.c(yVar2);
                    y yVar3 = yVar2.f30292g;
                    aa.k.c(yVar3);
                    yVar3.c(d10);
                }
                j11 -= d10.f30288c - d10.f30287b;
                yVar = yVar.f30291f;
                j10 = 0;
            }
        }
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (N() == fVar.N()) {
                if (N() == 0) {
                    return true;
                }
                y yVar = this.f30232a;
                aa.k.c(yVar);
                y yVar2 = fVar.f30232a;
                aa.k.c(yVar2);
                int i10 = yVar.f30287b;
                int i11 = yVar2.f30287b;
                long j10 = 0;
                while (j10 < N()) {
                    long min = Math.min(yVar.f30288c - i10, yVar2.f30288c - i11);
                    long j11 = 0;
                    while (j11 < min) {
                        int i12 = i10 + 1;
                        int i13 = i11 + 1;
                        if (yVar.f30286a[i10] == yVar2.f30286a[i11]) {
                            j11++;
                            i10 = i12;
                            i11 = i13;
                        }
                    }
                    if (i10 == yVar.f30288c) {
                        yVar = yVar.f30291f;
                        aa.k.c(yVar);
                        i10 = yVar.f30287b;
                    }
                    if (i11 == yVar2.f30288c) {
                        yVar2 = yVar2.f30291f;
                        aa.k.c(yVar2);
                        i11 = yVar2.f30287b;
                    }
                    j10 += min;
                }
                return true;
            }
        }
        return false;
    }

    @Override // kb.g
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public f B() {
        return this;
    }

    @Override // kb.g, kb.b0, java.io.Flushable
    public void flush() {
    }

    @Override // kb.g
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public f Q() {
        return this;
    }

    public final byte h(long j10) {
        kb.c.b(N(), j10, 1L);
        y yVar = this.f30232a;
        if (yVar == null) {
            aa.k.c(null);
            throw null;
        }
        if (N() - j10 < j10) {
            long N = N();
            while (N > j10) {
                yVar = yVar.f30292g;
                aa.k.c(yVar);
                N -= yVar.f30288c - yVar.f30287b;
            }
            aa.k.c(yVar);
            return yVar.f30286a[(int) ((yVar.f30287b + j10) - N)];
        }
        long j11 = 0;
        while (true) {
            long j12 = (yVar.f30288c - yVar.f30287b) + j11;
            if (j12 > j10) {
                aa.k.c(yVar);
                return yVar.f30286a[(int) ((yVar.f30287b + j10) - j11)];
            }
            yVar = yVar.f30291f;
            aa.k.c(yVar);
            j11 = j12;
        }
    }

    public int hashCode() {
        y yVar = this.f30232a;
        if (yVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = yVar.f30288c;
            for (int i12 = yVar.f30287b; i12 < i11; i12++) {
                i10 = (i10 * 31) + yVar.f30286a[i12];
            }
            yVar = yVar.f30291f;
            aa.k.c(yVar);
        } while (yVar != this.f30232a);
        return i10;
    }

    public long i(byte b10, long j10, long j11) {
        y yVar;
        int i10;
        long j12 = 0;
        if (!(0 <= j10 && j11 >= j10)) {
            throw new IllegalArgumentException(("size=" + N() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > N()) {
            j11 = N();
        }
        if (j10 == j11 || (yVar = this.f30232a) == null) {
            return -1L;
        }
        if (N() - j10 < j10) {
            j12 = N();
            while (j12 > j10) {
                yVar = yVar.f30292g;
                aa.k.c(yVar);
                j12 -= yVar.f30288c - yVar.f30287b;
            }
            while (j12 < j11) {
                byte[] bArr = yVar.f30286a;
                int min = (int) Math.min(yVar.f30288c, (yVar.f30287b + j11) - j12);
                i10 = (int) ((yVar.f30287b + j10) - j12);
                while (i10 < min) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                j12 += yVar.f30288c - yVar.f30287b;
                yVar = yVar.f30291f;
                aa.k.c(yVar);
                j10 = j12;
            }
            return -1L;
        }
        while (true) {
            long j13 = (yVar.f30288c - yVar.f30287b) + j12;
            if (j13 > j10) {
                break;
            }
            yVar = yVar.f30291f;
            aa.k.c(yVar);
            j12 = j13;
        }
        while (j12 < j11) {
            byte[] bArr2 = yVar.f30286a;
            int min2 = (int) Math.min(yVar.f30288c, (yVar.f30287b + j11) - j12);
            i10 = (int) ((yVar.f30287b + j10) - j12);
            while (i10 < min2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            j12 += yVar.f30288c - yVar.f30287b;
            yVar = yVar.f30291f;
            aa.k.c(yVar);
            j10 = j12;
        }
        return -1L;
        return (i10 - yVar.f30287b) + j12;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public long j(i iVar, long j10) {
        long j11 = j10;
        aa.k.f(iVar, "bytes");
        if (!(iVar.t() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        long j12 = 0;
        if (!(j11 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j11).toString());
        }
        y yVar = this.f30232a;
        if (yVar != null) {
            if (N() - j11 < j11) {
                long N = N();
                while (N > j11) {
                    yVar = yVar.f30292g;
                    aa.k.c(yVar);
                    N -= yVar.f30288c - yVar.f30287b;
                }
                byte[] k10 = iVar.k();
                byte b10 = k10[0];
                int t10 = iVar.t();
                long N2 = (N() - t10) + 1;
                while (N < N2) {
                    byte[] bArr = yVar.f30286a;
                    long j13 = N;
                    int min = (int) Math.min(yVar.f30288c, (yVar.f30287b + N2) - N);
                    for (int i10 = (int) ((yVar.f30287b + j11) - j13); i10 < min; i10++) {
                        if (bArr[i10] == b10 && lb.a.b(yVar, i10 + 1, k10, 1, t10)) {
                            return (i10 - yVar.f30287b) + j13;
                        }
                    }
                    N = j13 + (yVar.f30288c - yVar.f30287b);
                    yVar = yVar.f30291f;
                    aa.k.c(yVar);
                    j11 = N;
                }
            } else {
                while (true) {
                    long j14 = (yVar.f30288c - yVar.f30287b) + j12;
                    if (j14 > j11) {
                        break;
                    }
                    yVar = yVar.f30291f;
                    aa.k.c(yVar);
                    j12 = j14;
                }
                byte[] k11 = iVar.k();
                byte b11 = k11[0];
                int t11 = iVar.t();
                long N3 = (N() - t11) + 1;
                while (j12 < N3) {
                    byte[] bArr2 = yVar.f30286a;
                    long j15 = N3;
                    int min2 = (int) Math.min(yVar.f30288c, (yVar.f30287b + N3) - j12);
                    for (int i11 = (int) ((yVar.f30287b + j11) - j12); i11 < min2; i11++) {
                        if (bArr2[i11] == b11 && lb.a.b(yVar, i11 + 1, k11, 1, t11)) {
                            return (i11 - yVar.f30287b) + j12;
                        }
                    }
                    j12 += yVar.f30288c - yVar.f30287b;
                    yVar = yVar.f30291f;
                    aa.k.c(yVar);
                    j11 = j12;
                    N3 = j15;
                }
            }
        }
        return -1L;
    }

    public long k(i iVar, long j10) {
        int i10;
        aa.k.f(iVar, "targetBytes");
        long j11 = 0;
        if (!(j10 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        y yVar = this.f30232a;
        if (yVar == null) {
            return -1L;
        }
        if (N() - j10 < j10) {
            j11 = N();
            while (j11 > j10) {
                yVar = yVar.f30292g;
                aa.k.c(yVar);
                j11 -= yVar.f30288c - yVar.f30287b;
            }
            if (iVar.t() == 2) {
                byte e10 = iVar.e(0);
                byte e11 = iVar.e(1);
                while (j11 < N()) {
                    byte[] bArr = yVar.f30286a;
                    i10 = (int) ((yVar.f30287b + j10) - j11);
                    int i11 = yVar.f30288c;
                    while (i10 < i11) {
                        byte b10 = bArr[i10];
                        if (b10 != e10 && b10 != e11) {
                            i10++;
                        }
                    }
                    j11 += yVar.f30288c - yVar.f30287b;
                    yVar = yVar.f30291f;
                    aa.k.c(yVar);
                    j10 = j11;
                }
                return -1L;
            }
            byte[] k10 = iVar.k();
            while (j11 < N()) {
                byte[] bArr2 = yVar.f30286a;
                i10 = (int) ((yVar.f30287b + j10) - j11);
                int i12 = yVar.f30288c;
                while (i10 < i12) {
                    byte b11 = bArr2[i10];
                    for (byte b12 : k10) {
                        if (b11 != b12) {
                        }
                    }
                    i10++;
                }
                j11 += yVar.f30288c - yVar.f30287b;
                yVar = yVar.f30291f;
                aa.k.c(yVar);
                j10 = j11;
            }
            return -1L;
        }
        while (true) {
            long j12 = (yVar.f30288c - yVar.f30287b) + j11;
            if (j12 > j10) {
                break;
            }
            yVar = yVar.f30291f;
            aa.k.c(yVar);
            j11 = j12;
        }
        if (iVar.t() == 2) {
            byte e12 = iVar.e(0);
            byte e13 = iVar.e(1);
            while (j11 < N()) {
                byte[] bArr3 = yVar.f30286a;
                i10 = (int) ((yVar.f30287b + j10) - j11);
                int i13 = yVar.f30288c;
                while (i10 < i13) {
                    byte b13 = bArr3[i10];
                    if (b13 != e12 && b13 != e13) {
                        i10++;
                    }
                }
                j11 += yVar.f30288c - yVar.f30287b;
                yVar = yVar.f30291f;
                aa.k.c(yVar);
                j10 = j11;
            }
            return -1L;
        }
        byte[] k11 = iVar.k();
        while (j11 < N()) {
            byte[] bArr4 = yVar.f30286a;
            i10 = (int) ((yVar.f30287b + j10) - j11);
            int i14 = yVar.f30288c;
            while (i10 < i14) {
                byte b14 = bArr4[i10];
                for (byte b15 : k11) {
                    if (b14 != b15) {
                    }
                }
                i10++;
            }
            j11 += yVar.f30288c - yVar.f30287b;
            yVar = yVar.f30291f;
            aa.k.c(yVar);
            j10 = j11;
        }
        return -1L;
        return (i10 - yVar.f30287b) + j11;
    }

    @Override // kb.h
    public String k0(Charset charset) {
        aa.k.f(charset, "charset");
        return C(this.f30233b, charset);
    }

    @Override // kb.h, kb.g
    public f l() {
        return this;
    }

    @Override // kb.g
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public f N0(long j10) {
        boolean z10;
        if (j10 == 0) {
            return writeByte(48);
        }
        int i10 = 1;
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return g0("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (j10 >= 100000000) {
            i10 = j10 < 1000000000000L ? j10 < 10000000000L ? j10 < 1000000000 ? 9 : 10 : j10 < 100000000000L ? 11 : 12 : j10 < 1000000000000000L ? j10 < 10000000000000L ? 13 : j10 < 100000000000000L ? 14 : 15 : j10 < 100000000000000000L ? j10 < 10000000000000000L ? 16 : 17 : j10 < 1000000000000000000L ? 18 : 19;
        } else if (j10 >= 10000) {
            i10 = j10 < 1000000 ? j10 < 100000 ? 5 : 6 : j10 < 10000000 ? 7 : 8;
        } else if (j10 >= 100) {
            i10 = j10 < 1000 ? 3 : 4;
        } else if (j10 >= 10) {
            i10 = 2;
        }
        if (z10) {
            i10++;
        }
        y X = X(i10);
        byte[] bArr = X.f30286a;
        int i11 = X.f30288c + i10;
        while (j10 != 0) {
            long j11 = 10;
            i11--;
            bArr[i11] = lb.a.a()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i11 - 1] = (byte) 45;
        }
        X.f30288c += i10;
        M(N() + i10);
        return this;
    }

    @Override // kb.d0
    public e0 m() {
        return e0.f30227d;
    }

    public boolean n(long j10, i iVar, int i10, int i11) {
        aa.k.f(iVar, "bytes");
        if (j10 < 0 || i10 < 0 || i11 < 0 || N() - j10 < i11 || iVar.t() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (h(i12 + j10) != iVar.e(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    @Override // kb.h
    public int o(t tVar) {
        aa.k.f(tVar, "options");
        int e10 = lb.a.e(this, tVar, false, 2, null);
        if (e10 == -1) {
            return -1;
        }
        skip(tVar.q()[e10].t());
        return e10;
    }

    public final a p(a aVar) {
        aa.k.f(aVar, "unsafeCursor");
        if (!(aVar.f30234a == null)) {
            throw new IllegalStateException("already attached to a buffer".toString());
        }
        aVar.f30234a = this;
        aVar.f30235b = true;
        return aVar;
    }

    @Override // kb.h
    public h peek() {
        return q.d(new v(this));
    }

    @Override // kb.g
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public f p0(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + 3) / 4);
        y X = X(i10);
        byte[] bArr = X.f30286a;
        int i11 = X.f30288c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = lb.a.a()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        X.f30288c += i10;
        M(N() + i10);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        aa.k.f(byteBuffer, "sink");
        y yVar = this.f30232a;
        if (yVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), yVar.f30288c - yVar.f30287b);
        byteBuffer.put(yVar.f30286a, yVar.f30287b, min);
        int i10 = yVar.f30287b + min;
        yVar.f30287b = i10;
        this.f30233b -= min;
        if (i10 == yVar.f30288c) {
            this.f30232a = yVar.b();
            z.b(yVar);
        }
        return min;
    }

    @Override // kb.h
    public byte readByte() {
        if (N() == 0) {
            throw new EOFException();
        }
        y yVar = this.f30232a;
        aa.k.c(yVar);
        int i10 = yVar.f30287b;
        int i11 = yVar.f30288c;
        int i12 = i10 + 1;
        byte b10 = yVar.f30286a[i10];
        M(N() - 1);
        if (i12 == i11) {
            this.f30232a = yVar.b();
            z.b(yVar);
        } else {
            yVar.f30287b = i12;
        }
        return b10;
    }

    @Override // kb.h
    public void readFully(byte[] bArr) {
        aa.k.f(bArr, "sink");
        int i10 = 0;
        while (i10 < bArr.length) {
            int read = read(bArr, i10, bArr.length - i10);
            if (read == -1) {
                throw new EOFException();
            }
            i10 += read;
        }
    }

    @Override // kb.h
    public int readInt() {
        if (N() < 4) {
            throw new EOFException();
        }
        y yVar = this.f30232a;
        aa.k.c(yVar);
        int i10 = yVar.f30287b;
        int i11 = yVar.f30288c;
        if (i11 - i10 < 4) {
            return ((readByte() & UnsignedBytes.MAX_VALUE) << 24) | ((readByte() & UnsignedBytes.MAX_VALUE) << 16) | ((readByte() & UnsignedBytes.MAX_VALUE) << 8) | (readByte() & UnsignedBytes.MAX_VALUE);
        }
        byte[] bArr = yVar.f30286a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10] & UnsignedBytes.MAX_VALUE) << 24) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & UnsignedBytes.MAX_VALUE) | i13;
        M(N() - 4);
        if (i14 == i11) {
            this.f30232a = yVar.b();
            z.b(yVar);
        } else {
            yVar.f30287b = i14;
        }
        return i15;
    }

    @Override // kb.h
    public long readLong() {
        if (N() < 8) {
            throw new EOFException();
        }
        y yVar = this.f30232a;
        aa.k.c(yVar);
        int i10 = yVar.f30287b;
        int i11 = yVar.f30288c;
        if (i11 - i10 < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = yVar.f30286a;
        int i12 = i10 + 7;
        long j10 = ((bArr[i10 + 3] & 255) << 32) | ((bArr[i10] & 255) << 56) | ((bArr[i10 + 1] & 255) << 48) | ((bArr[i10 + 2] & 255) << 40) | ((bArr[i10 + 4] & 255) << 24) | ((bArr[i10 + 5] & 255) << 16) | ((bArr[i10 + 6] & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (bArr[i12] & 255);
        M(N() - 8);
        if (i13 == i11) {
            this.f30232a = yVar.b();
            z.b(yVar);
        } else {
            yVar.f30287b = i13;
        }
        return j11;
    }

    @Override // kb.h
    public short readShort() {
        if (N() < 2) {
            throw new EOFException();
        }
        y yVar = this.f30232a;
        aa.k.c(yVar);
        int i10 = yVar.f30287b;
        int i11 = yVar.f30288c;
        if (i11 - i10 < 2) {
            return (short) (((readByte() & UnsignedBytes.MAX_VALUE) << 8) | (readByte() & UnsignedBytes.MAX_VALUE));
        }
        byte[] bArr = yVar.f30286a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & UnsignedBytes.MAX_VALUE) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & UnsignedBytes.MAX_VALUE) | i13;
        M(N() - 2);
        if (i14 == i11) {
            this.f30232a = yVar.b();
            z.b(yVar);
        } else {
            yVar.f30287b = i14;
        }
        return (short) i15;
    }

    @Override // kb.b0
    public void s0(f fVar, long j10) {
        y yVar;
        aa.k.f(fVar, "source");
        if (!(fVar != this)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        kb.c.b(fVar.N(), 0L, j10);
        while (j10 > 0) {
            y yVar2 = fVar.f30232a;
            aa.k.c(yVar2);
            int i10 = yVar2.f30288c;
            aa.k.c(fVar.f30232a);
            if (j10 < i10 - r2.f30287b) {
                y yVar3 = this.f30232a;
                if (yVar3 != null) {
                    aa.k.c(yVar3);
                    yVar = yVar3.f30292g;
                } else {
                    yVar = null;
                }
                if (yVar != null && yVar.f30290e) {
                    if ((yVar.f30288c + j10) - (yVar.f30289d ? 0 : yVar.f30287b) <= 8192) {
                        y yVar4 = fVar.f30232a;
                        aa.k.c(yVar4);
                        yVar4.g(yVar, (int) j10);
                        fVar.M(fVar.N() - j10);
                        M(N() + j10);
                        return;
                    }
                }
                y yVar5 = fVar.f30232a;
                aa.k.c(yVar5);
                fVar.f30232a = yVar5.e((int) j10);
            }
            y yVar6 = fVar.f30232a;
            aa.k.c(yVar6);
            long j11 = yVar6.f30288c - yVar6.f30287b;
            fVar.f30232a = yVar6.b();
            y yVar7 = this.f30232a;
            if (yVar7 == null) {
                this.f30232a = yVar6;
                yVar6.f30292g = yVar6;
                yVar6.f30291f = yVar6;
            } else {
                aa.k.c(yVar7);
                y yVar8 = yVar7.f30292g;
                aa.k.c(yVar8);
                yVar8.c(yVar6).a();
            }
            fVar.M(fVar.N() - j11);
            M(N() + j11);
            j10 -= j11;
        }
    }

    @Override // kb.h
    public void skip(long j10) {
        while (j10 > 0) {
            y yVar = this.f30232a;
            if (yVar == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j10, yVar.f30288c - yVar.f30287b);
            long j11 = min;
            M(N() - j11);
            j10 -= j11;
            int i10 = yVar.f30287b + min;
            yVar.f30287b = i10;
            if (i10 == yVar.f30288c) {
                this.f30232a = yVar.b();
                z.b(yVar);
            }
        }
    }

    @Override // kb.h
    public f t() {
        return this;
    }

    @Override // kb.h
    public boolean t0(long j10) {
        return this.f30233b >= j10;
    }

    public String toString() {
        return O().toString();
    }

    public i u() {
        return x(N());
    }

    @Override // kb.g
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public f writeInt(int i10) {
        y X = X(4);
        byte[] bArr = X.f30286a;
        int i11 = X.f30288c;
        bArr[i11] = (byte) ((i10 >>> 24) & j3.f23711c);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & j3.f23711c);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & j3.f23711c);
        bArr[i11 + 3] = (byte) (i10 & j3.f23711c);
        X.f30288c = i11 + 4;
        M(N() + 4);
        return this;
    }

    public int v() {
        return kb.c.c(readInt());
    }

    public f v0(long j10) {
        y X = X(8);
        byte[] bArr = X.f30286a;
        int i10 = X.f30288c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        X.f30288c = i10 + 8;
        M(N() + 8);
        return this;
    }

    public short w() {
        return kb.c.d(readShort());
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        aa.k.f(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i10 = remaining;
        while (i10 > 0) {
            y X = X(1);
            int min = Math.min(i10, 8192 - X.f30288c);
            byteBuffer.get(X.f30286a, X.f30288c, min);
            i10 -= min;
            X.f30288c += min;
        }
        this.f30233b += remaining;
        return remaining;
    }

    @Override // kb.h
    public i x(long j10) {
        if (!(j10 >= 0 && j10 <= ((long) Api.BaseClientBuilder.API_PRIORITY_OTHER))) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (N() < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new i(A0(j10));
        }
        i P = P((int) j10);
        skip(j10);
        return P;
    }

    @Override // kb.h
    public String x0() {
        return S(Long.MAX_VALUE);
    }

    @Override // kb.h
    public boolean y(long j10, i iVar) {
        aa.k.f(iVar, "bytes");
        return n(j10, iVar, 0, iVar.t());
    }

    @Override // kb.g
    /* renamed from: y0, reason: merged with bridge method [inline-methods] */
    public f writeShort(int i10) {
        y X = X(2);
        byte[] bArr = X.f30286a;
        int i11 = X.f30288c;
        bArr[i11] = (byte) ((i10 >>> 8) & j3.f23711c);
        bArr[i11 + 1] = (byte) (i10 & j3.f23711c);
        X.f30288c = i11 + 2;
        M(N() + 2);
        return this;
    }

    public f z0(String str, int i10, int i11, Charset charset) {
        aa.k.f(str, "string");
        aa.k.f(charset, "charset");
        if (!(i10 >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (!(i11 >= i10)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (!(i11 <= str.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + str.length()).toString());
        }
        if (aa.k.a(charset, ha.d.f28723b)) {
            return o0(str, i10, i11);
        }
        String substring = str.substring(i10, i11);
        aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (substring == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = substring.getBytes(charset);
        aa.k.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    public int read(byte[] bArr, int i10, int i11) {
        aa.k.f(bArr, "sink");
        kb.c.b(bArr.length, i10, i11);
        y yVar = this.f30232a;
        if (yVar == null) {
            return -1;
        }
        int min = Math.min(i11, yVar.f30288c - yVar.f30287b);
        byte[] bArr2 = yVar.f30286a;
        int i12 = yVar.f30287b;
        o9.j.c(bArr2, bArr, i10, i12, i12 + min);
        yVar.f30287b += min;
        M(N() - min);
        if (yVar.f30287b != yVar.f30288c) {
            return min;
        }
        this.f30232a = yVar.b();
        z.b(yVar);
        return min;
    }
}
