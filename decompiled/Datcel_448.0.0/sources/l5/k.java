package l5;

import b5.m;
import g5.C0759b;
import g5.C0764g;
import g5.M;
import j5.AbstractC0876n;
import j5.C0869g;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import m5.InterfaceC0992a;
import m5.InterfaceC0993b;
import o5.n;
import o5.s;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: b, reason: collision with root package name */
    public static final Y7.b f14196b = new Y7.b(26);

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0993b f14197a;

    public k(InterfaceC0993b interfaceC0993b) {
        this.f14197a = interfaceC0993b;
    }

    public final g a(g gVar, C0764g c0764g, C0759b c0759b, m mVar, s sVar, boolean z8, P6.c cVar) {
        g gVar2;
        o5.c cVar2;
        g gVar3 = gVar;
        C0759b c0759b2 = c0759b;
        boolean isEmpty = ((C0978a) gVar3.f14179c).f14161a.f14685a.isEmpty();
        C0978a c0978a = (C0978a) gVar3.f14179c;
        if (isEmpty && !c0978a.f14162b) {
            return gVar3;
        }
        AbstractC0876n.b("Can't have a merge that is an overwrite", ((s) c0759b2.f12170a.f13393a) == null);
        if (!c0764g.isEmpty()) {
            c0759b2 = C0759b.f12169b.k(c0764g, c0759b2);
        }
        s sVar2 = c0978a.f14161a.f14685a;
        c0759b2.getClass();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : c0759b2.f12170a.f13394b) {
            hashMap.put((o5.c) entry.getKey(), new C0759b((C0869g) entry.getValue()));
        }
        loop1: while (true) {
            gVar2 = gVar3;
            for (Map.Entry entry2 : hashMap.entrySet()) {
                cVar2 = (o5.c) entry2.getKey();
                if (sVar2.h(cVar2)) {
                    break;
                }
            }
            gVar3 = b(gVar2, new C0764g(cVar2), ((C0759b) entry2.getValue()).v(sVar2.r(cVar2)), mVar, sVar, z8, cVar);
        }
        for (Map.Entry entry3 : hashMap.entrySet()) {
            o5.c cVar3 = (o5.c) entry3.getKey();
            boolean z9 = !c0978a.a(cVar3) && ((s) ((C0759b) entry3.getValue()).f12170a.f13393a) == null;
            if (!sVar2.h(cVar3) && !z9) {
                gVar2 = b(gVar2, new C0764g(cVar3), ((C0759b) entry3.getValue()).v(sVar2.r(cVar3)), mVar, sVar, z8, cVar);
            }
        }
        return gVar2;
    }

    public final g b(g gVar, C0764g c0764g, s sVar, m mVar, s sVar2, boolean z8, P6.c cVar) {
        o5.m g2;
        C0978a c0978a = (C0978a) gVar.f14179c;
        InterfaceC0993b interfaceC0993b = this.f14197a;
        if (!z8) {
            interfaceC0993b = interfaceC0993b.c();
        }
        InterfaceC0993b interfaceC0993b2 = interfaceC0993b;
        boolean isEmpty = c0764g.isEmpty();
        o5.m mVar2 = c0978a.f14161a;
        boolean z9 = true;
        if (isEmpty) {
            g2 = interfaceC0993b2.b(mVar2, new o5.m(sVar, interfaceC0993b2.f()), null);
        } else if (!interfaceC0993b2.d() || c0978a.f14163c) {
            o5.c z10 = c0764g.z();
            if (!c0978a.b(c0764g) && c0764g.size() > 1) {
                return gVar;
            }
            C0764g C8 = c0764g.C();
            s f9 = mVar2.f14685a.r(z10).f(C8, sVar);
            if (z10.equals(o5.c.f14662d)) {
                g2 = interfaceC0993b2.h(mVar2, f9);
            } else {
                g2 = interfaceC0993b2.g(c0978a.f14161a, z10, f9, C8, f14196b, null);
            }
        } else {
            AbstractC0876n.b("An empty path should have been caught in the other branch", !c0764g.isEmpty());
            o5.c z11 = c0764g.z();
            g2 = interfaceC0993b2.b(mVar2, mVar2.v(z11, mVar2.f14685a.r(z11).f(c0764g.C(), sVar)), null);
        }
        if (!c0978a.f14162b && !c0764g.isEmpty()) {
            z9 = false;
        }
        g gVar2 = new g(2, (C0978a) gVar.f14178b, new C0978a(g2, z9, interfaceC0993b2.d()));
        return d(gVar2, c0764g, mVar, new s3.k(mVar, gVar2, sVar2, 28), cVar);
    }

    public final g c(g gVar, C0764g c0764g, s sVar, m mVar, s sVar2, P6.c cVar) {
        InterfaceC0993b interfaceC0993b;
        C0978a c0978a;
        s t5;
        s sVar3 = sVar;
        C0978a c0978a2 = (C0978a) gVar.f14178b;
        s3.k kVar = new s3.k(mVar, gVar, sVar2, 28);
        boolean isEmpty = c0764g.isEmpty();
        InterfaceC0993b interfaceC0993b2 = this.f14197a;
        C0978a c0978a3 = (C0978a) gVar.f14178b;
        o5.m mVar2 = c0978a3.f14161a;
        if (isEmpty) {
            return gVar.z(interfaceC0993b2.b(mVar2, new o5.m(sVar3, interfaceC0993b2.f()), cVar), true, interfaceC0993b2.d());
        }
        o5.c z8 = c0764g.z();
        o5.c cVar2 = o5.c.f14662d;
        boolean equals = z8.equals(cVar2);
        boolean z9 = c0978a2.f14162b;
        if (equals) {
            return gVar.z(interfaceC0993b2.h(mVar2, sVar3), z9, c0978a2.f14163c);
        }
        C0764g C8 = c0764g.C();
        s r9 = c0978a2.f14161a.f14685a.r(z8);
        if (C8.isEmpty()) {
            interfaceC0993b = interfaceC0993b2;
        } else {
            if (c0978a3.a(z8)) {
                t5 = mVar2.f14685a.r(z8);
                interfaceC0993b = interfaceC0993b2;
            } else {
                if (sVar2 != null) {
                    interfaceC0993b = interfaceC0993b2;
                    c0978a = new C0978a(new o5.m(sVar2, n.f14688a), true, false);
                } else {
                    interfaceC0993b = interfaceC0993b2;
                    c0978a = (C0978a) gVar.f14179c;
                }
                t5 = mVar.t(z8, c0978a);
            }
            sVar3 = t5 != null ? (C8.y().equals(cVar2) && t5.m(C8.A()).isEmpty()) ? t5 : t5.f(C8, sVar3) : o5.k.f14683e;
        }
        if (r9.equals(sVar3)) {
            return gVar;
        }
        return gVar.z(interfaceC0993b.g(c0978a2.f14161a, z8, sVar3, C8, kVar, cVar), z9, interfaceC0993b.d());
    }

    public final g d(g gVar, C0764g c0764g, m mVar, InterfaceC0992a interfaceC0992a, P6.c cVar) {
        s t5;
        o5.m g2;
        s a2;
        C0978a c0978a = (C0978a) gVar.f14178b;
        if (mVar.c0(c0764g) != null) {
            return gVar;
        }
        boolean isEmpty = c0764g.isEmpty();
        InterfaceC0993b interfaceC0993b = this.f14197a;
        C0978a c0978a2 = (C0978a) gVar.f14179c;
        if (isEmpty) {
            AbstractC0876n.b("If change path is empty, we must have complete server data", c0978a2.f14162b);
            if (c0978a2.f14163c) {
                s k2 = gVar.k();
                if (!(k2 instanceof o5.f)) {
                    k2 = o5.k.f14683e;
                }
                a2 = mVar.u(k2);
            } else {
                a2 = ((M) mVar.f9451b).a((C0764g) mVar.f9452c, gVar.k(), Collections.EMPTY_LIST, false);
            }
            g2 = interfaceC0993b.b(c0978a.f14161a, new o5.m(a2, interfaceC0993b.f()), cVar);
        } else {
            o5.c z8 = c0764g.z();
            boolean equals = z8.equals(o5.c.f14662d);
            o5.m mVar2 = c0978a.f14161a;
            o5.m mVar3 = c0978a2.f14161a;
            if (equals) {
                AbstractC0876n.b("Can't have a priority with additional path components", c0764g.size() == 1);
                s v9 = mVar.v(c0764g, mVar2.f14685a, mVar3.f14685a);
                if (v9 != null) {
                    g2 = interfaceC0993b.h(mVar2, v9);
                }
                g2 = mVar2;
            } else {
                C0764g C8 = c0764g.C();
                if (c0978a.a(z8)) {
                    s v10 = mVar.v(c0764g, mVar2.f14685a, mVar3.f14685a);
                    s sVar = mVar2.f14685a;
                    t5 = v10 != null ? sVar.r(z8).f(C8, v10) : sVar.r(z8);
                } else {
                    t5 = mVar.t(z8, c0978a2);
                }
                if (t5 != null) {
                    g2 = interfaceC0993b.g(c0978a.f14161a, z8, t5, C8, interfaceC0992a, cVar);
                }
                g2 = mVar2;
            }
        }
        return gVar.z(g2, c0978a.f14162b || c0764g.isEmpty(), interfaceC0993b.d());
    }
}
