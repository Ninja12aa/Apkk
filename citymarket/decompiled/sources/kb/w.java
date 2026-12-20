package kb;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class w implements g {

    /* renamed from: a, reason: collision with root package name */
    public final f f30277a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f30278b;

    /* renamed from: c, reason: collision with root package name */
    public final b0 f30279c;

    public static final class a extends OutputStream {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            w.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            w wVar = w.this;
            if (wVar.f30278b) {
                return;
            }
            wVar.flush();
        }

        public String toString() {
            return w.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            w wVar = w.this;
            if (wVar.f30278b) {
                throw new IOException("closed");
            }
            wVar.f30277a.writeByte((byte) i10);
            w.this.Q();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i10, int i11) {
            aa.k.f(bArr, "data");
            w wVar = w.this;
            if (wVar.f30278b) {
                throw new IOException("closed");
            }
            wVar.f30277a.write(bArr, i10, i11);
            w.this.Q();
        }
    }

    public w(b0 b0Var) {
        aa.k.f(b0Var, "sink");
        this.f30279c = b0Var;
        this.f30277a = new f();
    }

    @Override // kb.g
    public g B() {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        long N = this.f30277a.N();
        if (N > 0) {
            this.f30279c.s0(this.f30277a, N);
        }
        return this;
    }

    @Override // kb.g
    public g N0(long j10) {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.N0(j10);
        return Q();
    }

    @Override // kb.g
    public g Q() {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        long c10 = this.f30277a.c();
        if (c10 > 0) {
            this.f30279c.s0(this.f30277a, c10);
        }
        return this;
    }

    @Override // kb.g
    public OutputStream R0() {
        return new a();
    }

    @Override // kb.g
    public long S0(d0 d0Var) {
        aa.k.f(d0Var, "source");
        long j10 = 0;
        while (true) {
            long G0 = d0Var.G0(this.f30277a, 8192);
            if (G0 == -1) {
                return j10;
            }
            j10 += G0;
            Q();
        }
    }

    @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f30278b) {
            return;
        }
        try {
            if (this.f30277a.N() > 0) {
                b0 b0Var = this.f30279c;
                f fVar = this.f30277a;
                b0Var.s0(fVar, fVar.N());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f30279c.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f30278b = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // kb.g, kb.b0, java.io.Flushable
    public void flush() {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.f30277a.N() > 0) {
            b0 b0Var = this.f30279c;
            f fVar = this.f30277a;
            b0Var.s0(fVar, fVar.N());
        }
        this.f30279c.flush();
    }

    @Override // kb.g
    public g g0(String str) {
        aa.k.f(str, "string");
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.g0(str);
        return Q();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f30278b;
    }

    @Override // kb.g
    public f l() {
        return this.f30277a;
    }

    @Override // kb.b0
    public e0 m() {
        return this.f30279c.m();
    }

    @Override // kb.g
    public g o0(String str, int i10, int i11) {
        aa.k.f(str, "string");
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.o0(str, i10, i11);
        return Q();
    }

    @Override // kb.g
    public g p0(long j10) {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.p0(j10);
        return Q();
    }

    @Override // kb.g
    public g q0(i iVar) {
        aa.k.f(iVar, "byteString");
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.q0(iVar);
        return Q();
    }

    @Override // kb.b0
    public void s0(f fVar, long j10) {
        aa.k.f(fVar, "source");
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.s0(fVar, j10);
        Q();
    }

    public String toString() {
        return "buffer(" + this.f30279c + PolyshapeWriter.KEY_ARG_END;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        aa.k.f(byteBuffer, "source");
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        int write = this.f30277a.write(byteBuffer);
        Q();
        return write;
    }

    @Override // kb.g
    public g writeByte(int i10) {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.writeByte(i10);
        return Q();
    }

    @Override // kb.g
    public g writeInt(int i10) {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.writeInt(i10);
        return Q();
    }

    @Override // kb.g
    public g writeShort(int i10) {
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.writeShort(i10);
        return Q();
    }

    @Override // kb.g
    public g write(byte[] bArr) {
        aa.k.f(bArr, "source");
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.write(bArr);
        return Q();
    }

    @Override // kb.g
    public g write(byte[] bArr, int i10, int i11) {
        aa.k.f(bArr, "source");
        if (!(!this.f30278b)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f30277a.write(bArr, i10, i11);
        return Q();
    }
}
