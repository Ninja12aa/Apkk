package B0;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import m4.C1402a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a0 extends androidx.lifecycle.V {
    public static final C1402a j = new Object();

    /* renamed from: g, reason: collision with root package name */
    public final boolean f508g;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f505d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f506e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f507f = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public boolean f509h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f510i = false;

    public a0(boolean z3) {
        this.f508g = z3;
    }

    @Override // androidx.lifecycle.V
    public final void b() {
        if (Y.K(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f509h = true;
    }

    public final void c(C c6) {
        if (this.f510i) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        String str = c6.f366X;
        HashMap hashMap = this.f505d;
        if (!hashMap.containsKey(str)) {
            hashMap.put(c6.f366X, c6);
            if (Y.K(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + c6);
            }
        }
    }

    public final void d(C c6, boolean z3) {
        if (Y.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + c6);
        }
        f(c6.f366X, z3);
    }

    public final void e(String str, boolean z3) {
        if (Y.K(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        f(str, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a0.class == obj.getClass()) {
            a0 a0Var = (a0) obj;
            if (this.f505d.equals(a0Var.f505d) && this.f506e.equals(a0Var.f506e) && this.f507f.equals(a0Var.f507f)) {
                return true;
            }
        }
        return false;
    }

    public final void f(String str, boolean z3) {
        HashMap hashMap = this.f506e;
        a0 a0Var = (a0) hashMap.get(str);
        if (a0Var != null) {
            if (z3) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(a0Var.f506e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    a0Var.e((String) it.next(), true);
                }
            }
            a0Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f507f;
        androidx.lifecycle.a0 a0Var2 = (androidx.lifecycle.a0) hashMap2.get(str);
        if (a0Var2 != null) {
            a0Var2.a();
            hashMap2.remove(str);
        }
    }

    public final void g(C c6) {
        if (this.f510i) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else if (this.f505d.remove(c6.f366X) != null && Y.K(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + c6);
        }
    }

    public final int hashCode() {
        return this.f507f.hashCode() + ((this.f506e.hashCode() + (this.f505d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f505d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f506e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f507f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
