package v4;

import e3.a0;
import e3.d0;
import e3.o0;
import e3.t0;
import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Map;
import u3.f0;
import u3.g0;
import y3.n0;

/* loaded from: classes.dex */
class l implements s3.b {
    l() {
    }

    private static void l(d0 d0Var) {
        if (d0Var != null && d0Var.h0() == f3.b.Offline) {
            throw new IllegalStateException(String.format("Object %s only supports OFFLINE but is being called via RemoteApplicationServer.", d0Var.getName()));
        }
    }

    @Override // s3.b
    public c3.c a(String str) {
        o0 u10 = g0.f34456a.getDefinition().u(str);
        l(u10);
        return new p(str, u10);
    }

    @Override // s3.b
    public x3.r b(File file, String str, n0 n0Var) {
        f0 a10 = g0.f34461f.a(g0.f34456a.get().f27247h.u(str), file, n0Var);
        return a10.f34449a == 201 ? x3.r.h(a10.a("object_id")) : x3.r.c(a10.f34454f, "");
    }

    @Override // s3.b
    public c3.b c(String str) {
        a0 n10 = g0.f34456a.getDefinition().n(str);
        l(n10);
        return (n10 == null || !(n10 instanceof o0)) ? (n10 == null || !(n10 instanceof e3.k)) ? new c(str) : new n((e3.k) n10) : new p(str, (o0) n10);
    }

    @Override // s3.b
    public List d(String str, Map map) {
        return q.e(str, map);
    }

    @Override // s3.b
    public List e(String str, Map map) {
        return q.a(str, map);
    }

    @Override // s3.b
    public s3.c f(s3.a aVar, int i10, int i11, int i12, Date date) {
        l(aVar.d().getParent());
        return new o().a(aVar, i10, i11, i12, date);
    }

    @Override // s3.b
    public c3.b g(String str, String str2) {
        return c(str2);
    }

    @Override // s3.b
    public boolean h() {
        return true;
    }

    @Override // s3.b
    public d3.m i(String str, Map map) {
        return q.d(str, map);
    }

    @Override // s3.b
    public List j(String str, Map map) {
        return q.b(str, map);
    }

    @Override // s3.b
    public c3.a k(String str) {
        t0 f10 = g0.f34456a.getDefinition().f(str);
        l(f10);
        return new m(str, f10);
    }
}
