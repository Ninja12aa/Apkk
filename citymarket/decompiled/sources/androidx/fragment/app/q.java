package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.i0;
import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.m0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
final class q extends i0 {

    /* renamed from: h, reason: collision with root package name */
    private static final j0.b f3681h = new a();

    /* renamed from: d, reason: collision with root package name */
    private final boolean f3685d;

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f3682a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f3683b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f3684c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private boolean f3686e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3687f = false;

    /* renamed from: g, reason: collision with root package name */
    private boolean f3688g = false;

    class a implements j0.b {
        a() {
        }

        @Override // androidx.lifecycle.j0.b
        public i0 create(Class cls) {
            return new q(true);
        }

        @Override // androidx.lifecycle.j0.b
        public /* synthetic */ i0 create(Class cls, j0.a aVar) {
            return k0.b(this, cls, aVar);
        }
    }

    q(boolean z10) {
        this.f3685d = z10;
    }

    static q f(m0 m0Var) {
        return (q) new j0(m0Var, f3681h).a(q.class);
    }

    void b(Fragment fragment) {
        if (this.f3688g) {
            if (n.F0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f3682a.containsKey(fragment.mWho)) {
                return;
            }
            this.f3682a.put(fragment.mWho, fragment);
            if (n.F0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void c(Fragment fragment) {
        if (n.F0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        q qVar = (q) this.f3683b.get(fragment.mWho);
        if (qVar != null) {
            qVar.onCleared();
            this.f3683b.remove(fragment.mWho);
        }
        m0 m0Var = (m0) this.f3684c.get(fragment.mWho);
        if (m0Var != null) {
            m0Var.a();
            this.f3684c.remove(fragment.mWho);
        }
    }

    Fragment d(String str) {
        return (Fragment) this.f3682a.get(str);
    }

    q e(Fragment fragment) {
        q qVar = (q) this.f3683b.get(fragment.mWho);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(this.f3685d);
        this.f3683b.put(fragment.mWho, qVar2);
        return qVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q.class != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return this.f3682a.equals(qVar.f3682a) && this.f3683b.equals(qVar.f3683b) && this.f3684c.equals(qVar.f3684c);
    }

    Collection g() {
        return new ArrayList(this.f3682a.values());
    }

    m0 h(Fragment fragment) {
        m0 m0Var = (m0) this.f3684c.get(fragment.mWho);
        if (m0Var != null) {
            return m0Var;
        }
        m0 m0Var2 = new m0();
        this.f3684c.put(fragment.mWho, m0Var2);
        return m0Var2;
    }

    public int hashCode() {
        return (((this.f3682a.hashCode() * 31) + this.f3683b.hashCode()) * 31) + this.f3684c.hashCode();
    }

    boolean i() {
        return this.f3686e;
    }

    void j(Fragment fragment) {
        if (this.f3688g) {
            if (n.F0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f3682a.remove(fragment.mWho) == null || !n.F0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void k(boolean z10) {
        this.f3688g = z10;
    }

    boolean l(Fragment fragment) {
        if (this.f3682a.containsKey(fragment.mWho)) {
            return this.f3685d ? this.f3686e : !this.f3687f;
        }
        return true;
    }

    @Override // androidx.lifecycle.i0
    protected void onCleared() {
        if (n.F0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f3686e = true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator it = this.f3682a.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator it2 = this.f3683b.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator it3 = this.f3684c.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append((String) it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(PolyshapeWriter.KEY_ARG_END);
        return sb2.toString();
    }
}
