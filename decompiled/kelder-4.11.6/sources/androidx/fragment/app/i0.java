package androidx.fragment.app;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class i0 implements InterfaceC0656g0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f5953a;

    public i0(j0 j0Var) {
        this.f5953a = j0Var;
    }

    @Override // androidx.fragment.app.InterfaceC0656g0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        j0 j0Var = this.f5953a;
        ArrayList arrayList3 = j0Var.f5973d;
        C0643a c0643a = (C0643a) arrayList3.get(arrayList3.size() - 1);
        j0Var.f5977h = c0643a;
        Iterator it = c0643a.f5895a.iterator();
        while (it.hasNext()) {
            H h6 = ((s0) it.next()).f6066b;
            if (h6 != null) {
                h6.mTransitioning = true;
            }
        }
        boolean Q4 = j0Var.Q(arrayList, arrayList2, -1, 0);
        if (!j0Var.f5981m.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(j0.E((C0643a) it2.next()));
            }
            Iterator it3 = j0Var.f5981m.iterator();
            while (it3.hasNext()) {
                if (it3.next() != null) {
                    throw new ClassCastException();
                }
                Iterator it4 = linkedHashSet.iterator();
                if (it4.hasNext()) {
                    throw null;
                }
            }
        }
        return Q4;
    }
}
