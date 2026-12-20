package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: FragmentStore.java */
/* JADX INFO: loaded from: classes.dex */
public class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ComponentCallbacksC1470g> f14896a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, z> f14897b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, Bundle> f14898c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public w f14899d;

    public final void a(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g) {
        if (this.f14896a.contains(componentCallbacksC1470g)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC1470g);
        }
        synchronized (this.f14896a) {
            this.f14896a.add(componentCallbacksC1470g);
        }
        componentCallbacksC1470g.mAdded = true;
    }

    public final ComponentCallbacksC1470g b(@NonNull String str) {
        z zVar = this.f14897b.get(str);
        if (zVar != null) {
            return zVar.f15223c;
        }
        return null;
    }

    public final ComponentCallbacksC1470g c(@NonNull String str) {
        ComponentCallbacksC1470g componentCallbacksC1470gFindFragmentByWho;
        for (z zVar : this.f14897b.values()) {
            if (zVar != null && (componentCallbacksC1470gFindFragmentByWho = zVar.f15223c.findFragmentByWho(str)) != null) {
                return componentCallbacksC1470gFindFragmentByWho;
            }
        }
        return null;
    }

    @NonNull
    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (z zVar : this.f14897b.values()) {
            if (zVar != null) {
                arrayList.add(zVar);
            }
        }
        return arrayList;
    }

    @NonNull
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (z zVar : this.f14897b.values()) {
            if (zVar != null) {
                arrayList.add(zVar.f15223c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    @NonNull
    public final List<ComponentCallbacksC1470g> f() {
        ArrayList arrayList;
        if (this.f14896a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f14896a) {
            arrayList = new ArrayList(this.f14896a);
        }
        return arrayList;
    }

    public final void g(@NonNull z zVar) {
        ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
        String str = componentCallbacksC1470g.mWho;
        HashMap<String, z> map = this.f14897b;
        if (map.get(str) != null) {
            return;
        }
        map.put(componentCallbacksC1470g.mWho, zVar);
        if (componentCallbacksC1470g.mRetainInstanceChangedWhileDetached) {
            if (componentCallbacksC1470g.mRetainInstance) {
                this.f14899d.d(componentCallbacksC1470g);
            } else {
                this.f14899d.h(componentCallbacksC1470g);
            }
            componentCallbacksC1470g.mRetainInstanceChangedWhileDetached = false;
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Added fragment to active set " + componentCallbacksC1470g);
        }
    }

    public final void h(@NonNull z zVar) {
        ComponentCallbacksC1470g componentCallbacksC1470g = zVar.f15223c;
        if (componentCallbacksC1470g.mRetainInstance) {
            this.f14899d.h(componentCallbacksC1470g);
        }
        HashMap<String, z> map = this.f14897b;
        if (map.get(componentCallbacksC1470g.mWho) == zVar && map.put(componentCallbacksC1470g.mWho, null) != null && Log.isLoggable("FragmentManager", 2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + componentCallbacksC1470g);
        }
    }

    public final Bundle i(Bundle bundle, @NonNull String str) {
        HashMap<String, Bundle> map = this.f14898c;
        return bundle != null ? map.put(str, bundle) : map.remove(str);
    }
}
