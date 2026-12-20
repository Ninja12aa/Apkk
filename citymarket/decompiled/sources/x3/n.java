package x3;

import e3.i0;
import e3.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import k3.b0;
import u3.g0;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private static int f36061a = -1;

    private static class b implements Comparator {

        /* renamed from: a, reason: collision with root package name */
        private final f3.h f36062a;

        public b(f3.h hVar) {
            this.f36062a = hVar;
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(k3.v vVar, k3.v vVar2) {
            int compare = new c().compare(vVar.p(), vVar2.p());
            if (compare != 0) {
                return compare;
            }
            boolean z10 = vVar.n() == this.f36062a;
            boolean z11 = vVar2.n() == this.f36062a;
            if (!z10 || z11) {
                return (!z11 || z10) ? 0 : 1;
            }
            return -1;
        }
    }

    private static class c implements Comparator {
        private c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(o3.a aVar, o3.a aVar2) {
            if (!n.m(aVar) || !n.m(aVar2)) {
                throw new IllegalArgumentException("PlatformScoreComparator can only handle valid platforms.");
            }
            int b10 = g0.f34458c.b();
            boolean z10 = aVar.d() == b10;
            boolean z11 = aVar2.d() == b10;
            if (z10 && !z11) {
                return -1;
            }
            if (z11 && !z10) {
                return 1;
            }
            p f10 = aVar.f();
            p f11 = aVar2.f();
            if (f11.b(f10) && !f10.b(f11)) {
                return -1;
            }
            if (f10.b(f11) && !f11.b(f10)) {
                return 1;
            }
            y e10 = aVar.e();
            y e11 = aVar2.e();
            if (e10.b() || e11.b()) {
                if (!e10.b() && e11.b()) {
                    return -1;
                }
                if (!e11.b() && e10.b()) {
                    return 1;
                }
            } else {
                if (e10.c(e11)) {
                    return -1;
                }
                if (e11.c(e10)) {
                    return 1;
                }
            }
            return 0;
        }
    }

    private static k3.v b(List list, f3.h hVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k3.v vVar = (k3.v) it.next();
            if (l(vVar, hVar)) {
                arrayList.add(vVar);
            }
        }
        Collections.sort(arrayList, new b(hVar));
        if (arrayList.size() != 0) {
            return (k3.v) arrayList.get(0);
        }
        return null;
    }

    public static b0 c(List list) {
        if (list == null || list.size() == 0) {
            return b0.c();
        }
        f3.h hVar = f3.h.PORTRAIT;
        k3.v b10 = b(list, hVar);
        f3.h hVar2 = f3.h.LANDSCAPE;
        k3.v b11 = b(list, hVar2);
        f3.h e10 = e();
        f3.h hVar3 = f3.h.UNDEFINED;
        if (e10 != hVar3) {
            if (e10 == hVar2 && b10 != null && b10.n() == hVar3) {
                b10 = null;
            }
            if (e10 == hVar && b11 != null && b11.n() == hVar3) {
                b11 = null;
            }
        }
        return new b0(b10, b11);
    }

    private static int d() {
        Iterator it = i().iterator();
        while (it.hasNext()) {
            int c10 = ((o3.a) it.next()).c();
            if (c10 > 0) {
                return c10;
            }
        }
        return 0;
    }

    public static f3.h e() {
        f3.h c10;
        i0 n10 = g0.f34456a.get().n();
        if (n10 != null && (c10 = f3.h.c(String.valueOf(n10.a("@DefaultLayoutOrientation")))) != f3.h.UNDEFINED) {
            return c10;
        }
        List i10 = i();
        return i10.size() != 0 ? ((o3.a) i10.get(0)).a() : f3.h.UNDEFINED;
    }

    public static int f() {
        if (f36061a == -1) {
            f36061a = d();
        }
        return f36061a;
    }

    public static o3.a g() {
        List i10 = i();
        return i10.size() != 0 ? (o3.a) i10.get(0) : o3.a.i();
    }

    public static String h() {
        List i10 = i();
        return i10.size() != 0 ? ((o3.a) i10.get(0)).b() : "";
    }

    public static List i() {
        return j(g0.f34456a.get());
    }

    public static List j(z zVar) {
        ArrayList arrayList = new ArrayList();
        o3.c t10 = zVar.h().t();
        if (t10 != null) {
            for (o3.a aVar : t10.d()) {
                if (m(aVar)) {
                    arrayList.add(aVar);
                }
            }
        }
        Collections.sort(arrayList, new c());
        return arrayList;
    }

    public static boolean k(k3.v vVar) {
        return m(vVar.p());
    }

    private static boolean l(k3.v vVar, f3.h hVar) {
        if (!k(vVar)) {
            return false;
        }
        f3.h n10 = vVar.n();
        return n10 == hVar || n10 == f3.h.UNDEFINED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(o3.a aVar) {
        if ((aVar.d() == 0 || aVar.d() == g0.f34458c.b()) && aVar.f().a(g0.f34458c.j())) {
            return aVar.e().b() || !aVar.e().c(g0.f34458c.getOSVersion());
        }
        return false;
    }

    public static void n() {
        f36061a = -1;
    }
}
