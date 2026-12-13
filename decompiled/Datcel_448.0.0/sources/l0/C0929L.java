package l0;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* renamed from: l0.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0929L implements InterfaceC0927J {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0930M f13754a;

    public C0929L(C0930M c0930m) {
        this.f13754a = c0930m;
    }

    @Override // l0.InterfaceC0927J
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        C0930M c0930m = this.f13754a;
        c0930m.getClass();
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + c0930m.f13770a);
        }
        boolean z8 = false;
        if (c0930m.f13773d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
        } else {
            ArrayList arrayList3 = c0930m.f13773d;
            C0942a c0942a = (C0942a) arrayList3.get(arrayList3.size() - 1);
            c0930m.f13777h = c0942a;
            Iterator it = c0942a.f13854a.iterator();
            while (it.hasNext()) {
                AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = ((C0939W) it.next()).f13837b;
                if (abstractComponentCallbacksC0965x != null) {
                    abstractComponentCallbacksC0965x.f14010z = true;
                }
            }
            z8 = c0930m.T(arrayList, arrayList2, -1, 0);
        }
        if (!c0930m.f13781n.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(C0930M.E((C0942a) it2.next()));
            }
            Iterator it3 = c0930m.f13781n.iterator();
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
        return z8;
    }
}
