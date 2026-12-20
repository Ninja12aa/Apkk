package x2;

import android.app.Activity;
import com.genexus.android.core.activities.ActivityHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x2.f0;

/* loaded from: classes.dex */
public class n0 {

    /* renamed from: a, reason: collision with root package name */
    private final String f35989a;

    public interface a {
        void a(boolean z10, List list);
    }

    public n0(String str, String str2) {
        this.f35989a = String.format("%s.%s", str, str2);
    }

    private static boolean g(String str, List list, d5.c cVar, final a aVar) {
        final e3.a aVar2;
        h1 h1Var;
        final r3.b bVar;
        d4.m n10;
        if (!u3.g0.f34456a.o()) {
            return false;
        }
        Activity n11 = ActivityHelper.n();
        if (n11 == null) {
            n11 = ActivityHelper.j();
        }
        e3.h0 m10 = u3.g0.f34456a.get().m();
        if (m10 == null) {
            return false;
        }
        e3.t0 t0Var = e3.t0.f27211e;
        if (cVar != null) {
            if (ActivityHelper.j() != null) {
                n11 = ActivityHelper.j();
            }
            aVar2 = cVar.t(str);
            e3.c0 u10 = cVar.u();
            if (u10 != null && u10.j() != null && u10.z() != null) {
                t0Var = u10.z().i();
            }
        } else {
            aVar2 = null;
        }
        if (aVar2 == null && (aVar2 = m10.f(str)) != null && (m10 instanceof e3.c0)) {
            e3.c0 c0Var = (e3.c0) m10;
            if (c0Var.z() != null) {
                t0Var = c0Var.z().i();
            }
        }
        if (aVar2 == null) {
            u3.g0.f34465j.g("Cannot run event " + str + " : not found");
            return false;
        }
        s4.o oVar = (s4.o) n5.d.a(s4.o.class, n11);
        if (cVar != null && cVar.p().i() != null) {
            s4.j i10 = cVar.p().i();
            h1Var = i10.p();
            bVar = i10.n().getEntity();
        } else if (oVar == null || oVar.i0() == null) {
            h1 i11 = i(n11, m10.h0());
            r3.b f10 = r3.d.f(t0Var);
            f10.m(m10.E());
            h1Var = i11;
            bVar = f10;
        } else {
            s4.n i02 = oVar.i0();
            h1 h1Var2 = new h1(n11, i02, i02.g0(), m10.h0());
            if (i02.n().getEntity() == null) {
                bVar = r3.d.f(t0Var);
                bVar.m(m10.E());
            } else {
                bVar = i02.n().getEntity();
            }
            h1Var = h1Var2;
        }
        for (int i12 = 0; i12 < aVar2.R0().size() && i12 < list.size(); i12++) {
            bVar.b(((e3.b) aVar2.R0().get(i12)).c(), list.get(i12));
        }
        final f0 a10 = e.a(h1Var, aVar2, new g(bVar), aVar2.W0());
        if (aVar != null) {
            a10.g0(new f0.a() { // from class: x2.l0
                @Override // x2.f0.a
                public final void a(f0 f0Var, boolean z10) {
                    n0.j(e3.a.this, bVar, aVar, f0Var, z10);
                }
            });
        }
        u3.g0.f34465j.g("fireApplicationEvent, Run event " + str + " .");
        if (cVar == null || cVar.p().i() == null) {
            if (oVar == null || oVar.i0() == null) {
                u3.g0.f34458c.g(new Runnable() { // from class: x2.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        n0.k(f0.this);
                    }
                });
                return true;
            }
            n10 = oVar.i0().n();
        } else {
            n10 = cVar.p().i().n();
        }
        n10.q(a10, aVar2);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static h1 i(Activity activity, f3.b bVar) {
        if (activity == 0) {
            return new h1(u3.g0.f34456a.i(), bVar);
        }
        if (!(activity instanceof com.genexus.android.core.activities.z)) {
            return new h1(activity, null, activity.getWindow().getDecorView().getRootView(), bVar);
        }
        Iterator it = ((com.genexus.android.core.activities.z) activity).z(false).iterator();
        while (it.hasNext()) {
            h1 p10 = ((s4.j) it.next()).p();
            if (p10 != null) {
                return p10;
            }
        }
        return new h1(activity, null, activity.getWindow().getDecorView().getRootView(), bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(e3.a aVar, r3.b bVar, a aVar2, f0 f0Var, boolean z10) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < aVar.R0().size(); i10++) {
            arrayList.add(bVar.a(((e3.b) aVar.R0().get(i10)).c()));
        }
        aVar2.a(z10, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(f0 f0Var) {
        new d(f0Var).C();
    }

    public boolean c(List list) {
        return f(list, null);
    }

    public boolean d(List list, com.genexus.android.core.activities.z zVar, a aVar) {
        return g(this.f35989a, list, h(zVar), aVar);
    }

    public boolean e(List list, d5.c cVar, a aVar) {
        return g(this.f35989a, list, cVar, aVar);
    }

    public boolean f(List list, a aVar) {
        return e(list, null, aVar);
    }

    public d5.c h(com.genexus.android.core.activities.z zVar) {
        for (s4.j jVar : zVar.z(false)) {
            if (jVar.n() != null && (jVar instanceof s4.n) && jVar.n().getDefinition().f(this.f35989a) != null) {
                return ((s4.n) jVar).b0();
            }
        }
        return null;
    }
}
