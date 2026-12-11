package androidx.lifecycle;

import B.B0;
import android.os.Bundle;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static final Z f6146a = new Z();

    /* renamed from: b, reason: collision with root package name */
    public static final Z f6147b = new Z();

    /* renamed from: c, reason: collision with root package name */
    public static final Z f6148c = new Z();

    public static final void a(Y y6, b1.e registry, AbstractC0691p lifecycle) {
        Object obj;
        kotlin.jvm.internal.l.f(registry, "registry");
        kotlin.jvm.internal.l.f(lifecycle, "lifecycle");
        HashMap hashMap = y6.f6161a;
        if (hashMap == null) {
            obj = null;
        } else {
            synchronized (hashMap) {
                obj = y6.f6161a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        Q q2 = (Q) obj;
        if (q2 == null || q2.f6145U) {
            return;
        }
        q2.a(lifecycle, registry);
        EnumC0690o enumC0690o = ((C0697w) lifecycle).f6195c;
        if (enumC0690o == EnumC0690o.f6185T || enumC0690o.compareTo(EnumC0690o.f6187V) >= 0) {
            registry.d();
        } else {
            lifecycle.a(new C0682g(lifecycle, registry));
        }
    }

    public static P b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new P();
            }
            HashMap hashMap = new HashMap();
            for (String key : bundle2.keySet()) {
                kotlin.jvm.internal.l.e(key, "key");
                hashMap.put(key, bundle2.get(key));
            }
            return new P(hashMap);
        }
        ClassLoader classLoader = P.class.getClassLoader();
        kotlin.jvm.internal.l.c(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(UserMetadata.KEYDATA_FILENAME);
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = parcelableArrayList.get(i5);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i5));
        }
        return new P(linkedHashMap);
    }

    public static final P c(P0.c cVar) {
        Z z2 = f6146a;
        LinkedHashMap linkedHashMap = cVar.f2839a;
        b1.g gVar = (b1.g) linkedHashMap.get(z2);
        if (gVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        e0 e0Var = (e0) linkedHashMap.get(f6147b);
        if (e0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f6148c);
        String str = (String) linkedHashMap.get(Z.f6165b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        b1.d b2 = gVar.getSavedStateRegistry().b();
        U u3 = b2 instanceof U ? (U) b2 : null;
        if (u3 == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = e(e0Var).f6153d;
        P p6 = (P) linkedHashMap2.get(str);
        if (p6 != null) {
            return p6;
        }
        Class[] clsArr = P.f6137f;
        u3.b();
        Bundle bundle2 = u3.f6151c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = u3.f6151c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = u3.f6151c;
        if (bundle5 != null && bundle5.isEmpty()) {
            u3.f6151c = null;
        }
        P b4 = b(bundle3, bundle);
        linkedHashMap2.put(str, b4);
        return b4;
    }

    public static final void d(b1.g gVar) {
        EnumC0690o enumC0690o = ((C0697w) gVar.getLifecycle()).f6195c;
        if (enumC0690o != EnumC0690o.f6185T && enumC0690o != EnumC0690o.f6186U) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (gVar.getSavedStateRegistry().b() == null) {
            U u3 = new U(gVar.getSavedStateRegistry(), (e0) gVar);
            gVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", u3);
            gVar.getLifecycle().a(new C0680e(1, u3));
        }
    }

    public static final V e(e0 e0Var) {
        return (V) new B0(e0Var.getViewModelStore(), new S(), e0Var instanceof InterfaceC0685j ? ((InterfaceC0685j) e0Var).getDefaultViewModelCreationExtras() : P0.a.f2838b).l(V.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
