package e5;

import e3.u;
import java.io.Serializable;
import u3.g0;

/* loaded from: classes.dex */
public class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private d f27317a = d.DEFAULT;

    /* renamed from: b, reason: collision with root package name */
    private m2.c f27318b;

    /* renamed from: c, reason: collision with root package name */
    private m2.c f27319c;

    /* renamed from: d, reason: collision with root package name */
    private String f27320d;

    /* renamed from: e, reason: collision with root package name */
    private u f27321e;

    /* renamed from: f, reason: collision with root package name */
    private u f27322f;

    static u b() {
        return u.b(g0.f34458c.e() == f3.h.PORTRAIT ? 60.0f : 90.0f);
    }

    static u c() {
        return u.b(g0.f34458c.e() == f3.h.PORTRAIT ? 90.0f : 60.0f);
    }

    private void q(String str, u uVar, u uVar2) {
        float f10;
        u b10;
        if ("gx_default".equalsIgnoreCase(str)) {
            b10 = null;
            this.f27321e = null;
        } else {
            if ("custom".equalsIgnoreCase(str)) {
                this.f27321e = uVar;
                this.f27322f = uVar2;
                return;
            }
            if ("small".equalsIgnoreCase(str)) {
                if (g0.f34458c.e() == f3.h.PORTRAIT) {
                    this.f27321e = u.b(70.0f);
                    f10 = 60.0f;
                } else {
                    this.f27321e = u.b(55.0f);
                    f10 = 80.0f;
                }
            } else if ("medium".equalsIgnoreCase(str)) {
                this.f27321e = c();
                b10 = b();
            } else {
                if (!"large".equalsIgnoreCase(str)) {
                    return;
                }
                f10 = 90.0f;
                this.f27321e = u.b(90.0f);
            }
            b10 = u.b(f10);
        }
        this.f27322f = b10;
    }

    private void r(p3.i iVar) {
        q(iVar.c(), iVar.b(), iVar.a());
    }

    public d a() {
        return this.f27317a;
    }

    public m2.c d() {
        return this.f27318b;
    }

    public m2.c e() {
        return this.f27319c;
    }

    public u f() {
        return this.f27322f;
    }

    public String g() {
        return this.f27320d;
    }

    public u h() {
        return this.f27321e;
    }

    public void i(d dVar) {
        this.f27317a = dVar;
    }

    public void j(m2.c cVar) {
        this.f27318b = cVar;
    }

    public void k(m2.c cVar) {
        this.f27319c = cVar;
    }

    public void l(p3.j jVar) {
        if (jVar != null) {
            this.f27317a = d.b(p3.e.a(jVar));
            this.f27318b = m2.d.b(p3.e.b(jVar));
            this.f27319c = m2.d.b(p3.e.c(jVar));
            this.f27320d = p3.e.d(jVar);
            r(p3.e.e(jVar));
        }
    }

    void m(a aVar) {
        if (aVar != null) {
            if (aVar.a() != null) {
                this.f27317a = aVar.a();
            }
            if (aVar.d() != null) {
                this.f27318b = aVar.d();
            }
            if (aVar.e() != null) {
                this.f27319c = aVar.e();
            }
            if (aVar.g() != null) {
                this.f27320d = aVar.g();
            }
            if (aVar.h() != null) {
                this.f27321e = aVar.h();
            }
            if (aVar.f() != null) {
                this.f27322f = aVar.f();
            }
        }
    }

    public void n(u uVar) {
        this.f27322f = uVar;
    }

    public void o(String str) {
        this.f27320d = str;
    }

    public void p(String str) {
        q(str, null, null);
    }

    public void s(u uVar) {
        this.f27321e = uVar;
    }
}
