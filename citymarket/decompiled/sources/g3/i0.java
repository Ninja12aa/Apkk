package g3;

import com.genexus.android.core.controls.b1;
import com.genexus.android.core.externalobjects.DirectoryAPI;
import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import e3.v0;
import e3.x0;
import g3.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import y3.n2;
import y3.p0;
import y3.x2;

/* loaded from: classes.dex */
class i0 implements q, b0, e0 {

    /* renamed from: a, reason: collision with root package name */
    private q f28040a;

    /* renamed from: b, reason: collision with root package name */
    private String f28041b;

    /* renamed from: c, reason: collision with root package name */
    private n f28042c;

    public i0(t3.b bVar) {
        this.f28040a = s.b(bVar.c("target"));
        this.f28041b = bVar.getString("@propName");
        this.f28042c = x3.v.d(bVar.l("@exprDataType")) ? s.c(bVar.l("@exprDataType")) : new n(q.a.UNKNOWN);
    }

    private static String a(q qVar) {
        if (qVar instanceof l0) {
            return ((l0) qVar).getName();
        }
        if (qVar instanceof e0) {
            return a(((e0) qVar).u());
        }
        return null;
    }

    @Override // g3.b0
    public String B0() {
        String str = null;
        for (i0 i0Var = this; i0Var != null; i0Var = (i0) n5.d.a(i0.class, i0Var.u())) {
            str = str != null ? String.format("%s.%s", i0Var.f28041b, str) : i0Var.f28041b;
            l0 l0Var = (l0) n5.d.a(l0.class, i0Var.u());
            if (l0Var != null) {
                String name = l0Var.getName();
                return l0Var.a() == q.a.SDT ? String.format("%s.%s", name, str) : name;
            }
        }
        return null;
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        this.f28040a.C(hashMap);
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        q.b h10 = c0Var.h(this.f28040a);
        if (h10.q()) {
            return h10;
        }
        if (h10.o() == q.a.CONTROL) {
            return com.genexus.android.layout.c.e(c0Var.g(), (b1) h10.p(), this.f28041b);
        }
        if (h10.o() == q.a.COLLECTION) {
            r3.a c10 = h10.c();
            if (this.f28041b.equalsIgnoreCase(PropertiesTypeAPI.PROPERTY_COUNT)) {
                return q.b.E(c10.size());
            }
            if (this.f28041b.equalsIgnoreCase("CurrentItem")) {
                return v.b(c10, c10.q());
            }
        } else {
            q.a o10 = h10.o();
            q.a aVar = q.a.SDT;
            if (o10 == aVar || h10.o() == q.a.BC) {
                r3.b f10 = h10.f();
                r3.f t02 = f10.t0(this.f28041b);
                if (t02 != null) {
                    return q.b.u(t02);
                }
                e3.j0 p12 = f10.getLevel().p1(this.f28041b);
                if (p12 == null || !p12.d()) {
                    return v.f(f10, this.f28041b, this.f28042c.f28050a);
                }
                r3.f fVar = new r3.f();
                fVar.H(aVar);
                f10.K(this.f28041b, fVar);
                return q.b.u(fVar);
            }
            q.a o11 = h10.o();
            q.a aVar2 = q.a.PANEL;
            if (o11 == aVar2) {
                x0 x0Var = (x0) n5.d.a(x0.class, h10.p());
                if (x0Var != null) {
                    v0 f11 = x0Var.f(this.f28041b);
                    if (f11 != null) {
                        return new q.b(aVar2, f11);
                    }
                } else {
                    v0 v0Var = (v0) n5.d.a(v0.class, h10.p());
                    if (v0Var != null) {
                        if ("list".equalsIgnoreCase(this.f28041b)) {
                            return new q.b(aVar2, v0Var.b());
                        }
                        if ("detail".equalsIgnoreCase(this.f28041b)) {
                            return new q.b(aVar2, v0Var.a());
                        }
                    }
                }
            } else {
                if (h10.o() == q.a.EXTERNAL_OBJECT) {
                    return ((com.genexus.android.core.externalapi.h) h10.p()).execute(this, c0Var, this.f28041b, Collections.emptyList());
                }
                if (h10.o() == q.a.DIRECTORY) {
                    if (DirectoryAPI.PROPERTY_APPLICATION_DATA_PATH.equalsIgnoreCase(this.f28041b)) {
                        return q.b.x(n2.e());
                    }
                    if (DirectoryAPI.PROPERTY_TEMPORARY_FILES_PATH.equalsIgnoreCase(this.f28041b)) {
                        return q.b.x(n2.j());
                    }
                    if (DirectoryAPI.PROPERTY_EXTERNAL_FILES_PATH.equalsIgnoreCase(this.f28041b)) {
                        return q.b.x(n2.g());
                    }
                    if (DirectoryAPI.PROPERTY_CACHE_FILES_PATH.equalsIgnoreCase(this.f28041b)) {
                        return q.b.x(n2.j());
                    }
                } else {
                    if (f3.c.g(h10.m().Q0().c())) {
                        return p0.j(c0Var.g().c().e(), h10, this.f28041b);
                    }
                    if (f3.c.l(h10.m().Q0().c())) {
                        return x2.a(h10, this.f28041b);
                    }
                    if (f3.c.b(h10.m().Q0().c())) {
                        return y3.i.a(h10, this.f28041b);
                    }
                    if (f3.c.f(h10.m().Q0().c())) {
                        return y3.e0.a(h10, this.f28041b);
                    }
                    if (h10.o() == q.a.GEOPOINT) {
                        return h4.a.f28639a.d(h10, this.f28041b);
                    }
                }
            }
        }
        throw new IllegalArgumentException(String.format("Unknown property ('%s').", toString()));
    }

