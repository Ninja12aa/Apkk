package g5;

import android.app.Activity;
import androidx.drawerlayout.widget.DrawerLayout;
import e3.e0;
import e5.l;
import g5.b;
import i2.r;
import i2.t;
import java.util.HashMap;
import k3.d0;
import s4.j;
import s4.p;

/* loaded from: classes.dex */
class d {

    /* renamed from: a, reason: collision with root package name */
    private final DrawerLayout f28174a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f28175b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private d0 f28176c;

    /* renamed from: d, reason: collision with root package name */
    private d0 f28177d;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28178a;

        static {
            int[] iArr = new int[b.a.values().length];
            f28178a = iArr;
            try {
                iArr[b.a.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28178a[b.a.Content.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28178a[b.a.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public d(DrawerLayout drawerLayout) {
        this.f28174a = drawerLayout;
    }

    public static z2.a a(b.a aVar) {
        int i10 = a.f28178a[aVar.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException(String.format("Invalid target: '%s'.", aVar));
        }
        return new z2.a(null, "[SlideNavigation]::" + aVar.toString());
    }

    public static int c(b.a aVar) {
        int i10 = a.f28178a[aVar.ordinal()];
        if (i10 == 1) {
            return 8388611;
        }
        if (i10 == 3) {
            return 8388613;
        }
        throw new IllegalArgumentException(String.format("Target '%s' does not have an associated gravity.", aVar.name()));
    }

    public static int e(b.a aVar) {
        int i10 = a.f28178a[aVar.ordinal()];
        if (i10 == 1) {
            return t.L;
        }
        if (i10 == 2) {
            return t.f29124v;
        }
        if (i10 == 3) {
            return t.Y;
        }
        throw new IllegalArgumentException(String.format("Invalid target: '%s'.", aVar));
    }

    private boolean g(b.a aVar, p pVar) {
        j jVar = (j) this.f28175b.get(aVar);
        if (jVar != null) {
            if (pVar != null) {
                boolean a10 = pVar.a(String.format("Gx::SlideNavigation::IsDrawerOpen::%s", aVar), false);
                jVar.L(a10);
                return a10;
            }
            jVar.L(false);
        }
        return false;
    }

    private void i(b.a aVar, p pVar) {
        pVar.g(String.format("Gx::SlideNavigation::IsDrawerOpen::%s", aVar), Boolean.valueOf(this.f28174a.C(c(aVar))));
    }

    public j b(b.a aVar) {
        return (j) this.f28175b.get(aVar);
    }

    public d0 d(Activity activity, b.a aVar, z2.b bVar) {
        e0 b10 = l.b(bVar.f36699b, bVar.f36700c);
        if (aVar != b.a.Left && aVar != b.a.Right) {
            d0 d0Var = new d0(y2.a.s(activity), y2.a.p(activity, b10));
            this.f28177d = d0Var;
            return d0Var;
        }
        int dimension = (int) activity.getResources().getDimension(r.f29055b);
        int p10 = y2.a.p(activity, b10);
        if (b10 == null || !b10.b()) {
            p10 += y2.a.m(activity, b10);
            if (b10 != null && !b10.b()) {
                p10 -= y2.a.n(activity);
            }
        }
        d0 d0Var2 = new d0(dimension, p10);
        this.f28176c = d0Var2;
        return d0Var2;
    }

    public void f(b.a aVar, j jVar) {
        this.f28175b.put(aVar, jVar);
    }

    public void h(p pVar) {
        j jVar;
        boolean g10 = g(b.a.Left, pVar);
        boolean g11 = g(b.a.Right, pVar);
        if (g10 || g11 || pVar == null || (jVar = (j) this.f28175b.get(b.a.Content)) == null) {
            return;
        }
        jVar.L(true);
    }

    public void j(p pVar) {
        i(b.a.Left, pVar);
        i(b.a.Right, pVar);
    }

    public void k(Activity activity, z2.b bVar) {
        d0 r10 = y2.a.r(activity, l.b(bVar.f36699b, bVar.f36700c));
        this.f28176c = new d0((int) activity.getResources().getDimension(r.f29055b), r10.a());
        this.f28177d = r10;
    }
}
