package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class s0 implements BufferedSource {

    /* renamed from: b, reason: collision with root package name */
    public final Source f14239b;

    /* renamed from: e, reason: collision with root package name */
    public final e f14240e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14241f;

    public s0(Source source) {
        s5.h.f(source, "source");
        this.f14239b = source;
        this.f14240e = new e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (r4 == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append("Expected a digit or '-' but was 0x");
        r2 = java.lang.Integer.toString(r8, kotlin.text.a.a(16));
        s5.h.e(r2, "toString(...)");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A() {
        n0(1L);
        long j6 = 0;
        while (true) {
            long j7 = j6 + 1;
            if (!request(j7)) {
                break;
            }
            byte R = this.f14240e.R(j6);
            if ((R < 48 || R > 57) && !(j6 == 0 && R == 45)) {
                break;
            }
            j6 = j7;
        }
        return this.f14240e.A();
    }

    @Override // okio.BufferedSource
    public String C(long j6) {
        long j7;
        if (j6 >= 0) {
            if (j6 == Long.MAX_VALUE) {
                j7 = Long.MAX_VALUE;
            } else {
                j7 = j6 + 1;
            }
            long c7 = c((byte) 10, 0L, j7);
            if (c7 != -1) {
                return c6.a.g(this.f14240e, c7);
            }
            if (j7 < Long.MAX_VALUE && request(j7) && this.f14240e.R(j7 - 1) == 13 && request(j7 + 1) && this.f14240e.R(j7) == 10) {
                return c6.a.g(this.f14240e, j7);
            }
            e eVar = new e();
            e eVar2 = this.f14240e;
            eVar2.y(eVar, 0L, Math.min(32, eVar2.size()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f14240e.size(), j6) + " content=" + eVar.Q().j() + (char) 8230);
        }
        throw new IllegalArgumentException(("limit < 0: " + j6).toString());
    }

    @Override // okio.BufferedSource
    public String K(Charset charset) {
        s5.h.f(charset, "charset");
        this.f14240e.O(this.f14239b);
        return this.f14240e.K(charset);
    }

    @Override // okio.BufferedSource
    public int M() {
        n0(1L);
        byte R = this.f14240e.R(0L);
        if ((R & 224) == 192) {
            n0(2L);
        } else if ((R & 240) == 224) {
            n0(3L);
        } else if ((R & 248) == 240) {
            n0(4L);
        }
        return this.f14240e.M();
    }

    @Override // okio.BufferedSource
    public f Q() {
        this.f14240e.O(this.f14239b);
        return this.f14240e.Q();
    }

    @Override // okio.BufferedSource
    public String X() {
        return C(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public int Y() {
        n0(4L);
        return this.f14240e.Y();
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    public e a() {
        return this.f14240e;
    }

    public long b(byte b7) {
        return c(b7, 0L, Long.MAX_VALUE);
    }

    public long c(byte b7, long j6, long j7) {
        if (!this.f14241f) {
            if (0 <= j6 && j6 <= j7) {
                long j8 = j6;
                while (j8 < j7) {
                    byte b8 = b7;
                    long j9 = j7;
                    long S = this.f14240e.S(b8, j8, j9);
                    if (S != -1) {
                        return S;
                    }
                    long size = this.f14240e.size();
                    if (size >= j9 || this.f14239b.read(this.f14240e, 8192L) == -1) {
                        break;
                    }
                    j8 = Math.max(j8, size);
                    b7 = b8;
                    j7 = j9;
                }
                return -1L;
            }
            throw new IllegalArgumentException(("fromIndex=" + j6 + " toIndex=" + j7).toString());
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f14241f) {
            this.f14241f = true;
            this.f14239b.close();
            this.f14240e.b();
        }
    }

    @Override // okio.BufferedSource
    public String f(long j6) {
        n0(j6);
        return this.f14240e.f(j6);
    }

    @Override // okio.BufferedSource
    public short g0() {
        n0(2L);
        return this.f14240e.g0();
    }

    @Override // okio.BufferedSource
    public f i(long j6) {
        n0(j6);
        return this.f14240e.i(j6);
    }

    @Override // okio.BufferedSource
    public long i0() {
        n0(8L);
        return this.f14240e.i0();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f14241f;
    }

    @Override // okio.BufferedSource
    public long j0(Sink sink) {
        s5.h.f(sink, "sink");
        long j6 = 0;
        while (this.f14239b.read(this.f14240e, 8192L) != -1) {
            long j7 = this.f14240e.j();
            if (j7 > 0) {
                j6 += j7;
                sink.write(this.f14240e, j7);
            }
        }
        if (this.f14240e.size() > 0) {
            long size = j6 + this.f14240e.size();
            e eVar = this.f14240e;
            sink.write(eVar, eVar.size());
            return size;
        }
        return j6;
    }

    @Override // okio.BufferedSource
    public void n0(long j6) {
        if (request(j6)) {
        } else {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    public BufferedSource peek() {
        return j0.c(new p0(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append("Expected leading [0-9a-fA-F] character but was 0x");
        r2 = java.lang.Integer.toString(r2, kotlin.text.a.a(16));
        s5.h.e(r2, "toString(...)");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // okio.BufferedSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long q0() {
        n0(1L);
        int i6 = 0;
        while (true) {
            int i7 = i6 + 1;
            if (!request(i7)) {
                break;
            }
            byte R = this.f14240e.R(i6);
            if ((R < 48 || R > 57) && ((R < 97 || R > 102) && (R < 65 || R > 70))) {
                break;
            }
            i6 = i7;
        }
        return this.f14240e.q0();
    }

    @Override // okio.BufferedSource
    public InputStream r0() {
        return new a();
    }

    @Override // okio.Source
    public long read(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        if (j6 >= 0) {
            if (!this.f14241f) {
                if (this.f14240e.size() == 0) {
                    if (j6 == 0) {
                        return 0L;
                    }
                    if (this.f14239b.read(this.f14240e, 8192L) == -1) {
                        return -1L;
                    }
                }
                return this.f14240e.read(eVar, Math.min(j6, this.f14240e.size()));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    @Override // okio.BufferedSource
    public byte readByte() {
        n0(1L);
        return this.f14240e.readByte();
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] bArr) {
        s5.h.f(bArr, "sink");
        try {
            n0(bArr.length);
            this.f14240e.readFully(bArr);
        } catch (EOFException e6) {
            int i6 = 0;
            while (this.f14240e.size() > 0) {
                e eVar = this.f14240e;
                int read = eVar.read(bArr, i6, (int) eVar.size());
                if (read != -1) {
                    i6 += read;
                } else {
                    throw new AssertionError();
                }
            }
            throw e6;
        }
    }

    @Override // okio.BufferedSource
    public int readInt() {
        n0(4L);
        return this.f14240e.readInt();
    }

    @Override // okio.BufferedSource
    public long readLong() {
        n0(8L);
        return this.f14240e.readLong();
    }

    @Override // okio.BufferedSource
    public short readShort() {
        n0(2L);
        return this.f14240e.readShort();
    }

    @Override // okio.BufferedSource
    public boolean request(long j6) {
        if (j6 >= 0) {
            if (this.f14241f) {
                throw new IllegalStateException("closed");
            }
            while (this.f14240e.size() < j6) {
                if (this.f14239b.read(this.f14240e, 8192L) == -1) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
    }

    @Override // okio.BufferedSource
    public byte[] s() {
        this.f14240e.O(this.f14239b);
        return this.f14240e.s();
    }

    @Override // okio.BufferedSource
    public int s0(m0 m0Var) {
        s5.h.f(m0Var, "options");
        if (this.f14241f) {
            throw new IllegalStateException("closed");
        }
        do {
            int h6 = c6.a.h(this.f14240e, m0Var, true);
            if (h6 != -2) {
                if (h6 == -1) {
                    return -1;
                }
                this.f14240e.skip(m0Var.f()[h6].z());
                return h6;
            }
        } while (this.f14239b.read(this.f14240e, 8192L) != -1);
        return -1;
    }

    @Override // okio.BufferedSource
    public void skip(long j6) {
        if (!this.f14241f) {
            while (j6 > 0) {
                if (this.f14240e.size() == 0 && this.f14239b.read(this.f14240e, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j6, this.f14240e.size());
                this.f14240e.skip(min);
                j6 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Source
    public w0 timeout() {
        return this.f14239b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f14239b + ')';
    }

    @Override // okio.BufferedSource
    public boolean u() {
        if (!this.f14241f) {
            if (this.f14240e.u() && this.f14239b.read(this.f14240e, 8192L) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSource
    public void x(e eVar, long j6) {
        s5.h.f(eVar, "sink");
        try {
            n0(j6);
            this.f14240e.x(eVar, j6);
        } catch (EOFException e6) {
            eVar.O(this.f14240e);
            throw e6;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() {
            s0 s0Var = s0.this;
            if (!s0Var.f14241f) {
                return (int) Math.min(s0Var.f14240e.size(), Integer.MAX_VALUE);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            s0.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            s0 s0Var = s0.this;
            if (!s0Var.f14241f) {
                if (s0Var.f14240e.size() == 0) {
                    s0 s0Var2 = s0.this;
                    if (s0Var2.f14239b.read(s0Var2.f14240e, 8192L) == -1) {
                        return -1;
                    }
                }
                return s0.this.f14240e.readByte() & 255;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return s0.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public long transferTo(OutputStream outputStream) {
            s5.h.f(outputStream, "out");
            if (!s0.this.f14241f) {
                long j6 = 0;
                while (true) {
                    if (s0.this.f14240e.size() == 0) {
                        s0 s0Var = s0.this;
                        if (s0Var.f14239b.read(s0Var.f14240e, 8192L) == -1) {
                            return j6;
                        }
                    }
                    j6 += s0.this.f14240e.size();
                    e.O0(s0.this.f14240e, outputStream, 0L, 2, null);
                }
            } else {
                throw new IOException("closed");
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) {
            s5.h.f(bArr, "data");
            if (!s0.this.f14241f) {
                b.b(bArr.length, i6, i7);
                if (s0.this.f14240e.size() == 0) {
                    s0 s0Var = s0.this;
                    if (s0Var.f14239b.read(s0Var.f14240e, 8192L) == -1) {
                        return -1;
                    }
                }
                return s0.this.f14240e.read(bArr, i6, i7);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        s5.h.f(byteBuffer, "sink");
        if (this.f14240e.size() == 0 && this.f14239b.read(this.f14240e, 8192L) == -1) {
            return -1;
        }
        return this.f14240e.read(byteBuffer);
    }
}
