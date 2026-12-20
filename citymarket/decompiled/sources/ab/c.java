package ab;

import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import jb.d;
import kb.b0;
import kb.d0;
import kb.l;
import kb.q;
import va.c0;
import va.d0;
import va.e0;
import va.r;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private boolean f556a;

    /* renamed from: b, reason: collision with root package name */
    private final f f557b;

    /* renamed from: c, reason: collision with root package name */
    private final e f558c;

    /* renamed from: d, reason: collision with root package name */
    private final r f559d;

    /* renamed from: e, reason: collision with root package name */
    private final d f560e;

    /* renamed from: f, reason: collision with root package name */
    private final bb.d f561f;

    private final class a extends kb.k {

        /* renamed from: b, reason: collision with root package name */
        private boolean f562b;

        /* renamed from: c, reason: collision with root package name */
        private long f563c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f564d;

        /* renamed from: e, reason: collision with root package name */
        private final long f565e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f566f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, b0 b0Var, long j10) {
            super(b0Var);
            aa.k.f(b0Var, "delegate");
            this.f566f = cVar;
            this.f565e = j10;
        }

        private final IOException a(IOException iOException) {
            if (this.f562b) {
                return iOException;
            }
            this.f562b = true;
            return this.f566f.a(this.f563c, false, true, iOException);
        }

        @Override // kb.k, kb.b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f564d) {
                return;
            }
            this.f564d = true;
            long j10 = this.f565e;
            if (j10 != -1 && this.f563c != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // kb.k, kb.b0, java.io.Flushable
        public void flush() {
            try {
                super.flush();
            } catch (IOException e10) {
                throw a(e10);
            }
        }

        @Override // kb.k, kb.b0
        public void s0(kb.f fVar, long j10) {
            aa.k.f(fVar, "source");
            if (!(!this.f564d)) {
                throw new IllegalStateException("closed".toString());
            }
            long j11 = this.f565e;
            if (j11 == -1 || this.f563c + j10 <= j11) {
                try {
                    super.s0(fVar, j10);
                    this.f563c += j10;
                    return;
                } catch (IOException e10) {
                    throw a(e10);
                }
            }
            throw new ProtocolException("expected " + this.f565e + " bytes but received " + (this.f563c + j10));
        }
    }

    public final class b extends l {

        /* renamed from: b, reason: collision with root package name */
        private long f567b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f568c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f569d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f570e;

        /* renamed from: f, reason: collision with root package name */
        private final long f571f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ c f572g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(c cVar, d0 d0Var, long j10) {
            super(d0Var);
            aa.k.f(d0Var, "delegate");
            this.f572g = cVar;
            this.f571f = j10;
            this.f568c = true;
            if (j10 == 0) {
                b(null);
            }
        }

        @Override // kb.l, kb.d0
        public long G0(kb.f fVar, long j10) {
            aa.k.f(fVar, "sink");
            if (!(!this.f570e)) {
                throw new IllegalStateException("closed".toString());
            }
            try {
                long G0 = a().G0(fVar, j10);
                if (this.f568c) {
                    this.f568c = false;
                    this.f572g.i().w(this.f572g.g());
                }
                if (G0 == -1) {
                    b(null);
                    return -1L;
                }
                long j11 = this.f567b + G0;
                long j12 = this.f571f;
                if (j12 != -1 && j11 > j12) {
                    throw new ProtocolException("expected " + this.f571f + " bytes but received " + j11);
                }
                this.f567b = j11;
                if (j11 == j12) {
                    b(null);
                }
                return G0;
            } catch (IOException e10) {
                throw b(e10);
            }
        }

        public final IOException b(IOException iOException) {
            if (this.f569d) {
                return iOException;
            }
            this.f569d = true;
            if (iOException == null && this.f568c) {
                this.f568c = false;
                this.f572g.i().w(this.f572g.g());
            }
            return this.f572g.a(this.f567b, true, false, iOException);
        }

        @Override // kb.l, kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f570e) {
                return;
            }
            this.f570e = true;
            try {
                super.close();
                b(null);
            } catch (IOException e10) {
                throw b(e10);
            }
        }
    }

    public c(e eVar, r rVar, d dVar, bb.d dVar2) {
        aa.k.f(eVar, "call");
        aa.k.f(rVar, "eventListener");
        aa.k.f(dVar, "finder");
        aa.k.f(dVar2, "codec");
        this.f558c = eVar;
        this.f559d = rVar;
        this.f560e = dVar;
        this.f561f = dVar2;
        this.f557b = dVar2.getConnection();
    }

    private final void t(IOException iOException) {
        this.f560e.h(iOException);
        this.f561f.getConnection().H(this.f558c, iOException);
    }

    public final IOException a(long j10, boolean z10, boolean z11, IOException iOException) {
        if (iOException != null) {
            t(iOException);
        }
        if (z11) {
            r rVar = this.f559d;
            e eVar = this.f558c;
            if (iOException != null) {
                rVar.s(eVar, iOException);
            } else {
                rVar.q(eVar, j10);
            }
        }
        if (z10) {
            if (iOException != null) {
                this.f559d.x(this.f558c, iOException);
            } else {
                this.f559d.v(this.f558c, j10);
            }
        }
        return this.f558c.s(this, z11, z10, iOException);
    }

    public final void b() {
        this.f561f.cancel();
    }

    public final b0 c(va.b0 b0Var, boolean z10) {
        aa.k.f(b0Var, "request");
        this.f556a = z10;
        c0 a10 = b0Var.a();
        aa.k.c(a10);
        long a11 = a10.a();
        this.f559d.r(this.f558c);
        return new a(this, this.f561f.d(b0Var, a11), a11);
    }

    public final void d() {
        this.f561f.cancel();
        this.f558c.s(this, true, true, null);
    }

    public final void e() {
        try {
            this.f561f.a();
        } catch (IOException e10) {
            this.f559d.s(this.f558c, e10);
            t(e10);
            throw e10;
        }
    }

    public final void f() {
        try {
            this.f561f.g();
        } catch (IOException e10) {
            this.f559d.s(this.f558c, e10);
            t(e10);
            throw e10;
        }
    }

    public final e g() {
        return this.f558c;
    }

    public final f h() {
        return this.f557b;
    }

    public final r i() {
        return this.f559d;
    }

    public final d j() {
        return this.f560e;
    }

    public final boolean k() {
        return !aa.k.a(this.f560e.d().l().h(), this.f557b.A().a().l().h());
    }

    public final boolean l() {
        return this.f556a;
    }

    public final d.AbstractC0239d m() {
        this.f558c.y();
        return this.f561f.getConnection().x(this);
    }

    public final void n() {
        this.f561f.getConnection().z();
    }

    public final void o() {
        this.f558c.s(this, true, false, null);
    }

    public final e0 p(va.d0 d0Var) {
        aa.k.f(d0Var, "response");
        try {
            String j10 = va.d0.j(d0Var, HttpHeaders.CONTENT_TYPE, null, 2, null);
            long f10 = this.f561f.f(d0Var);
            return new bb.h(j10, f10, q.d(new b(this, this.f561f.e(d0Var), f10)));
        } catch (IOException e10) {
            this.f559d.x(this.f558c, e10);
            t(e10);
            throw e10;
        }
    }

    public final d0.a q(boolean z10) {
        try {
            d0.a c10 = this.f561f.c(z10);
            if (c10 != null) {
                c10.l(this);
            }
            return c10;
        } catch (IOException e10) {
            this.f559d.x(this.f558c, e10);
            t(e10);
            throw e10;
        }
    }

    public final void r(va.d0 d0Var) {
        aa.k.f(d0Var, "response");
        this.f559d.y(this.f558c, d0Var);
    }

    public final void s() {
        this.f559d.z(this.f558c);
    }

    public final void u() {
        a(-1L, true, true, null);
    }

    public final void v(va.b0 b0Var) {
        aa.k.f(b0Var, "request");
        try {
            this.f559d.u(this.f558c);
            this.f561f.b(b0Var);
            this.f559d.t(this.f558c, b0Var);
        } catch (IOException e10) {
            this.f559d.s(this.f558c, e10);
            t(e10);
            throw e10;
        }
    }
}
