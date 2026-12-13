package androidx.lifecycle;

import a1.C0355g;
import android.os.Bundle;
import android.view.View;
import com.linn.datcel.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import o0.C1020a;
import o0.C1021b;
import o0.C1022c;
import p0.C1053a;
import p0.C1054b;

/* loaded from: classes.dex */
public abstract class P {

    /* renamed from: a, reason: collision with root package name */
    public static final C0355g f9071a = new C0355g(2);

    /* renamed from: b, reason: collision with root package name */
    public static final Y7.b f9072b = new Y7.b(3);

    /* renamed from: c, reason: collision with root package name */
    public static final Y7.b f9073c = new Y7.b(2);

    public static final void a(V v9, O1.e registry, AbstractC0404o lifecycle) {
        AutoCloseable autoCloseable;
        kotlin.jvm.internal.k.f(registry, "registry");
        kotlin.jvm.internal.k.f(lifecycle, "lifecycle");
        C1053a c1053a = v9.f9086a;
        if (c1053a != null) {
            synchronized (c1053a.f14892a) {
                autoCloseable = (AutoCloseable) c1053a.f14893b.get("androidx.lifecycle.savedstate.vm.tag");
            }
        } else {
            autoCloseable = null;
        }
        N n2 = (N) autoCloseable;
        if (n2 == null || n2.f9070c) {
            return;
        }
        n2.h(registry, lifecycle);
        EnumC0403n enumC0403n = ((C0410v) lifecycle).f9115c;
        if (enumC0403n == EnumC0403n.f9105b || enumC0403n.compareTo(EnumC0403n.f9107d) >= 0) {
            registry.h();
        } else {
            lifecycle.a(new C0395f(registry, lifecycle));
        }
    }

    public static M b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new M();
            }
            HashMap hashMap = new HashMap();
            for (String key : bundle2.keySet()) {
                kotlin.jvm.internal.k.e(key, "key");
                hashMap.put(key, bundle2.get(key));
            }
            return new M(hashMap);
        }
        ClassLoader classLoader = M.class.getClassLoader();
        kotlin.jvm.internal.k.c(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = parcelableArrayList.get(i9);
            kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i9));
        }
        return new M(linkedHashMap);
    }

    public static final M c(C1021b c1021b) {
        C0355g c0355g = f9071a;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c1021b.f10757a;
        O1.f fVar = (O1.f) linkedHashMap.get(c0355g);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        a0 a0Var = (a0) linkedHashMap.get(f9072b);
        if (a0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f9073c);
        String str = (String) linkedHashMap.get(C1054b.f14896a);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        O1.d d4 = fVar.b().d();
        Q q4 = d4 instanceof Q ? (Q) d4 : null;
        if (q4 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = e(a0Var).f9078b;
        M m = (M) linkedHashMap2.get(str);
        if (m != null) {
            return m;
        }
        Class[] clsArr = M.f9062f;
        q4.b();
        Bundle bundle2 = q4.f9076c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = q4.f9076c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = q4.f9076c;
        if (bundle5 != null && bundle5.isEmpty()) {
            q4.f9076c = null;
        }
        M b9 = b(bundle3, bundle);
        linkedHashMap2.put(str, b9);
        return b9;
    }

    public static final void d(O1.f fVar) {
        EnumC0403n enumC0403n = fVar.k().f9115c;
        if (enumC0403n != EnumC0403n.f9105b && enumC0403n != EnumC0403n.f9106c) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (fVar.b().d() == null) {
            Q q4 = new Q(fVar.b(), (a0) fVar);
            fVar.b().g("androidx.lifecycle.internal.SavedStateHandlesProvider", q4);
            fVar.k().a(new O1.b(q4, 2));
        }
    }

    public static final S e(a0 a0Var) {
        O o8 = new O();
        Z store = a0Var.j();
        com.google.crypto.tink.internal.g defaultCreationExtras = a0Var instanceof InterfaceC0398i ? ((InterfaceC0398i) a0Var).g() : C1020a.f14493b;
        kotlin.jvm.internal.k.f(store, "store");
        kotlin.jvm.internal.k.f(defaultCreationExtras, "defaultCreationExtras");
        return (S) new C1022c(store, (X) o8, defaultCreationExtras).g(kotlin.jvm.internal.s.a(S.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static final void f(View view, InterfaceC0408t interfaceC0408t) {
        kotlin.jvm.internal.k.f(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC0408t);
    }
}
