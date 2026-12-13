package g5;

import a1.C0355g;
import j5.C0875m;
import j5.InterfaceC0872j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class M implements e5.u {

    /* renamed from: d, reason: collision with root package name */
    public static final C0355g f12160d = new C0355g(16);

    /* renamed from: a, reason: collision with root package name */
    public Object f12161a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12162b;

    /* renamed from: c, reason: collision with root package name */
    public Object f12163c;

    public /* synthetic */ M(C0771n c0771n, Object obj, Object obj2) {
        this.f12163c = c0771n;
        this.f12161a = obj;
        this.f12162b = obj2;
    }

    public static C0759b b(ArrayList arrayList, InterfaceC0872j interfaceC0872j, C0764g c0764g) {
        C0759b c0759b = C0759b.f12169b;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            H h9 = (H) it.next();
            if (interfaceC0872j.g(h9)) {
                C0764g c0764g2 = h9.f12148b;
                if (h9.c()) {
                    if (c0764g.x(c0764g2)) {
                        c0759b = c0759b.i(C0764g.B(c0764g, c0764g2), h9.b());
                    } else if (c0764g2.x(c0764g)) {
                        c0759b = c0759b.i(C0764g.f12192d, h9.b().m(C0764g.B(c0764g2, c0764g)));
                    }
                } else if (c0764g.x(c0764g2)) {
                    c0759b = c0759b.k(C0764g.B(c0764g, c0764g2), h9.a());
                } else if (c0764g2.x(c0764g)) {
                    C0764g B8 = C0764g.B(c0764g2, c0764g);
                    if (B8.isEmpty()) {
                        c0759b = c0759b.k(C0764g.f12192d, h9.a());
                    } else {
                        o5.s A8 = h9.a().A(B8);
                        if (A8 != null) {
                            c0759b = c0759b.i(C0764g.f12192d, A8);
                        }
                    }
                }
            }
        }
        return c0759b;
    }

    public o5.s a(C0764g c0764g, o5.s sVar, List list, boolean z8) {
        if (!list.isEmpty() || z8) {
            C0759b x8 = ((C0759b) this.f12161a).x(c0764g);
            if (z8 || !x8.f12170a.isEmpty()) {
                if (!z8 && sVar == null && x8.A(C0764g.f12192d) == null) {
                    return null;
                }
                C0759b b9 = b((ArrayList) this.f12162b, new I0.f(4, list, c0764g, z8), c0764g);
                if (sVar == null) {
                    sVar = o5.k.f14683e;
                }
                return b9.v(sVar);
            }
        } else {
            o5.s A8 = ((C0759b) this.f12161a).A(c0764g);
            if (A8 != null) {
                return A8;
            }
            C0759b x9 = ((C0759b) this.f12161a).x(c0764g);
            if (!x9.f12170a.isEmpty()) {
                if (sVar == null && x9.A(C0764g.f12192d) == null) {
                    return null;
                }
                if (sVar == null) {
                    sVar = o5.k.f14683e;
                }
                return x9.v(sVar);
            }
        }
        return sVar;
    }

    public List c(b5.c cVar) {
        l5.j jVar = (l5.j) this.f12161a;
        E e9 = (E) this.f12163c;
        if (cVar != null) {
            e9.f12144h.X("Listen at " + jVar.f14191a.f14189a + " failed: " + cVar.toString());
            return e9.l(jVar.f14191a, null, cVar, false);
        }
        l5.i iVar = jVar.f14191a;
        F f9 = (F) this.f12162b;
        if (f9 != null) {
            e9.getClass();
            return (List) e9.f12143g.e(new T6.c(3, e9, f9));
        }
        C0764g c0764g = iVar.f14189a;
        e9.getClass();
        return (List) e9.f12143g.e(new T6.c(2, e9, c0764g));
    }

    @Override // e5.u
    public void g(String str, String str2) {
        b5.c c3 = C0771n.c(str, str2);
        C0764g c0764g = (C0764g) this.f12161a;
        C0771n c0771n = (C0771n) this.f12163c;
        if (c3 == null) {
            c0771n.f12231e.b(c0764g);
        }
        c0771n.i((C0875m) this.f12162b, c3, c0764g);
    }

    public M(E e9, l5.j jVar) {
        this.f12163c = e9;
        this.f12161a = jVar;
        this.f12162b = e9.m(jVar.f14191a);
    }
}
