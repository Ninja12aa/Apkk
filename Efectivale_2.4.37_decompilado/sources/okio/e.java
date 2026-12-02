package okio;

import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements BufferedSource, BufferedSink, Cloneable, ByteChannel {

    /* renamed from: b, reason: collision with root package name */
    public t0 f14166b;

    /* renamed from: e, reason: collision with root package name */
    private long f14167e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements Closeable {

        /* renamed from: b, reason: collision with root package name */
        public e f14168b;

        /* renamed from: e, reason: collision with root package name */
        public boolean f14169e;

        /* renamed from: f, reason: collision with root package name */
        private t0 f14170f;

        /* renamed from: h, reason: collision with root package name */
        public byte[] f14172h;

        /* renamed from: g, reason: collision with root package name */
        public long f14171g = -1;

        /* renamed from: i, reason: collision with root package name */
        public int f14173i = -1;

        /* renamed from: j, reason: collision with root package name */
        public int f14174j = -1;

        public final t0 b() {
            return this.f14170f;
        }

        public final int c() {
            long j6;
            long j7 = this.f14171g;
            e eVar = this.f14168b;
            s5.h.c(eVar);
            if (j7 != eVar.size()) {
                long j8 = this.f14171g;
                if (j8 == -1) {
                    j6 = 0;
                } else {
                    j6 = j8 + (this.f14174j - this.f14173i);
                }
                return m(j6);
            }
            throw new IllegalStateException("no more bytes");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f14168b != null) {
                this.f14168b = null;
                y(null);
                this.f14171g = -1L;
                this.f14172h = null;
                this.f14173i = -1;
                this.f14174j = -1;
                return;
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public final long j(long j6) {
            e eVar = this.f14168b;
            if (eVar != null) {
                if (this.f14169e) {
                    long size = eVar.size();
                    if (j6 <= size) {
                        if (j6 >= 0) {
                            long j7 = size - j6;
                            while (true) {
                                if (j7 <= 0) {
                                    break;
                                }
                                t0 t0Var = eVar.f14166b;
                                s5.h.c(t0Var);
                                t0 t0Var2 = t0Var.f14252g;
                                s5.h.c(t0Var2);
                                int i6 = t0Var2.f14248c;
                                long j8 = i6 - t0Var2.f14247b;
                                if (j8 <= j7) {
                                    eVar.f14166b = t0Var2.b();
                                    u0.b(t0Var2);
                                    j7 -= j8;
                                } else {
                                    t0Var2.f14248c = i6 - ((int) j7);
                                    break;
                                }
                            }
                            y(null);
                            this.f14171g = j6;
                            this.f14172h = null;
                            this.f14173i = -1;
                            this.f14174j = -1;
                        } else {
                            throw new IllegalArgumentException(("newSize < 0: " + j6).toString());
                        }
                    } else if (j6 > size) {
                        long j9 = j6 - size;
                        boolean z6 = true;
                        while (j9 > 0) {
                            t0 A0 = eVar.A0(1);
                            int min = (int) Math.min(j9, 8192 - A0.f14248c);
                            A0.f14248c += min;
                            j9 -= min;
                            if (z6) {
                                y(A0);
                                this.f14171g = size;
                                this.f14172h = A0.f14246a;
                                int i7 = A0.f14248c;
                                this.f14173i = i7 - min;
                                this.f14174j = i7;
                                z6 = false;
                            }
                        }
                    }
                    eVar.x0(j6);
                    return size;
                }
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public final int m(long j6) {
            t0 t0Var;
            e eVar = this.f14168b;
            if (eVar != null) {
                if (j6 >= -1 && j6 <= eVar.size()) {
                    if (j6 != -1 && j6 != eVar.size()) {
                        long size = eVar.size();
                        t0 t0Var2 = eVar.f14166b;
                        long j7 = 0;
                        if (b() != null) {
                            long j8 = this.f14171g;
                            int i6 = this.f14173i;
                            s5.h.c(b());
                            long j9 = j8 - (i6 - r9.f14247b);
                            if (j9 > j6) {
                                t0Var = t0Var2;
                                t0Var2 = b();
                                size = j9;
                            } else {
                                t0Var = b();
                                j7 = j9;
                            }
                        } else {
                            t0Var = t0Var2;
                        }
                        if (size - j6 > j6 - j7) {
                            while (true) {
                                s5.h.c(t0Var);
                                int i7 = t0Var.f14248c;
                                int i8 = t0Var.f14247b;
                                if (j6 < (i7 - i8) + j7) {
                                    break;
                                }
                                j7 += i7 - i8;
                                t0Var = t0Var.f14251f;
                            }
                        } else {
                            while (size > j6) {
                                s5.h.c(t0Var2);
                                t0Var2 = t0Var2.f14252g;
                                s5.h.c(t0Var2);
                                size -= t0Var2.f14248c - t0Var2.f14247b;
                            }
                            j7 = size;
                            t0Var = t0Var2;
                        }
                        if (this.f14169e) {
                            s5.h.c(t0Var);
                            if (t0Var.f14249d) {
                                t0 f6 = t0Var.f();
                                if (eVar.f14166b == t0Var) {
                                    eVar.f14166b = f6;
                                }
                                t0Var = t0Var.c(f6);
                                t0 t0Var3 = t0Var.f14252g;
                                s5.h.c(t0Var3);
                                t0Var3.b();
                            }
                        }
                        y(t0Var);
                        this.f14171g = j6;
                        s5.h.c(t0Var);
                        this.f14172h = t0Var.f14246a;
                        int i9 = t0Var.f14247b + ((int) (j6 - j7));
                        this.f14173i = i9;
                        int i10 = t0Var.f14248c;
                        this.f14174j = i10;
                        return i10 - i9;
                    }
                    y(null);
                    this.f14171g = j6;
                    this.f14172h = null;
                    this.f14173i = -1;
                    this.f14174j = -1;
                    return -1;
                }
                throw new ArrayIndexOutOfBoundsException("offset=" + j6 + " > size=" + eVar.size());
            }
            throw new IllegalStateException("not attached to a buffer");
        }

        public final void y(t0 t0Var) {
            this.f14170f = t0Var;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return e.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i6) {
            e.this.writeByte(i6);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i6, int i7) {
            s5.h.f(bArr, "data");
            e.this.write(bArr, i6, i7);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    public static /* synthetic */ e O0(e eVar, OutputStream outputStream, long j6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            j6 = eVar.f14167e;
        }
        return eVar.N0(outputStream, j6);
    }

    public static /* synthetic */ a t0(e eVar, a aVar, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            aVar = okio.b.d();
        }
        return eVar.m0(aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a2, code lost:
    
        x0(size() - r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
    
        if (r2 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ad, code lost:
    
        r14 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b0, code lost:
    
        if (r1 >= r14) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b8, code lost:
    
        if (size() == r17) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ba, code lost:
    
        if (r2 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bc, code lost:
    
        r1 = "Expected a digit";
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e4, code lost:
    
        throw new java.lang.NumberFormatException(r1 + " but was 0x" + okio.b.k(R(r17)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00bf, code lost:
    
        r1 = "Expected a digit or '-'";
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ea, code lost:
    
        throw new java.io.EOFException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00eb, code lost:
    
        if (r2 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ed, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ef, code lost:
    
        return -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00af, code lost:
    
        r14 = 1;
     */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A() {
        long j6;
        byte b7;
        long j7 = 0;
        if (size() != 0) {
            int i6 = 0;
            boolean z6 = false;
            long j8 = 0;
            long j9 = -7;
            boolean z7 = false;
            loop0: while (true) {
                t0 t0Var = this.f14166b;
                s5.h.c(t0Var);
                byte[] bArr = t0Var.f14246a;
                int i7 = t0Var.f14247b;
                int i8 = t0Var.f14248c;
                while (i7 < i8) {
                    b7 = bArr[i7];
                    if (b7 >= 48 && b7 <= 57) {
                        int i9 = 48 - b7;
                        if (j8 < -922337203685477580L) {
                            break loop0;
                        }
                        j6 = j7;
                        if (j8 == -922337203685477580L && i9 < j9) {
                            break loop0;
                        }
                        j8 = (j8 * 10) + i9;
                    } else {
                        j6 = j7;
                        if (b7 == 45 && i6 == 0) {
                            j9--;
                            z6 = true;
                        } else {
                            z7 = true;
                            break;
                        }
                    }
                    i7++;
                    i6++;
                    j7 = j6;
                }
                j6 = j7;
                if (i7 == i8) {
                    this.f14166b = t0Var.b();
                    u0.b(t0Var);
                } else {
                    t0Var.f14247b = i7;
                }
                if (z7 || this.f14166b == null) {
                    break;
                }
                j7 = j6;
            }
            e writeByte = new e().o0(j8).writeByte(b7);
            if (!z6) {
                writeByte.readByte();
            }
            throw new NumberFormatException("Number too large: " + writeByte.w0());
        }
        throw new EOFException();
    }

    public final t0 A0(int i6) {
        if (i6 >= 1 && i6 <= 8192) {
            t0 t0Var = this.f14166b;
            if (t0Var == null) {
                t0 c7 = u0.c();
                this.f14166b = c7;
                c7.f14252g = c7;
                c7.f14251f = c7;
                return c7;
            }
            s5.h.c(t0Var);
            t0 t0Var2 = t0Var.f14252g;
            s5.h.c(t0Var2);
            if (t0Var2.f14248c + i6 <= 8192 && t0Var2.f14250e) {
                return t0Var2;
            }
            return t0Var2.c(u0.c());
        }
        throw new IllegalArgumentException("unexpected capacity");
    }

    @Override // okio.BufferedSink
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public e e0(f fVar) {
        s5.h.f(fVar, "byteString");
        fVar.G(this, 0, fVar.z());
        return this;
    }

    @Override // okio.BufferedSource
    public String C(long j6) {
        if (j6 >= 0) {
            long j7 = Long.MAX_VALUE;
            if (j6 != Long.MAX_VALUE) {
                j7 = j6 + 1;
            }
            long j8 = j7;
            long S = S((byte) 10, 0L, j8);
            if (S != -1) {
                return c6.a.g(this, S);
            }
            if (j8 < size() && R(j8 - 1) == 13 && R(j8) == 10) {
                return c6.a.g(this, j8);
            }
            e eVar = new e();
            y(eVar, 0L, Math.min(32, size()));
            throw new EOFException("\\n not found: limit=" + Math.min(size(), j6) + " content=" + eVar.Q().j() + (char) 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j6).toString());
    }

    @Override // okio.BufferedSink
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public e write(byte[] bArr) {
        s5.h.f(bArr, "source");
        return write(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSink
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public e write(byte[] bArr, int i6, int i7) {
        s5.h.f(bArr, "source");
        long j6 = i7;
        okio.b.b(bArr.length, i6, j6);
        int i8 = i7 + i6;
        while (i6 < i8) {
            t0 A0 = A0(1);
            int min = Math.min(i8 - i6, 8192 - A0.f14248c);
            int i9 = i6 + min;
            kotlin.collections.g.d(bArr, A0.f14246a, A0.f14248c, i6, i9);
            A0.f14248c += min;
            i6 = i9;
        }
        x0(size() + j6);
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public e writeByte(int i6) {
        t0 A0 = A0(1);
        byte[] bArr = A0.f14246a;
        int i7 = A0.f14248c;
        A0.f14248c = i7 + 1;
        bArr[i7] = (byte) i6;
        x0(size() + 1);
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public e o0(long j6) {
        boolean z6;
        if (j6 == 0) {
            return writeByte(48);
        }
        if (j6 < 0) {
            j6 = -j6;
            if (j6 < 0) {
                return H("-9223372036854775808");
            }
            z6 = true;
        } else {
            z6 = false;
        }
        int a7 = c6.a.a(j6);
        if (z6) {
            a7++;
        }
        t0 A0 = A0(a7);
        byte[] bArr = A0.f14246a;
        int i6 = A0.f14248c + a7;
        while (j6 != 0) {
            long j7 = 10;
            i6--;
            bArr[i6] = c6.a.e()[(int) (j6 % j7)];
            j6 /= j7;
        }
        if (z6) {
            bArr[i6 - 1] = 45;
        }
        A0.f14248c += a7;
        x0(size() + a7);
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public e P(long j6) {
        if (j6 == 0) {
            return writeByte(48);
        }
        long j7 = (j6 >>> 1) | j6;
        long j8 = j7 | (j7 >>> 2);
        long j9 = j8 | (j8 >>> 4);
        long j10 = j9 | (j9 >>> 8);
        long j11 = j10 | (j10 >>> 16);
        long j12 = j11 | (j11 >>> 32);
        long j13 = j12 - ((j12 >>> 1) & 6148914691236517205L);
        long j14 = ((j13 >>> 2) & 3689348814741910323L) + (j13 & 3689348814741910323L);
        long j15 = ((j14 >>> 4) + j14) & 1085102592571150095L;
        long j16 = j15 + (j15 >>> 8);
        long j17 = j16 + (j16 >>> 16);
        int i6 = (int) ((((j17 & 63) + ((j17 >>> 32) & 63)) + 3) / 4);
        t0 A0 = A0(i6);
        byte[] bArr = A0.f14246a;
        int i7 = A0.f14248c;
        for (int i8 = (i7 + i6) - 1; i8 >= i7; i8--) {
            bArr[i8] = c6.a.e()[(int) (15 & j6)];
            j6 >>>= 4;
        }
        A0.f14248c += i6;
        x0(size() + i6);
        return this;
    }

    @Override // okio.BufferedSink
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public e writeInt(int i6) {
        t0 A0 = A0(4);
        byte[] bArr = A0.f14246a;
        int i7 = A0.f14248c;
        bArr[i7] = (byte) ((i6 >>> 24) & 255);
        bArr[i7 + 1] = (byte) ((i6 >>> 16) & 255);
        bArr[i7 + 2] = (byte) ((i6 >>> 8) & 255);
        bArr[i7 + 3] = (byte) (i6 & 255);
        A0.f14248c = i7 + 4;
        x0(size() + 4);
        return this;
    }

    public e I0(int i6) {
        return writeInt(okio.b.h(i6));
    }

    public e J0(long j6) {
        t0 A0 = A0(8);
        byte[] bArr = A0.f14246a;
        int i6 = A0.f14248c;
        bArr[i6] = (byte) ((j6 >>> 56) & 255);
        bArr[i6 + 1] = (byte) ((j6 >>> 48) & 255);
        bArr[i6 + 2] = (byte) ((j6 >>> 40) & 255);
        bArr[i6 + 3] = (byte) ((j6 >>> 32) & 255);
        bArr[i6 + 4] = (byte) ((j6 >>> 24) & 255);
        bArr[i6 + 5] = (byte) ((j6 >>> 16) & 255);
        bArr[i6 + 6] = (byte) ((j6 >>> 8) & 255);
        bArr[i6 + 7] = (byte) (j6 & 255);
        A0.f14248c = i6 + 8;
        x0(size() + 8);
        return this;
    }

    @Override // okio.BufferedSource
    public String K(Charset charset) {
        s5.h.f(charset, "charset");
        return v0(this.f14167e, charset);
    }

    @Override // okio.BufferedSink
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public e writeShort(int i6) {
        t0 A0 = A0(2);
        byte[] bArr = A0.f14246a;
        int i7 = A0.f14248c;
        bArr[i7] = (byte) ((i6 >>> 8) & 255);
        bArr[i7 + 1] = (byte) (i6 & 255);
        A0.f14248c = i7 + 2;
        x0(size() + 2);
        return this;
    }

    public e L0(String str, int i6, int i7, Charset charset) {
        s5.h.f(str, "string");
        s5.h.f(charset, "charset");
        if (i6 >= 0) {
            if (i7 >= i6) {
                if (i7 <= str.length()) {
                    if (s5.h.a(charset, kotlin.text.d.f13351b)) {
                        return N(str, i6, i7);
                    }
                    String substring = str.substring(i6, i7);
                    s5.h.e(substring, "substring(...)");
                    byte[] bytes = substring.getBytes(charset);
                    s5.h.e(bytes, "getBytes(...)");
                    return write(bytes, 0, bytes.length);
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
    }

    @Override // okio.BufferedSource
    public int M() {
        int i6;
        int i7;
        int i8;
        if (size() != 0) {
            byte R = R(0L);
            if ((R & 128) == 0) {
                i6 = R & Byte.MAX_VALUE;
                i8 = 0;
                i7 = 1;
            } else if ((R & 224) == 192) {
                i6 = R & 31;
                i7 = 2;
                i8 = 128;
            } else if ((R & 240) == 224) {
                i6 = R & 15;
                i7 = 3;
                i8 = 2048;
            } else if ((R & 248) == 240) {
                i6 = R & 7;
                i7 = 4;
                i8 = 65536;
            } else {
                skip(1L);
                return 65533;
            }
            long j6 = i7;
            if (size() >= j6) {
                for (int i9 = 1; i9 < i7; i9++) {
                    long j7 = i9;
                    byte R2 = R(j7);
                    if ((R2 & 192) == 128) {
                        i6 = (i6 << 6) | (R2 & 63);
                    } else {
                        skip(j7);
                        return 65533;
                    }
                }
                skip(j6);
                if (i6 > 1114111) {
                    return 65533;
                }
                if ((55296 <= i6 && i6 < 57344) || i6 < i8) {
                    return 65533;
                }
                return i6;
            }
            throw new EOFException("size < " + i7 + ": " + size() + " (to read code point prefixed 0x" + okio.b.k(R) + ')');
        }
        throw new EOFException();
    }

    public e M0(String str, Charset charset) {
        s5.h.f(str, "string");
        s5.h.f(charset, "charset");
        return L0(str, 0, str.length(), charset);
    }

    public final e N0(OutputStream outputStream, long j6) {
        s5.h.f(outputStream, "out");
        okio.b.b(this.f14167e, 0L, j6);
        t0 t0Var = this.f14166b;
        long j7 = j6;
        while (j7 > 0) {
            s5.h.c(t0Var);
            int min = (int) Math.min(j7, t0Var.f14248c - t0Var.f14247b);
            outputStream.write(t0Var.f14246a, t0Var.f14247b, min);
            int i6 = t0Var.f14247b + min;
            t0Var.f14247b = i6;
            long j8 = min;
            this.f14167e -= j8;
            j7 -= j8;
            if (i6 == t0Var.f14248c) {
                t0 b7 = t0Var.b();
                this.f14166b = b7;
                u0.b(t0Var);
                t0Var = b7;
            }
        }
        return this;
    }

    @Override // okio.BufferedSink
    public long O(Source source) {
        s5.h.f(source, "source");
        long j6 = 0;
        while (true) {
            long read = source.read(this, 8192L);
            if (read != -1) {
                j6 += read;
            } else {
                return j6;
            }
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public e H(String str) {
        s5.h.f(str, "string");
        return N(str, 0, str.length());
    }

    @Override // okio.BufferedSource
    public f Q() {
        return i(size());
    }

    @Override // okio.BufferedSink
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public e N(String str, int i6, int i7) {
        char charAt;
        char c7;
        s5.h.f(str, "string");
        if (i6 >= 0) {
            if (i7 >= i6) {
                if (i7 <= str.length()) {
                    while (i6 < i7) {
                        char charAt2 = str.charAt(i6);
                        if (charAt2 < 128) {
                            t0 A0 = A0(1);
                            byte[] bArr = A0.f14246a;
                            int i8 = A0.f14248c - i6;
                            int min = Math.min(i7, 8192 - i8);
                            int i9 = i6 + 1;
                            bArr[i6 + i8] = (byte) charAt2;
                            while (true) {
                                i6 = i9;
                                if (i6 >= min || (charAt = str.charAt(i6)) >= 128) {
                                    break;
                                }
                                i9 = i6 + 1;
                                bArr[i6 + i8] = (byte) charAt;
                            }
                            int i10 = A0.f14248c;
                            int i11 = (i8 + i6) - i10;
                            A0.f14248c = i10 + i11;
                            x0(size() + i11);
                        } else {
                            if (charAt2 < 2048) {
                                t0 A02 = A0(2);
                                byte[] bArr2 = A02.f14246a;
                                int i12 = A02.f14248c;
                                bArr2[i12] = (byte) ((charAt2 >> 6) | 192);
                                bArr2[i12 + 1] = (byte) ((charAt2 & '?') | 128);
                                A02.f14248c = i12 + 2;
                                x0(size() + 2);
                            } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                int i13 = i6 + 1;
                                if (i13 < i7) {
                                    c7 = str.charAt(i13);
                                } else {
                                    c7 = 0;
                                }
                                if (charAt2 <= 56319 && 56320 <= c7 && c7 < 57344) {
                                    int i14 = (((charAt2 & 1023) << 10) | (c7 & 1023)) + 65536;
                                    t0 A03 = A0(4);
                                    byte[] bArr3 = A03.f14246a;
                                    int i15 = A03.f14248c;
                                    bArr3[i15] = (byte) ((i14 >> 18) | 240);
                                    bArr3[i15 + 1] = (byte) (((i14 >> 12) & 63) | 128);
                                    bArr3[i15 + 2] = (byte) (((i14 >> 6) & 63) | 128);
                                    bArr3[i15 + 3] = (byte) ((i14 & 63) | 128);
                                    A03.f14248c = i15 + 4;
                                    x0(size() + 4);
                                    i6 += 2;
                                } else {
                                    writeByte(63);
                                    i6 = i13;
                                }
                            } else {
                                t0 A04 = A0(3);
                                byte[] bArr4 = A04.f14246a;
                                int i16 = A04.f14248c;
                                bArr4[i16] = (byte) ((charAt2 >> '\f') | 224);
                                bArr4[i16 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr4[i16 + 2] = (byte) ((charAt2 & '?') | 128);
                                A04.f14248c = i16 + 3;
                                x0(size() + 3);
                            }
                            i6++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException(("endIndex > string.length: " + i7 + " > " + str.length()).toString());
            }
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i7 + " < " + i6).toString());
        }
        throw new IllegalArgumentException(("beginIndex < 0: " + i6).toString());
    }

    public final byte R(long j6) {
        okio.b.b(size(), j6, 1L);
        t0 t0Var = this.f14166b;
        if (t0Var != null) {
            if (size() - j6 < j6) {
                long size = size();
                while (size > j6) {
                    t0Var = t0Var.f14252g;
                    s5.h.c(t0Var);
                    size -= t0Var.f14248c - t0Var.f14247b;
                }
                s5.h.c(t0Var);
                return t0Var.f14246a[(int) ((t0Var.f14247b + j6) - size)];
            }
            long j7 = 0;
            while (true) {
                long j8 = (t0Var.f14248c - t0Var.f14247b) + j7;
                if (j8 <= j6) {
                    t0Var = t0Var.f14251f;
                    s5.h.c(t0Var);
                    j7 = j8;
                } else {
                    s5.h.c(t0Var);
                    return t0Var.f14246a[(int) ((t0Var.f14247b + j6) - j7)];
                }
            }
        } else {
            s5.h.c(null);
            throw null;
        }
    }

    @Override // okio.BufferedSink
    /* renamed from: R0, reason: merged with bridge method [inline-methods] */
    public e n(int i6) {
        if (i6 < 128) {
            writeByte(i6);
            return this;
        }
        if (i6 < 2048) {
            t0 A0 = A0(2);
            byte[] bArr = A0.f14246a;
            int i7 = A0.f14248c;
            bArr[i7] = (byte) ((i6 >> 6) | 192);
            bArr[i7 + 1] = (byte) ((i6 & 63) | 128);
            A0.f14248c = i7 + 2;
            x0(size() + 2);
            return this;
        }
        if (55296 <= i6 && i6 < 57344) {
            writeByte(63);
            return this;
        }
        if (i6 < 65536) {
            t0 A02 = A0(3);
            byte[] bArr2 = A02.f14246a;
            int i8 = A02.f14248c;
            bArr2[i8] = (byte) ((i6 >> 12) | 224);
            bArr2[i8 + 1] = (byte) (((i6 >> 6) & 63) | 128);
            bArr2[i8 + 2] = (byte) ((i6 & 63) | 128);
            A02.f14248c = i8 + 3;
            x0(size() + 3);
            return this;
        }
        if (i6 <= 1114111) {
            t0 A03 = A0(4);
            byte[] bArr3 = A03.f14246a;
            int i9 = A03.f14248c;
            bArr3[i9] = (byte) ((i6 >> 18) | 240);
            bArr3[i9 + 1] = (byte) (((i6 >> 12) & 63) | 128);
            bArr3[i9 + 2] = (byte) (((i6 >> 6) & 63) | 128);
            bArr3[i9 + 3] = (byte) ((i6 & 63) | 128);
            A03.f14248c = i9 + 4;
            x0(size() + 4);
            return this;
        }
        throw new IllegalArgumentException("Unexpected code point: 0x" + okio.b.l(i6));
    }

    public long S(byte b7, long j6, long j7) {
        t0 t0Var;
        int i6;
        long j8 = 0;
        if (0 <= j6 && j6 <= j7) {
            if (j7 > size()) {
                j7 = size();
            }
            if (j6 == j7 || (t0Var = this.f14166b) == null) {
                return -1L;
            }
            if (size() - j6 < j6) {
                j8 = size();
                while (j8 > j6) {
                    t0Var = t0Var.f14252g;
                    s5.h.c(t0Var);
                    j8 -= t0Var.f14248c - t0Var.f14247b;
                }
                while (j8 < j7) {
                    byte[] bArr = t0Var.f14246a;
                    int min = (int) Math.min(t0Var.f14248c, (t0Var.f14247b + j7) - j8);
                    i6 = (int) ((t0Var.f14247b + j6) - j8);
                    while (i6 < min) {
                        if (bArr[i6] != b7) {
                            i6++;
                        }
                    }
                    j8 += t0Var.f14248c - t0Var.f14247b;
                    t0Var = t0Var.f14251f;
                    s5.h.c(t0Var);
                    j6 = j8;
                }
                return -1L;
            }
            while (true) {
                long j9 = (t0Var.f14248c - t0Var.f14247b) + j8;
                if (j9 > j6) {
                    break;
                }
                t0Var = t0Var.f14251f;
                s5.h.c(t0Var);
                j8 = j9;
            }
            while (j8 < j7) {
                byte[] bArr2 = t0Var.f14246a;
                int min2 = (int) Math.min(t0Var.f14248c, (t0Var.f14247b + j7) - j8);
                i6 = (int) ((t0Var.f14247b + j6) - j8);
                while (i6 < min2) {
                    if (bArr2[i6] != b7) {
                        i6++;
                    }
                }
                j8 += t0Var.f14248c - t0Var.f14247b;
                t0Var = t0Var.f14251f;
                s5.h.c(t0Var);
                j6 = j8;
            }
            return -1L;
            return (i6 - t0Var.f14247b) + j8;
        }
        throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j6 + " toIndex=" + j7).toString());
    }

    public long T(f fVar) {
        s5.h.f(fVar, "targetBytes");
        return W(fVar, 0L);
    }

    public long W(f fVar, long j6) {
        int i6;
        int i7;
        s5.h.f(fVar, "targetBytes");
        long j7 = 0;
        if (j6 >= 0) {
            t0 t0Var = this.f14166b;
            if (t0Var == null) {
                return -1L;
            }
            if (size() - j6 < j6) {
                j7 = size();
                while (j7 > j6) {
                    t0Var = t0Var.f14252g;
                    s5.h.c(t0Var);
                    j7 -= t0Var.f14248c - t0Var.f14247b;
                }
                if (fVar.z() == 2) {
                    byte e6 = fVar.e(0);
                    byte e7 = fVar.e(1);
                    while (j7 < size()) {
                        byte[] bArr = t0Var.f14246a;
                        i6 = (int) ((t0Var.f14247b + j6) - j7);
                        int i8 = t0Var.f14248c;
                        while (i6 < i8) {
                            byte b7 = bArr[i6];
                            if (b7 != e6 && b7 != e7) {
                                i6++;
                            }
                            i7 = t0Var.f14247b;
                        }
                        j7 += t0Var.f14248c - t0Var.f14247b;
                        t0Var = t0Var.f14251f;
                        s5.h.c(t0Var);
                        j6 = j7;
                    }
                } else {
                    byte[] n6 = fVar.n();
                    while (j7 < size()) {
                        byte[] bArr2 = t0Var.f14246a;
                        i6 = (int) ((t0Var.f14247b + j6) - j7);
                        int i9 = t0Var.f14248c;
                        while (i6 < i9) {
                            byte b8 = bArr2[i6];
                            for (byte b9 : n6) {
                                if (b8 == b9) {
                                    i7 = t0Var.f14247b;
                                }
                            }
                            i6++;
                        }
                        j7 += t0Var.f14248c - t0Var.f14247b;
                        t0Var = t0Var.f14251f;
                        s5.h.c(t0Var);
                        j6 = j7;
                    }
                }
                return -1L;
            }
            while (true) {
                long j8 = (t0Var.f14248c - t0Var.f14247b) + j7;
                if (j8 > j6) {
                    break;
                }
                t0Var = t0Var.f14251f;
                s5.h.c(t0Var);
                j7 = j8;
            }
            if (fVar.z() == 2) {
                byte e8 = fVar.e(0);
                byte e9 = fVar.e(1);
                while (j7 < size()) {
                    byte[] bArr3 = t0Var.f14246a;
                    i6 = (int) ((t0Var.f14247b + j6) - j7);
                    int i10 = t0Var.f14248c;
                    while (i6 < i10) {
                        byte b10 = bArr3[i6];
                        if (b10 != e8 && b10 != e9) {
                            i6++;
                        }
                        i7 = t0Var.f14247b;
                    }
                    j7 += t0Var.f14248c - t0Var.f14247b;
                    t0Var = t0Var.f14251f;
                    s5.h.c(t0Var);
                    j6 = j7;
                }
            } else {
                byte[] n7 = fVar.n();
                while (j7 < size()) {
                    byte[] bArr4 = t0Var.f14246a;
                    i6 = (int) ((t0Var.f14247b + j6) - j7);
                    int i11 = t0Var.f14248c;
                    while (i6 < i11) {
                        byte b11 = bArr4[i6];
                        for (byte b12 : n7) {
                            if (b11 == b12) {
                                i7 = t0Var.f14247b;
                            }
                        }
                        i6++;
                    }
                    j7 += t0Var.f14248c - t0Var.f14247b;
                    t0Var = t0Var.f14251f;
                    s5.h.c(t0Var);
                    j6 = j7;
                }
            }
            return -1L;
            return (i6 - i7) + j7;
        }
        throw new IllegalArgumentException(("fromIndex < 0: " + j6).toString());
    }

    @Override // okio.BufferedSource
    public String X() {
        return C(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public int Y() {
        return okio.b.h(readInt());
    }

    public final void b() {
        skip(size());
    }

    public OutputStream b0() {
        return new c();
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return m();
    }

    public boolean d0(long j6, f fVar) {
        s5.h.f(fVar, "bytes");
        return f0(j6, fVar, 0, fVar.z());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (size() != eVar.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        t0 t0Var = this.f14166b;
        s5.h.c(t0Var);
        t0 t0Var2 = eVar.f14166b;
        s5.h.c(t0Var2);
        int i6 = t0Var.f14247b;
        int i7 = t0Var2.f14247b;
        long j6 = 0;
        while (j6 < size()) {
            long min = Math.min(t0Var.f14248c - i6, t0Var2.f14248c - i7);
            long j7 = 0;
            while (j7 < min) {
                int i8 = i6 + 1;
                int i9 = i7 + 1;
                if (t0Var.f14246a[i6] != t0Var2.f14246a[i7]) {
                    return false;
                }
                j7++;
                i6 = i8;
                i7 = i9;
            }
            if (i6 == t0Var.f14248c) {
                t0Var = t0Var.f14251f;
                s5.h.c(t0Var);
                i6 = t0Var.f14247b;
            }
            if (i7 == t0Var2.f14248c) {
                t0Var2 = t0Var2.f14251f;
                s5.h.c(t0Var2);
                i7 = t0Var2.f14247b;
            }
            j6 += min;
        }
        return true;
    }

    @Override // okio.BufferedSource
    public String f(long j6) {
        return v0(j6, kotlin.text.d.f13351b);
    }

    public boolean f0(long j6, f fVar, int i6, int i7) {
        s5.h.f(fVar, "bytes");
        if (i7 < 0 || j6 < 0 || i7 + j6 > size() || i6 < 0 || i6 + i7 > fVar.z() || (i7 != 0 && c6.a.b(this, fVar, j6, j6 + 1, i6, i7) == -1)) {
            return false;
        }
        return true;
    }

    @Override // okio.BufferedSource
    public short g0() {
        return okio.b.j(readShort());
    }

    public int hashCode() {
        t0 t0Var = this.f14166b;
        if (t0Var == null) {
            return 0;
        }
        int i6 = 1;
        do {
            int i7 = t0Var.f14248c;
            for (int i8 = t0Var.f14247b; i8 < i7; i8++) {
                i6 = (i6 * 31) + t0Var.f14246a[i8];
            }
            t0Var = t0Var.f14251f;
            s5.h.c(t0Var);
        } while (t0Var != this.f14166b);
        return i6;
    }

    @Override // okio.BufferedSource
    public f i(long j6) {
        if (j6 >= 0 && j6 <= 2147483647L) {
            if (size() >= j6) {
                if (j6 >= 4096) {
                    f z02 = z0((int) j6);
                    skip(j6);
                    return z02;
                }
                return new f(u0(j6));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j6).toString());
    }

    @Override // okio.BufferedSource
    public long i0() {
        return okio.b.i(readLong());
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    public final long j() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        t0 t0Var = this.f14166b;
        s5.h.c(t0Var);
        t0 t0Var2 = t0Var.f14252g;
        s5.h.c(t0Var2);
        if (t0Var2.f14248c < 8192 && t0Var2.f14250e) {
            return size - (r3 - t0Var2.f14247b);
        }
        return size;
    }

    @Override // okio.BufferedSource
    public long j0(Sink sink) {
        s5.h.f(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    public final e m() {
        e eVar = new e();
        if (size() == 0) {
            return eVar;
        }
        t0 t0Var = this.f14166b;
        s5.h.c(t0Var);
        t0 d6 = t0Var.d();
        eVar.f14166b = d6;
        d6.f14252g = d6;
        d6.f14251f = d6;
        for (t0 t0Var2 = t0Var.f14251f; t0Var2 != t0Var; t0Var2 = t0Var2.f14251f) {
            t0 t0Var3 = d6.f14252g;
            s5.h.c(t0Var3);
            s5.h.c(t0Var2);
            t0Var3.c(t0Var2.d());
        }
        eVar.x0(size());
        return eVar;
    }

    public final a m0(a aVar) {
        s5.h.f(aVar, "unsafeCursor");
        return c6.a.c(this, aVar);
    }

    @Override // okio.BufferedSource
    public void n0(long j6) {
        if (this.f14167e >= j6) {
        } else {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public BufferedSource peek() {
        return j0.c(new p0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7 A[EDGE_INSN: B:40:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:4:0x000d->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long q0() {
        int i6;
        if (size() != 0) {
            int i7 = 0;
            boolean z6 = false;
            long j6 = 0;
            do {
                t0 t0Var = this.f14166b;
                s5.h.c(t0Var);
                byte[] bArr = t0Var.f14246a;
                int i8 = t0Var.f14247b;
                int i9 = t0Var.f14248c;
                while (i8 < i9) {
                    byte b7 = bArr[i8];
                    if (b7 >= 48 && b7 <= 57) {
                        i6 = b7 - 48;
                    } else if (b7 >= 97 && b7 <= 102) {
                        i6 = b7 - 87;
                    } else if (b7 >= 65 && b7 <= 70) {
                        i6 = b7 - 55;
                    } else if (i7 != 0) {
                        z6 = true;
                        if (i8 != i9) {
                            this.f14166b = t0Var.b();
                            u0.b(t0Var);
                        } else {
                            t0Var.f14247b = i8;
                        }
                        if (!z6) {
                            break;
                        }
                    } else {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + okio.b.k(b7));
                    }
                    if (((-1152921504606846976L) & j6) == 0) {
                        j6 = (j6 << 4) | i6;
                        i8++;
                        i7++;
                    } else {
                        throw new NumberFormatException("Number too large: " + new e().P(j6).writeByte(b7).w0());
                    }
                }
                if (i8 != i9) {
                }
                if (!z6) {
                }
            } while (this.f14166b != null);
            x0(size() - i7);
            return j6;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public InputStream r0() {
        return new b();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        s5.h.f(byteBuffer, "sink");
        t0 t0Var = this.f14166b;
        if (t0Var == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), t0Var.f14248c - t0Var.f14247b);
        byteBuffer.put(t0Var.f14246a, t0Var.f14247b, min);
        int i6 = t0Var.f14247b + min;
        t0Var.f14247b = i6;
        this.f14167e -= min;
        if (i6 == t0Var.f14248c) {
            this.f14166b = t0Var.b();
            u0.b(t0Var);
        }
        return min;
    }

    @Override // okio.BufferedSource
    public byte readByte() {
        if (size() != 0) {
            t0 t0Var = this.f14166b;
            s5.h.c(t0Var);
            int i6 = t0Var.f14247b;
            int i7 = t0Var.f14248c;
            int i8 = i6 + 1;
            byte b7 = t0Var.f14246a[i6];
            x0(size() - 1);
            if (i8 == i7) {
                this.f14166b = t0Var.b();
                u0.b(t0Var);
                return b7;
            }
            t0Var.f14247b = i8;
            return b7;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] bArr) {
        s5.h.f(bArr, "sink");
        int i6 = 0;
        while (i6 < bArr.length) {
            int read = read(bArr, i6, bArr.length - i6);
            if (read != -1) {
                i6 += read;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.BufferedSource
    public int readInt() {
        if (size() >= 4) {
            t0 t0Var = this.f14166b;
            s5.h.c(t0Var);
            int i6 = t0Var.f14247b;
            int i7 = t0Var.f14248c;
            if (i7 - i6 < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = t0Var.f14246a;
            int i8 = i6 + 3;
            int i9 = ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 2] & 255) << 8);
            int i10 = i6 + 4;
            int i11 = (bArr[i8] & 255) | i9;
            x0(size() - 4);
            if (i10 == i7) {
                this.f14166b = t0Var.b();
                u0.b(t0Var);
                return i11;
            }
            t0Var.f14247b = i10;
            return i11;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public long readLong() {
        if (size() >= 8) {
            t0 t0Var = this.f14166b;
            s5.h.c(t0Var);
            int i6 = t0Var.f14247b;
            int i7 = t0Var.f14248c;
            if (i7 - i6 < 8) {
                return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
            }
            byte[] bArr = t0Var.f14246a;
            int i8 = i6 + 7;
            long j6 = ((bArr[i6 + 3] & 255) << 32) | ((bArr[i6] & 255) << 56) | ((bArr[i6 + 1] & 255) << 48) | ((bArr[i6 + 2] & 255) << 40) | ((bArr[i6 + 4] & 255) << 24) | ((bArr[i6 + 5] & 255) << 16) | ((bArr[i6 + 6] & 255) << 8);
            int i9 = i6 + 8;
            long j7 = j6 | (bArr[i8] & 255);
            x0(size() - 8);
            if (i9 == i7) {
                this.f14166b = t0Var.b();
                u0.b(t0Var);
                return j7;
            }
            t0Var.f14247b = i9;
            return j7;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public short readShort() {
        if (size() >= 2) {
            t0 t0Var = this.f14166b;
            s5.h.c(t0Var);
            int i6 = t0Var.f14247b;
            int i7 = t0Var.f14248c;
            if (i7 - i6 < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = t0Var.f14246a;
            int i8 = i6 + 1;
            int i9 = (bArr[i6] & 255) << 8;
            int i10 = i6 + 2;
            int i11 = (bArr[i8] & 255) | i9;
            x0(size() - 2);
            if (i10 == i7) {
                this.f14166b = t0Var.b();
                u0.b(t0Var);
            } else {
                t0Var.f14247b = i10;
            }
            return (short) i11;
        }
        throw new EOFException();
    }

    @Override // okio.BufferedSource
    public boolean request(long j6) {
        if (this.f14167e >= j6) {
            return true;
        }
        return false;
    }

    @Override // okio.BufferedSource
    public byte[] s() {
        return u0(size());
    }

    @Override // okio.BufferedSource
    public int s0(m0 m0Var) {
        s5.h.f(m0Var, "options");
        int i6 = c6.a.i(this, m0Var, false, 2, null);
        if (i6 == -1) {
            return -1;
        }
        skip(m0Var.f()[i6].z());
        return i6;
    }

    public final long size() {
        return this.f14167e;
    }

    @Override // okio.BufferedSource
    public void skip(long j6) {
        while (j6 > 0) {
            t0 t0Var = this.f14166b;
            if (t0Var != null) {
                int min = (int) Math.min(j6, t0Var.f14248c - t0Var.f14247b);
                long j7 = min;
                x0(size() - j7);
                j6 -= j7;
                int i6 = t0Var.f14247b + min;
                t0Var.f14247b = i6;
                if (i6 == t0Var.f14248c) {
                    this.f14166b = t0Var.b();
                    u0.b(t0Var);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // okio.Source
    public w0 timeout() {
        return w0.NONE;
    }

    public String toString() {
        return y0().toString();
    }

    @Override // okio.BufferedSource
    public boolean u() {
        if (this.f14167e == 0) {
            return true;
        }
        return false;
    }

    public byte[] u0(long j6) {
        if (j6 >= 0 && j6 <= 2147483647L) {
            if (size() >= j6) {
                byte[] bArr = new byte[(int) j6];
                readFully(bArr);
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j6).toString());
    }

    public String v0(long j6, Charset charset) {
        s5.h.f(charset, "charset");
        if (j6 >= 0 && j6 <= 2147483647L) {
            if (this.f14167e >= j6) {
                if (j6 == 0) {
                    return "";
                }
                t0 t0Var = this.f14166b;
                s5.h.c(t0Var);
                int i6 = t0Var.f14247b;
                if (i6 + j6 > t0Var.f14248c) {
                    return new String(u0(j6), charset);
                }
                int i7 = (int) j6;
                String str = new String(t0Var.f14246a, i6, i7, charset);
                int i8 = t0Var.f14247b + i7;
                t0Var.f14247b = i8;
                this.f14167e -= j6;
                if (i8 == t0Var.f14248c) {
                    this.f14166b = t0Var.b();
                    u0.b(t0Var);
                }
                return str;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(("byteCount: " + j6).toString());
    }

    public String w0() {
        return v0(this.f14167e, kotlin.text.d.f13351b);
    }

    @Override // okio.BufferedSource
    public void x(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        if (size() >= j6) {
            eVar.write(this, j6);
        } else {
            eVar.write(this, size());
            throw new EOFException();
        }
    }

    public final void x0(long j6) {
        this.f14167e = j6;
    }

    public final e y(e eVar, long j6, long j7) {
        s5.h.f(eVar, "out");
        long j8 = j6;
        okio.b.b(size(), j8, j7);
        if (j7 != 0) {
            eVar.x0(eVar.size() + j7);
            t0 t0Var = this.f14166b;
            while (true) {
                s5.h.c(t0Var);
                int i6 = t0Var.f14248c;
                int i7 = t0Var.f14247b;
                if (j8 < i6 - i7) {
                    break;
                }
                j8 -= i6 - i7;
                t0Var = t0Var.f14251f;
            }
            t0 t0Var2 = t0Var;
            long j9 = j7;
            while (j9 > 0) {
                s5.h.c(t0Var2);
                t0 d6 = t0Var2.d();
                int i8 = d6.f14247b + ((int) j8);
                d6.f14247b = i8;
                d6.f14248c = Math.min(i8 + ((int) j9), d6.f14248c);
                t0 t0Var3 = eVar.f14166b;
                if (t0Var3 == null) {
                    d6.f14252g = d6;
                    d6.f14251f = d6;
                    eVar.f14166b = d6;
                } else {
                    s5.h.c(t0Var3);
                    t0 t0Var4 = t0Var3.f14252g;
                    s5.h.c(t0Var4);
                    t0Var4.c(d6);
                }
                j9 -= d6.f14248c - d6.f14247b;
                t0Var2 = t0Var2.f14251f;
                j8 = 0;
            }
        }
        return this;
    }

    public final f y0() {
        if (size() <= 2147483647L) {
            return z0((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    public final f z0(int i6) {
        if (i6 == 0) {
            return f.f14178h;
        }
        okio.b.b(size(), 0L, i6);
        t0 t0Var = this.f14166b;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i8 < i6) {
            s5.h.c(t0Var);
            int i10 = t0Var.f14248c;
            int i11 = t0Var.f14247b;
            if (i10 != i11) {
                i8 += i10 - i11;
                i9++;
                t0Var = t0Var.f14251f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i9];
        int[] iArr = new int[i9 * 2];
        t0 t0Var2 = this.f14166b;
        int i12 = 0;
        while (i7 < i6) {
            s5.h.c(t0Var2);
            bArr[i12] = t0Var2.f14246a;
            i7 += t0Var2.f14248c - t0Var2.f14247b;
            iArr[i12] = Math.min(i7, i6);
            iArr[i12 + i9] = t0Var2.f14247b;
            t0Var2.f14249d = true;
            i12++;
            t0Var2 = t0Var2.f14251f;
        }
        return new v0(bArr, iArr);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(e.this.size(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream
        public int read() {
            if (e.this.size() > 0) {
                return e.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return e.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) {
            s5.h.f(bArr, "sink");
            return e.this.read(bArr, i6, i7);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        s5.h.f(byteBuffer, "source");
        int remaining = byteBuffer.remaining();
        int i6 = remaining;
        while (i6 > 0) {
            t0 A0 = A0(1);
            int min = Math.min(i6, 8192 - A0.f14248c);
            byteBuffer.get(A0.f14246a, A0.f14248c, min);
            i6 -= min;
            A0.f14248c += min;
        }
        this.f14167e += remaining;
        return remaining;
    }

    public int read(byte[] bArr, int i6, int i7) {
        s5.h.f(bArr, "sink");
        okio.b.b(bArr.length, i6, i7);
        t0 t0Var = this.f14166b;
        if (t0Var == null) {
            return -1;
        }
        int min = Math.min(i7, t0Var.f14248c - t0Var.f14247b);
        byte[] bArr2 = t0Var.f14246a;
        int i8 = t0Var.f14247b;
        kotlin.collections.g.d(bArr2, bArr, i6, i8, i8 + min);
        t0Var.f14247b += min;
        x0(size() - min);
        if (t0Var.f14247b == t0Var.f14248c) {
            this.f14166b = t0Var.b();
            u0.b(t0Var);
        }
        return min;
    }

    @Override // okio.Sink
    public void write(e eVar, long j6) {
        t0 t0Var;
        s5.h.f(eVar, "source");
        if (eVar != this) {
            okio.b.b(eVar.size(), 0L, j6);
            while (j6 > 0) {
                t0 t0Var2 = eVar.f14166b;
                s5.h.c(t0Var2);
                int i6 = t0Var2.f14248c;
                s5.h.c(eVar.f14166b);
                if (j6 < i6 - r1.f14247b) {
                    t0 t0Var3 = this.f14166b;
                    if (t0Var3 != null) {
                        s5.h.c(t0Var3);
                        t0Var = t0Var3.f14252g;
                    } else {
                        t0Var = null;
                    }
                    if (t0Var != null && t0Var.f14250e) {
                        if ((t0Var.f14248c + j6) - (t0Var.f14249d ? 0 : t0Var.f14247b) <= 8192) {
                            t0 t0Var4 = eVar.f14166b;
                            s5.h.c(t0Var4);
                            t0Var4.g(t0Var, (int) j6);
                            eVar.x0(eVar.size() - j6);
                            x0(size() + j6);
                            return;
                        }
                    }
                    t0 t0Var5 = eVar.f14166b;
                    s5.h.c(t0Var5);
                    eVar.f14166b = t0Var5.e((int) j6);
                }
                t0 t0Var6 = eVar.f14166b;
                s5.h.c(t0Var6);
                long j7 = t0Var6.f14248c - t0Var6.f14247b;
                eVar.f14166b = t0Var6.b();
                t0 t0Var7 = this.f14166b;
                if (t0Var7 == null) {
                    this.f14166b = t0Var6;
                    t0Var6.f14252g = t0Var6;
                    t0Var6.f14251f = t0Var6;
                } else {
                    s5.h.c(t0Var7);
                    t0 t0Var8 = t0Var7.f14252g;
                    s5.h.c(t0Var8);
                    t0Var8.c(t0Var6).a();
                }
                eVar.x0(eVar.size() - j7);
                x0(size() + j7);
                j6 -= j7;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // okio.BufferedSink
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public e z() {
        return this;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public e a() {
        return this;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.BufferedSink, okio.Sink, java.io.Flushable
    public void flush() {
    }

    @Override // okio.Source
    public long read(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        if (j6 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j6 > size()) {
            j6 = size();
        }
        eVar.write(this, j6);
        return j6;
    }
}
