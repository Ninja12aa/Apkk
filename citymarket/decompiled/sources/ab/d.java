package ab;

import ab.k;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.api.client.http.HttpMethods;
import db.n;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import n9.u;
import va.f0;
import va.r;
import va.v;
import va.z;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private k.b f573a;

    /* renamed from: b, reason: collision with root package name */
    private k f574b;

    /* renamed from: c, reason: collision with root package name */
    private int f575c;

    /* renamed from: d, reason: collision with root package name */
    private int f576d;

    /* renamed from: e, reason: collision with root package name */
    private int f577e;

    /* renamed from: f, reason: collision with root package name */
    private f0 f578f;

    /* renamed from: g, reason: collision with root package name */
    private final h f579g;

    /* renamed from: h, reason: collision with root package name */
    private final va.a f580h;

    /* renamed from: i, reason: collision with root package name */
    private final e f581i;

    /* renamed from: j, reason: collision with root package name */
    private final r f582j;

    public d(h hVar, va.a aVar, e eVar, r rVar) {
        aa.k.f(hVar, "connectionPool");
        aa.k.f(aVar, "address");
        aa.k.f(eVar, "call");
        aa.k.f(rVar, "eventListener");
        this.f579g = hVar;
        this.f580h = aVar;
        this.f581i = eVar;
        this.f582j = rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final f b(int i10, int i11, int i12, int i13, boolean z10) {
        List a10;
        f k10;
        Socket v10;
        if (this.f581i.r()) {
            throw new IOException("Canceled");
        }
        f k11 = this.f581i.k();
        if (k11 != null) {
            synchronized (k11) {
                try {
                    if (!k11.p() && g(k11.A().a().l())) {
                        v10 = null;
                        u uVar = u.f31761a;
                    }
                    v10 = this.f581i.v();
                    u uVar2 = u.f31761a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f581i.k() != null) {
                if (v10 == null) {
                    return k11;
                }
                throw new IllegalStateException("Check failed.".toString());
            }
            if (v10 != null) {
                wa.c.k(v10);
            }
            this.f582j.l(this.f581i, k11);
        }
        this.f575c = 0;
        this.f576d = 0;
        this.f577e = 0;
        if (!this.f579g.a(this.f580h, this.f581i, null, false)) {
            f0 f0Var = this.f578f;
            try {
                if (f0Var != null) {
                    aa.k.c(f0Var);
                    this.f578f = null;
                } else {
                    k.b bVar = this.f573a;
                    if (bVar != null) {
                        aa.k.c(bVar);
                        if (bVar.b()) {
                            k.b bVar2 = this.f573a;
                            aa.k.c(bVar2);
                            f0Var = bVar2.c();
                        }
                    }
                    k kVar = this.f574b;
                    if (kVar == null) {
                        kVar = new k(this.f580h, this.f581i.j().s(), this.f581i, this.f582j);
                        this.f574b = kVar;
                    }
                    k.b d10 = kVar.d();
                    this.f573a = d10;
                    a10 = d10.a();
                    if (this.f581i.r()) {
                        throw new IOException("Canceled");
                    }
                    if (!this.f579g.a(this.f580h, this.f581i, a10, false)) {
                        f0Var = d10.c();
                        f fVar = new f(this.f579g, f0Var);
                        this.f581i.x(fVar);
                        fVar.f(i10, i11, i12, i13, z10, this.f581i, this.f582j);
                        this.f581i.x(null);
                        this.f581i.j().s().a(fVar.A());
                        if (this.f579g.a(this.f580h, this.f581i, a10, true)) {
                            synchronized (fVar) {
                                this.f579g.e(fVar);
                                this.f581i.c(fVar);
                                u uVar3 = u.f31761a;
                            }
                            this.f582j.k(this.f581i, fVar);
                            return fVar;
                        }
                        k10 = this.f581i.k();
                        aa.k.c(k10);
                        this.f578f = f0Var;
                        wa.c.k(fVar.E());
                        this.f582j.k(this.f581i, k10);
                        return k10;
                    }
                }
                fVar.f(i10, i11, i12, i13, z10, this.f581i, this.f582j);
                this.f581i.x(null);
                this.f581i.j().s().a(fVar.A());
                if (this.f579g.a(this.f580h, this.f581i, a10, true)) {
                }
            } catch (Throwable th2) {
                this.f581i.x(null);
                throw th2;
            }
            a10 = null;
            f fVar2 = new f(this.f579g, f0Var);
            this.f581i.x(fVar2);
        }
        k10 = this.f581i.k();
        aa.k.c(k10);
        this.f582j.k(this.f581i, k10);
        return k10;
    }

    private final f c(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        k.b bVar;
        k kVar;
        while (true) {
            f b10 = b(i10, i11, i12, i13, z10);
            if (b10.u(z11)) {
                return b10;
            }
            b10.z();
            if (this.f578f == null && (bVar = this.f573a) != null && !bVar.b() && (kVar = this.f574b) != null && !kVar.b()) {
                throw new IOException("exhausted all routes");
            }
        }
    }

    private final f0 f() {
        f k10;
        if (this.f575c > 1 || this.f576d > 1 || this.f577e > 0 || (k10 = this.f581i.k()) == null) {
            return null;
        }
        synchronized (k10) {
            if (k10.q() != 0) {
                return null;
            }
            if (wa.c.g(k10.A().a().l(), this.f580h.l())) {
                return k10.A();
            }
            return null;
        }
    }

    public final bb.d a(z zVar, bb.g gVar) {
        aa.k.f(zVar, "client");
        aa.k.f(gVar, "chain");
        try {
            return c(gVar.f(), gVar.h(), gVar.j(), zVar.z(), zVar.F(), !aa.k.a(gVar.i().h(), HttpMethods.GET)).w(zVar, gVar);
        } catch (j e10) {
            h(e10.c());
            throw e10;
        } catch (IOException e11) {
            h(e11);
            throw new j(e11);
        }
    }

    public final va.a d() {
        return this.f580h;
    }

    public final boolean e() {
        k kVar;
        if (this.f575c == 0 && this.f576d == 0 && this.f577e == 0) {
            return false;
        }
        if (this.f578f != null) {
            return true;
        }
        f0 f10 = f();
        if (f10 != null) {
            this.f578f = f10;
            return true;
        }
        k.b bVar = this.f573a;
        if ((bVar == null || !bVar.b()) && (kVar = this.f574b) != null) {
            return kVar.b();
        }
        return true;
    }

    public final boolean g(v vVar) {
        aa.k.f(vVar, ImagesContract.URL);
        v l10 = this.f580h.l();
        return vVar.m() == l10.m() && aa.k.a(vVar.h(), l10.h());
    }

    public final void h(IOException iOException) {
        aa.k.f(iOException, "e");
        this.f578f = null;
        if ((iOException instanceof n) && ((n) iOException).f26430a == db.b.REFUSED_STREAM) {
            this.f575c++;
        } else if (iOException instanceof db.a) {
            this.f576d++;
        } else {
            this.f577e++;
        }
    }
}
