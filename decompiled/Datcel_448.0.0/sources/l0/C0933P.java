package l0;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: l0.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0933P extends androidx.lifecycle.V {

    /* renamed from: h, reason: collision with root package name */
    public static final C0932O f13803h = new C0932O(0);

    /* renamed from: e, reason: collision with root package name */
    public final boolean f13807e;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f13804b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f13805c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f13806d = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public boolean f13808f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f13809g = false;

    public C0933P(boolean z8) {
        this.f13807e = z8;
    }

    @Override // androidx.lifecycle.V
    public final void b() {
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f13808f = true;
    }

    public final void c(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (this.f13809g) {
            if (C0930M.J(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        HashMap hashMap = this.f13804b;
        if (hashMap.containsKey(abstractComponentCallbacksC0965x.f13997e)) {
            return;
        }
        hashMap.put(abstractComponentCallbacksC0965x.f13997e, abstractComponentCallbacksC0965x);
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + abstractComponentCallbacksC0965x);
        }
    }

    public final void d(String str, boolean z8) {
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        f(str, z8);
    }

    public final void e(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x, boolean z8) {
        if (C0930M.J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + abstractComponentCallbacksC0965x);
        }
        f(abstractComponentCallbacksC0965x.f13997e, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0933P.class == obj.getClass()) {
            C0933P c0933p = (C0933P) obj;
            if (this.f13804b.equals(c0933p.f13804b) && this.f13805c.equals(c0933p.f13805c) && this.f13806d.equals(c0933p.f13806d)) {
                return true;
            }
        }
        return false;
    }

    public final void f(String str, boolean z8) {
        HashMap hashMap = this.f13805c;
        C0933P c0933p = (C0933P) hashMap.get(str);
        if (c0933p != null) {
            if (z8) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c0933p.f13805c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0933p.d((String) it.next(), true);
                }
            }
            c0933p.b();
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.f13806d;
        androidx.lifecycle.Z z9 = (androidx.lifecycle.Z) hashMap2.get(str);
        if (z9 != null) {
            z9.a();
            hashMap2.remove(str);
        }
    }

    public final void g(AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x) {
        if (this.f13809g) {
            if (C0930M.J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f13804b.remove(abstractComponentCallbacksC0965x.f13997e) == null || !C0930M.J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + abstractComponentCallbacksC0965x);
        }
    }

    public final int hashCode() {
        return this.f13806d.hashCode() + ((this.f13805c.hashCode() + (this.f13804b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f13804b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f13805c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f13806d.keySet().iterator();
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
