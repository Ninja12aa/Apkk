package kd;

import cd.j;
import dd.i;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import ld.r;
import ld.t;
import ld.x;
import ld.z;
import nc.n;
import nc.o;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static Map f30313a;

    private static class b extends f {
        private b() {
            super();
        }

        @Override // kd.c.f
        wc.a a(tc.b bVar, Object obj) {
            byte[] E = o.C(bVar.x()).E();
            return xd.e.a(E, 0) == 1 ? i.a(xd.a.g(E, 4, E.length)) : dd.d.a(xd.a.g(E, 4, E.length));
        }
    }

    /* renamed from: kd.c$c, reason: collision with other inner class name */
    private static class C0248c extends f {
        private C0248c() {
            super();
        }

        @Override // kd.c.f
        wc.a a(tc.b bVar, Object obj) {
            return new fd.b(bVar.w().E());
        }
    }

    private static class d extends f {
        private d() {
            super();
        }

        @Override // kd.c.f
        wc.a a(tc.b bVar, Object obj) {
            return new gd.b(kd.e.c(bVar.u()), bVar.w().H());
        }
    }

    private static class e extends f {
        private e() {
            super();
        }

        @Override // kd.c.f
        wc.a a(tc.b bVar, Object obj) {
            return new jd.c(bVar.w().E(), kd.e.e(cd.h.u(bVar.u().w())));
        }
    }

    private static abstract class f {
        private f() {
        }

        abstract wc.a a(tc.b bVar, Object obj);
    }

    private static class g extends f {
        private g() {
            super();
        }

        @Override // kd.c.f
        wc.a a(tc.b bVar, Object obj) {
            z.b f10;
            cd.i v10 = cd.i.v(bVar.u().w());
            if (v10 != null) {
                n u10 = v10.w().u();
                cd.n u11 = cd.n.u(bVar.x());
                f10 = new z.b(new x(v10.u(), kd.e.a(u10))).g(u11.v()).h(u11.w());
            } else {
                byte[] E = o.C(bVar.x()).E();
                f10 = new z.b(x.k(xd.e.a(E, 0))).f(E);
            }
            return f10.e();
        }
    }

    private static class h extends f {
        private h() {
            super();
        }

        @Override // kd.c.f
        wc.a a(tc.b bVar, Object obj) {
            t.b f10;
            j v10 = j.v(bVar.u().w());
            if (v10 != null) {
                n u10 = v10.x().u();
                cd.n u11 = cd.n.u(bVar.x());
                f10 = new t.b(new r(v10.u(), v10.w(), kd.e.a(u10))).g(u11.v()).h(u11.w());
            } else {
                byte[] E = o.C(bVar.x()).E();
                f10 = new t.b(r.i(xd.e.a(E, 0))).f(E);
            }
            return f10.e();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f30313a = hashMap;
        hashMap.put(cd.e.X, new d());
        f30313a.put(cd.e.Y, new d());
        f30313a.put(cd.e.f5978r, new e());
        f30313a.put(cd.e.f5982v, new C0248c());
        f30313a.put(cd.e.f5983w, new g());
        f30313a.put(cd.e.F, new h());
        f30313a.put(pc.a.f32836a, new g());
        f30313a.put(pc.a.f32837b, new h());
        f30313a.put(sc.a.F0, new b());
    }

    public static wc.a a(tc.b bVar) {
        return b(bVar, null);
    }

    public static wc.a b(tc.b bVar, Object obj) {
        tc.a u10 = bVar.u();
        f fVar = (f) f30313a.get(u10.u());
        if (fVar != null) {
            return fVar.a(bVar, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + u10.u());
    }
}
