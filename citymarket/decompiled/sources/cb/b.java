package cb;

import aa.k;
import bb.i;
import com.fasterxml.jackson.core.JsonFactory;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import ha.q;
import ha.r;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kb.b0;
import kb.d0;
import kb.e0;
import kb.h;
import kb.m;
import org.apache.commons.io.IOUtils;
import va.d0;
import va.n;
import va.u;
import va.v;
import va.z;

/* loaded from: classes3.dex */
public final class b implements bb.d {

    /* renamed from: h, reason: collision with root package name */
    public static final d f5892h = new d(null);

    /* renamed from: a, reason: collision with root package name */
    private int f5893a;

    /* renamed from: b, reason: collision with root package name */
    private final cb.a f5894b;

    /* renamed from: c, reason: collision with root package name */
    private u f5895c;

    /* renamed from: d, reason: collision with root package name */
    private final z f5896d;

    /* renamed from: e, reason: collision with root package name */
    private final ab.f f5897e;

    /* renamed from: f, reason: collision with root package name */
    private final h f5898f;

    /* renamed from: g, reason: collision with root package name */
    private final kb.g f5899g;

    private abstract class a implements d0 {

        /* renamed from: a, reason: collision with root package name */
        private final m f5900a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f5901b;

        public a() {
            this.f5900a = new m(b.this.f5898f.m());
        }

        @Override // kb.d0
        public long G0(kb.f fVar, long j10) {
            k.f(fVar, "sink");
            try {
                return b.this.f5898f.G0(fVar, j10);
            } catch (IOException e10) {
                b.this.getConnection().z();
                b();
                throw e10;
            }
        }

        protected final boolean a() {
            return this.f5901b;
        }

        public final void b() {
            if (b.this.f5893a == 6) {
                return;
            }
            if (b.this.f5893a == 5) {
                b.this.q(this.f5900a);
                b.this.f5893a = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.f5893a);
            }
        }

        protected final void c(boolean z10) {
            this.f5901b = z10;
        }

