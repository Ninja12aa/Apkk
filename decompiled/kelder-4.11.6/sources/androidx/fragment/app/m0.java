package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m0 extends androidx.lifecycle.Y {
    public static final Q0.b j = new Q0.b(1);

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6013g;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f6010d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f6011e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f6012f = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public boolean f6014h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6015i = false;

    public m0(boolean z2) {
        this.f6013g = z2;
    }

    @Override // androidx.lifecycle.Y
    public final void b() {
        if (j0.J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f6014h = true;
    }

    public final void c(H h6) {
        if (this.f6015i) {
            if (j0.J(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        HashMap hashMap = this.f6010d;
        if (hashMap.containsKey(h6.mWho)) {
            return;
        }
        hashMap.put(h6.mWho, h6);
        if (j0.J(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + h6);
        }
    }

    public final void d(H h6, boolean z2) {
        if (j0.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + h6);
        }
        f(h6.mWho, z2);
    }

    public final void e(String str, boolean z2) {
        if (j0.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        f(str, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m0.class == obj.getClass()) {
            m0 m0Var = (m0) obj;
            if (this.f6010d.equals(m0Var.f6010d) && this.f6011e.equals(m0Var.f6011e) && this.f6012f.equals(m0Var.f6012f)) {
                return true;
            }
        }
        return false;
    }

    public final void f(String str, boolean z2) {
        HashMap hashMap = this.f6011e;
        m0 m0Var = (m0) hashMap.get(str);
        if (m0Var != null) {
            if (z2) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(m0Var.f6011e.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    m0Var.e((String) it.next(), true);
                }
            }
            m0Var.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f6012f;
        androidx.lifecycle.d0 d0Var = (androidx.lifecycle.d0) hashMap2.get(str);
        if (d0Var != null) {
            d0Var.a();
            hashMap2.remove(str);
        }
    }

    public final void g(H h6) {
        if (this.f6015i) {
            if (j0.J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f6010d.remove(h6.mWho) == null || !j0.J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + h6);
        }
    }

    public final int hashCode() {
        return this.f6012f.hashCode() + ((this.f6011e.hashCode() + (this.f6010d.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f6010d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f6011e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f6012f.keySet().iterator();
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