    @Override // g3.q
    public boolean U0() {
        return this.f28040a.U0();
    }

    public String toString() {
        return String.format("%s.%s", this.f28040a, this.f28041b);
    }

    @Override // g3.e0, g3.d0
    public q u() {
        return this.f28040a;
    }

    @Override // g3.b0
    public String v() {
        return a(this);
    }

    @Override // g3.b0
    public boolean w(c0 c0Var, q.b bVar) {
        q.b h10 = c0Var.h(this.f28040a);
        if (h10.q()) {
            return false;
        }
        q.a o10 = h10.o();
        q.a aVar = q.a.COLLECTION;
        if (o10 == aVar && this.f28041b.equalsIgnoreCase("CurrentItem")) {
            r3.f fVar = (r3.f) n5.d.a(r3.f.class, h10.c());
            r3.b f10 = bVar.f();
            if (fVar != null && f10 != null && fVar.contains(f10)) {
                fVar.y(f10);
                return true;
            }
        } else {
            if (h10.o() == q.a.SDT || h10.o() == aVar || h10.o() == q.a.BC || h10.o() == q.a.BC_LEVEL) {
                r3.b f11 = h10.f();
                return f11.b(this.f28041b, v.h(bVar, f11.N(this.f28041b)));
            }
            if (h10.m() != null && f3.c.i(h10.m().Q0().c()) && o.f28053a.contains(this.f28041b)) {
                q qVar = this.f28040a;
                if (qVar instanceof b0) {
                    return ((b0) qVar).w(c0Var, bVar);
                }
                if (qVar instanceof l0) {
                    c0Var.i(((l0) qVar).getName(), bVar);
                    return true;
                }
            } else if (h10.o() == q.a.EXTERNAL_OBJECT) {
                com.genexus.android.core.externalapi.h hVar = (com.genexus.android.core.externalapi.h) h10.p();
                ArrayList arrayList = new ArrayList();
                arrayList.add(v.h(bVar, null));
                return hVar.execute("set" + this.f28041b, arrayList).e().b();
            }
        }
        return false;
    }
}
