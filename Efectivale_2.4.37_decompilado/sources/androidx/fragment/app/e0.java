package androidx.fragment.app;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e0 extends androidx.lifecycle.w {

    /* renamed from: k, reason: collision with root package name */
    private static final ViewModelProvider.Factory f3513k = new a();

    /* renamed from: g, reason: collision with root package name */
    private final boolean f3517g;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f3514b = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f3515e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f3516f = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    private boolean f3518h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3519i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3520j = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ViewModelProvider.Factory {
        a() {
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public androidx.lifecycle.w a(Class cls) {
            return new e0(true);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public /* synthetic */ androidx.lifecycle.w b(Class cls, CreationExtras creationExtras) {
            return androidx.lifecycle.x.b(this, cls, creationExtras);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0(boolean z6) {
        this.f3517g = z6;
    }

    private void g(String str) {
        e0 e0Var = (e0) this.f3515e.get(str);
        if (e0Var != null) {
            e0Var.onCleared();
            this.f3515e.remove(str);
        }
        androidx.lifecycle.z zVar = (androidx.lifecycle.z) this.f3516f.get(str);
        if (zVar != null) {
            zVar.a();
            this.f3516f.remove(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e0 j(androidx.lifecycle.z zVar) {
        return (e0) new ViewModelProvider(zVar, f3513k).a(e0.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Fragment fragment) {
        if (this.f3520j) {
            FragmentManager.K0(2);
        } else if (!this.f3514b.containsKey(fragment.mWho)) {
            this.f3514b.put(fragment.mWho, fragment);
            if (FragmentManager.K0(2)) {
                fragment.toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Fragment fragment) {
        if (FragmentManager.K0(3)) {
            Objects.toString(fragment);
        }
        g(fragment.mWho);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e0.class == obj.getClass()) {
            e0 e0Var = (e0) obj;
            if (this.f3514b.equals(e0Var.f3514b) && this.f3515e.equals(e0Var.f3515e) && this.f3516f.equals(e0Var.f3516f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(String str) {
        FragmentManager.K0(3);
        g(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment h(String str) {
        return (Fragment) this.f3514b.get(str);
    }

    public int hashCode() {
        return (((this.f3514b.hashCode() * 31) + this.f3515e.hashCode()) * 31) + this.f3516f.hashCode();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e0 i(Fragment fragment) {
        e0 e0Var = (e0) this.f3515e.get(fragment.mWho);
        if (e0Var == null) {
            e0 e0Var2 = new e0(this.f3517g);
            this.f3515e.put(fragment.mWho, e0Var2);
            return e0Var2;
        }
        return e0Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Collection k() {
        return new ArrayList(this.f3514b.values());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public androidx.lifecycle.z l(Fragment fragment) {
        androidx.lifecycle.z zVar = (androidx.lifecycle.z) this.f3516f.get(fragment.mWho);
        if (zVar == null) {
            androidx.lifecycle.z zVar2 = new androidx.lifecycle.z();
            this.f3516f.put(fragment.mWho, zVar2);
            return zVar2;
        }
        return zVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        return this.f3518h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(Fragment fragment) {
        if (this.f3520j) {
            FragmentManager.K0(2);
        } else if (this.f3514b.remove(fragment.mWho) != null && FragmentManager.K0(2)) {
            fragment.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.lifecycle.w
    public void onCleared() {
        if (FragmentManager.K0(3)) {
            toString();
        }
        this.f3518h = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(boolean z6) {
        this.f3520j = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q(Fragment fragment) {
        if (!this.f3514b.containsKey(fragment.mWho)) {
            return true;
        }
        if (this.f3517g) {
            return this.f3518h;
        }
        return !this.f3519i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f3514b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f3515e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f3516f.keySet().iterator();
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
