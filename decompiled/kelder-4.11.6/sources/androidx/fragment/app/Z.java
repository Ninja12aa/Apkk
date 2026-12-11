package androidx.fragment.app;

import B.AbstractC0020i;
import android.util.Log;
import e.C1276a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class Z extends e.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f5894a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(j0 j0Var) {
        super(false);
        this.f5894a = j0Var;
    }

    @Override // e.r
    public final void handleOnBackCancelled() {
        boolean J5 = j0.J(3);
        j0 j0Var = this.f5894a;
        if (J5) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + j0Var);
        }
        C0643a c0643a = j0Var.f5977h;
        if (c0643a != null) {
            c0643a.f5910q = false;
            c0643a.d(false);
            j0Var.z(true);
            j0Var.D();
            Iterator it = j0Var.f5981m.iterator();
            if (it.hasNext()) {
                throw AbstractC0020i.h(it);
            }
        }
        j0Var.f5977h = null;
    }

    @Override // e.r
    public final void handleOnBackPressed() {
        boolean J5 = j0.J(3);
        j0 j0Var = this.f5894a;
        if (J5) {
            Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + j0Var);
        }
        j0Var.z(true);
        C0643a c0643a = j0Var.f5977h;
        Z z2 = j0Var.f5978i;
        if (c0643a == null) {
            if (z2.isEnabled()) {
                if (j0.J(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                j0Var.P();
                return;
            } else {
                if (j0.J(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                j0Var.f5976g.b().a();
                return;
            }
        }
        ArrayList arrayList = j0Var.f5981m;
        if (!arrayList.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(j0.E(j0Var.f5977h));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    throw null;
                }
            }
        }
        Iterator it3 = j0Var.f5977h.f5895a.iterator();
        while (it3.hasNext()) {
            H h6 = ((s0) it3.next()).f6066b;
            if (h6 != null) {
                h6.mTransitioning = false;
            }
        }
        Iterator it4 = j0Var.f(new ArrayList(Collections.singletonList(j0Var.f5977h)), 0, 1).iterator();
        while (it4.hasNext()) {
            C0666p c0666p = (C0666p) it4.next();
            c0666p.getClass();
            if (j0.J(3)) {
                Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
            }
            ArrayList arrayList2 = c0666p.f6048c;
            c0666p.l(arrayList2);
            c0666p.c(arrayList2);
        }
        j0Var.f5977h = null;
        j0Var.c0();
        if (j0.J(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + z2.isEnabled() + " for  FragmentManager " + j0Var);
        }
    }

    @Override // e.r
    public final void handleOnBackProgressed(C1276a backEvent) {
        boolean J5 = j0.J(2);
        j0 j0Var = this.f5894a;
        if (J5) {
            Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = true fragment manager " + j0Var);
        }
        if (j0Var.f5977h != null) {
            Iterator it = j0Var.f(new ArrayList(Collections.singletonList(j0Var.f5977h)), 0, 1).iterator();
            while (it.hasNext()) {
                C0666p c0666p = (C0666p) it.next();
                c0666p.getClass();
                kotlin.jvm.internal.l.f(backEvent, "backEvent");
                if (j0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Processing Progress " + backEvent.f8460c);
                }
                ArrayList arrayList = c0666p.f6048c;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    G4.q.j(arrayList2, ((F0) it2.next()).f5860k);
                }
                List t3 = G4.k.t(G4.k.v(arrayList2));
                int size = t3.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((E0) t3.get(i5)).d(backEvent, c0666p.f6046a);
                }
            }
            Iterator it3 = j0Var.f5981m.iterator();
            if (it3.hasNext()) {
                throw AbstractC0020i.h(it3);
            }
        }
    }

    @Override // e.r
    public final void handleOnBackStarted(C1276a c1276a) {
        boolean J5 = j0.J(3);
        j0 j0Var = this.f5894a;
        if (J5) {
            Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + j0Var);
        }
        j0Var.w();
        j0Var.x(new i0(j0Var), false);
    }
}