        @Override // kb.d0
        public e0 m() {
            return this.f5900a;
        }
    }

    /* renamed from: cb.b$b, reason: collision with other inner class name */
    private final class C0106b implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final m f5903a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f5904b;

        public C0106b() {
            this.f5903a = new m(b.this.f5899g.m());
        }

        @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f5904b) {
                return;
            }
            this.f5904b = true;
            b.this.f5899g.g0("0\r\n\r\n");
            b.this.q(this.f5903a);
            b.this.f5893a = 3;
        }

        @Override // kb.b0, java.io.Flushable
        public synchronized void flush() {
            if (this.f5904b) {
                return;
            }
            b.this.f5899g.flush();
        }

        @Override // kb.b0
        public e0 m() {
            return this.f5903a;
        }

        @Override // kb.b0
        public void s0(kb.f fVar, long j10) {
            k.f(fVar, "source");
            if (!(!this.f5904b)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j10 == 0) {
                return;
            }
            b.this.f5899g.p0(j10);
            b.this.f5899g.g0(IOUtils.LINE_SEPARATOR_WINDOWS);
            b.this.f5899g.s0(fVar, j10);
            b.this.f5899g.g0(IOUtils.LINE_SEPARATOR_WINDOWS);
        }
    }

    private final class c extends a {

        /* renamed from: d, reason: collision with root package name */
        private long f5906d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f5907e;

        /* renamed from: f, reason: collision with root package name */
        private final v f5908f;

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f5909g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(b bVar, v vVar) {
            super();
            k.f(vVar, ImagesContract.URL);
            this.f5909g = bVar;
            this.f5908f = vVar;
            this.f5906d = -1L;
            this.f5907e = true;
        }

        private final void d() {
            CharSequence G0;
            if (this.f5906d != -1) {
                this.f5909g.f5898f.x0();
            }
            try {
                this.f5906d = this.f5909g.f5898f.T0();
                String x02 = this.f5909g.f5898f.x0();
                if (x02 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                G0 = r.G0(x02);
                String obj = G0.toString();
                if (this.f5906d < 0 || (obj.length() > 0 && !q.B(obj, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f5906d + obj + JsonFactory.DEFAULT_QUOTE_CHAR);
                }
                if (this.f5906d == 0) {
                    this.f5907e = false;
                    b bVar = this.f5909g;
                    bVar.f5895c = bVar.f5894b.a();
                    z zVar = this.f5909g.f5896d;
                    k.c(zVar);
                    n m10 = zVar.m();
                    v vVar = this.f5908f;
                    u uVar = this.f5909g.f5895c;
                    k.c(uVar);
                    bb.e.f(m10, vVar, uVar);
                    b();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        @Override // cb.b.a, kb.d0
        public long G0(kb.f fVar, long j10) {
            k.f(fVar, "sink");
            if (!(j10 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (!(true ^ a())) {
                throw new IllegalStateException("closed".toString());
            }
            if (!this.f5907e) {
                return -1L;
            }
            long j11 = this.f5906d;
            if (j11 == 0 || j11 == -1) {
                d();
                if (!this.f5907e) {
                    return -1L;
                }
            }
            long G0 = super.G0(fVar, Math.min(j10, this.f5906d));
            if (G0 != -1) {
                this.f5906d -= G0;
                return G0;
            }
            this.f5909g.getConnection().z();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            b();
            throw protocolException;
        }

        @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f5907e && !wa.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f5909g.getConnection().z();
                b();
            }
            c(true);
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(aa.g gVar) {
            this();
        }
    }

    private final class e extends a {

        /* renamed from: d, reason: collision with root package name */
        private long f5910d;

        public e(long j10) {
            super();
            this.f5910d = j10;
            if (j10 == 0) {
                b();
            }
        }

        @Override // cb.b.a, kb.d0
        public long G0(kb.f fVar, long j10) {
            k.f(fVar, "sink");
            if (!(j10 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (!(true ^ a())) {
                throw new IllegalStateException("closed".toString());
            }
            long j11 = this.f5910d;
            if (j11 == 0) {
                return -1L;
            }
            long G0 = super.G0(fVar, Math.min(j11, j10));
            if (G0 == -1) {
                b.this.getConnection().z();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                b();
                throw protocolException;
            }
            long j12 = this.f5910d - G0;
            this.f5910d = j12;
            if (j12 == 0) {
                b();
            }
            return G0;
        }

        @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f5910d != 0 && !wa.c.p(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.getConnection().z();
                b();
            }
            c(true);
        }
    }

    private final class f implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final m f5912a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f5913b;

        public f() {
            this.f5912a = new m(b.this.f5899g.m());
        }

        @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f5913b) {
                return;
            }
            this.f5913b = true;
            b.this.q(this.f5912a);
            b.this.f5893a = 3;
        }

        @Override // kb.b0, java.io.Flushable
        public void flush() {
            if (this.f5913b) {
                return;
            }
            b.this.f5899g.flush();
        }

        @Override // kb.b0
        public e0 m() {
            return this.f5912a;
        }

        @Override // kb.b0
        public void s0(kb.f fVar, long j10) {
            k.f(fVar, "source");
            if (!(!this.f5913b)) {
                throw new IllegalStateException("closed".toString());
            }
            wa.c.i(fVar.N(), 0L, j10);
            b.this.f5899g.s0(fVar, j10);
        }
    }

    private final class g extends a {

        /* renamed from: d, reason: collision with root package name */
        private boolean f5915d;

        public g() {
            super();
        }

        @Override // cb.b.a, kb.d0
        public long G0(kb.f fVar, long j10) {
            k.f(fVar, "sink");
            if (!(j10 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            if (!(!a())) {
                throw new IllegalStateException("closed".toString());
            }
            if (this.f5915d) {
                return -1L;
            }
            long G0 = super.G0(fVar, j10);
            if (G0 != -1) {
                return G0;
            }
            this.f5915d = true;
            b();
            return -1L;
        }

        @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.f5915d) {
                b();
            }
            c(true);
        }
    }

    public b(z zVar, ab.f fVar, h hVar, kb.g gVar) {
        k.f(fVar, "connection");
        k.f(hVar, "source");
        k.f(gVar, "sink");
        this.f5896d = zVar;
        this.f5897e = fVar;
        this.f5898f = hVar;
        this.f5899g = gVar;
        this.f5894b = new cb.a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(m mVar) {
        e0 i10 = mVar.i();
        mVar.j(e0.f30227d);
        i10.a();
        i10.b();
    }

    private final boolean r(va.b0 b0Var) {
        return q.n("chunked", b0Var.d(HttpHeaders.TRANSFER_ENCODING), true);
    }

    private final boolean s(va.d0 d0Var) {
        return q.n("chunked", va.d0.j(d0Var, HttpHeaders.TRANSFER_ENCODING, null, 2, null), true);
    }

    private final b0 t() {
        if (this.f5893a == 1) {
            this.f5893a = 2;
            return new C0106b();
        }
        throw new IllegalStateException(("state: " + this.f5893a).toString());
    }

    private final d0 u(v vVar) {
        if (this.f5893a == 4) {
            this.f5893a = 5;
            return new c(this, vVar);
        }
        throw new IllegalStateException(("state: " + this.f5893a).toString());
    }

    private final d0 v(long j10) {
        if (this.f5893a == 4) {
            this.f5893a = 5;
            return new e(j10);
        }
        throw new IllegalStateException(("state: " + this.f5893a).toString());
    }

    private final b0 w() {
        if (this.f5893a == 1) {
            this.f5893a = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f5893a).toString());
    }

    private final d0 x() {
        if (this.f5893a == 4) {
            this.f5893a = 5;
            getConnection().z();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f5893a).toString());
    }

    @Override // bb.d
    public void a() {
        this.f5899g.flush();
    }

    @Override // bb.d
    public void b(va.b0 b0Var) {
        k.f(b0Var, "request");
        i iVar = i.f5293a;
        Proxy.Type type = getConnection().A().b().type();
        k.e(type, "connection.route().proxy.type()");
        z(b0Var.f(), iVar.a(b0Var, type));
    }

    @Override // bb.d
    public d0.a c(boolean z10) {
        int i10 = this.f5893a;
        boolean z11 = true;
        if (i10 != 1 && i10 != 3) {
            z11 = false;
        }
        if (!z11) {
            throw new IllegalStateException(("state: " + this.f5893a).toString());
        }
        try {
            bb.k a10 = bb.k.f5296d.a(this.f5894b.b());
            d0.a k10 = new d0.a().p(a10.f5297a).g(a10.f5298b).m(a10.f5299c).k(this.f5894b.a());
            if (z10 && a10.f5298b == 100) {
                return null;
            }
            if (a10.f5298b == 100) {
                this.f5893a = 3;
                return k10;
            }
            this.f5893a = 4;
            return k10;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on " + getConnection().A().a().l().o(), e10);
        }
    }

    @Override // bb.d
    public void cancel() {
        getConnection().d();
    }

    @Override // bb.d
    public b0 d(va.b0 b0Var, long j10) {
        k.f(b0Var, "request");
        if (b0Var.a() != null && b0Var.a().d()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (r(b0Var)) {
            return t();
        }
        if (j10 != -1) {
            return w();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // bb.d
    public kb.d0 e(va.d0 d0Var) {
        long s10;
        k.f(d0Var, "response");
        if (!bb.e.b(d0Var)) {
            s10 = 0;
        } else {
            if (s(d0Var)) {
                return u(d0Var.C().j());
            }
            s10 = wa.c.s(d0Var);
            if (s10 == -1) {
                return x();
            }
        }
        return v(s10);
    }

    @Override // bb.d
    public long f(va.d0 d0Var) {
        k.f(d0Var, "response");
        if (!bb.e.b(d0Var)) {
            return 0L;
        }
        if (s(d0Var)) {
            return -1L;
        }
        return wa.c.s(d0Var);
    }

    @Override // bb.d
    public void g() {
        this.f5899g.flush();
    }

    @Override // bb.d
    public ab.f getConnection() {
        return this.f5897e;
    }

    public final void y(va.d0 d0Var) {
        k.f(d0Var, "response");
        long s10 = wa.c.s(d0Var);
        if (s10 == -1) {
            return;
        }
        kb.d0 v10 = v(s10);
        wa.c.I(v10, Api.BaseClientBuilder.API_PRIORITY_OTHER, TimeUnit.MILLISECONDS);
        v10.close();
    }

    public final void z(u uVar, String str) {
        k.f(uVar, "headers");
        k.f(str, "requestLine");
        if (!(this.f5893a == 0)) {
            throw new IllegalStateException(("state: " + this.f5893a).toString());
        }
        this.f5899g.g0(str).g0(IOUtils.LINE_SEPARATOR_WINDOWS);
        int size = uVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f5899g.g0(uVar.m(i10)).g0(": ").g0(uVar.q(i10)).g0(IOUtils.LINE_SEPARATOR_WINDOWS);
        }
        this.f5899g.g0(IOUtils.LINE_SEPARATOR_WINDOWS);
        this.f5893a = 1;
    }
}
