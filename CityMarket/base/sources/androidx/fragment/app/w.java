package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Q;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: classes.dex */
public final class w extends Q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f15199h = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15203e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, ComponentCallbacksC1470g> f15200b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, w> f15201c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, V> f15202d = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15204f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15205g = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    public class a implements U.c {
        @Override // androidx.lifecycle.U.c
        @NonNull
        public final <T extends Q> T a(@NonNull Class<T> cls) {
            return new w(true);
        }
    }

    public w(boolean z10) {
        this.f15203e = z10;
    }

    @Override // androidx.lifecycle.Q
    public final void c() {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f15204f = true;
    }

    public final void d(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (this.f15205g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        HashMap<String, ComponentCallbacksC1470g> map = this.f15200b;
        if (map.containsKey(componentCallbacksC1470g.mWho)) {
            return;
        }
        map.put(componentCallbacksC1470g.mWho, componentCallbacksC1470g);
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + componentCallbacksC1470g);
        }
    }

    public final void e(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, boolean z10) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + componentCallbacksC1470g);
        }
        g(componentCallbacksC1470g.mWho, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.f15200b.equals(wVar.f15200b) && this.f15201c.equals(wVar.f15201c) && this.f15202d.equals(wVar.f15202d);
    }

    public final void f(@NonNull String str, boolean z10) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        g(str, z10);
    }

    public final void g(@NonNull String str, boolean z10) {
        HashMap<String, w> map = this.f15201c;
        w wVar = map.get(str);
        if (wVar != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(wVar.f15201c.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    wVar.f((String) it.next(), true);
                }
            }
            wVar.c();
            map.remove(str);
        }
        HashMap<String, V> map2 = this.f15202d;
        V v10 = map2.get(str);
        if (v10 != null) {
            v10.a();
            map2.remove(str);
        }
    }

    public final void h(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (this.f15205g) {
            if (Log.isLoggable("FragmentManager", 2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f15200b.remove(componentCallbacksC1470g.mWho) == null || !Log.isLoggable("FragmentManager", 2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + componentCallbacksC1470g);
        }
    }

    public final int hashCode() {
        return this.f15202d.hashCode() + ((this.f15201c.hashCode() + (this.f15200b.hashCode() * 31)) * 31);
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<ComponentCallbacksC1470g> it = this.f15200b.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f15201c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f15202d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
