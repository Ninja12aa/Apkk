package g5;

import g5.b;
import java.util.HashMap;
import s4.p;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f28150a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f28151b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public boolean f28152c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f28153d;

    /* renamed from: e, reason: collision with root package name */
    public e3.a f28154e;

    a() {
    }

    public static a b(p pVar) {
        if (pVar == null) {
            return null;
        }
        return (a) n5.d.a(a.class, pVar.c("Gx::SlideNavigation::Components"));
    }

    public z2.b a(b.a aVar) {
        return (z2.b) this.f28151b.get(aVar);
    }

    public void c(p pVar) {
        pVar.g("Gx::SlideNavigation::Components", this);
    }

    public void d(b.a aVar, z2.b bVar) {
        this.f28151b.put(aVar, bVar);
    }
}
