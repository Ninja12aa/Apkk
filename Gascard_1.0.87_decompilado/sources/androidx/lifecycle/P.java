package androidx.lifecycle;

import B0.AbstractC0050m;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class P {

    /* renamed from: a, reason: collision with root package name */
    public static final W f6005a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final W f6006b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final W f6007c = new Object();

    public static final void a(V v6, M0.e eVar, AbstractC0718p abstractC0718p) {
        Object obj;
        G5.i.f("registry", eVar);
        G5.i.f("lifecycle", abstractC0718p);
        HashMap hashMap = v6.f6029a;
        if (hashMap == null) {
            obj = null;
        } else {
            synchronized (hashMap) {
                obj = v6.f6029a.get("androidx.lifecycle.savedstate.vm.tag");
            }
        }
        N n6 = (N) obj;
        if (n6 != null && !n6.f6004M) {
            n6.a(eVar, abstractC0718p);
            EnumC0717o enumC0717o = ((C0724w) abstractC0718p).f6056c;
            if (enumC0717o != EnumC0717o.INITIALIZED && !enumC0717o.a(EnumC0717o.STARTED)) {
                abstractC0718p.a(new C0708f(eVar, abstractC0718p));
            } else {
                eVar.d();
            }
        }
    }

    public static M b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new M();
            }
            HashMap hashMap = new HashMap();
            for (String str : bundle2.keySet()) {
                G5.i.e("key", str);
                hashMap.put(str, bundle2.get(str));
            }
            return new M(hashMap);
        }
        ClassLoader classLoader = M.class.getClassLoader();
        G5.i.c(classLoader);
        bundle.setClassLoader(classLoader);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList != null && parcelableArrayList2 != null && parcelableArrayList.size() == parcelableArrayList2.size()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                Object obj = parcelableArrayList.get(i6);
                G5.i.d("null cannot be cast to non-null type kotlin.String", obj);
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i6));
            }
            return new M(linkedHashMap);
        }
        throw new IllegalStateException("Invalid bundle passed as restored state");
    }

    public static final M c(D0.b bVar) {
        Q q6;
        Bundle bundle;
        LinkedHashMap linkedHashMap = (LinkedHashMap) bVar.f602a;
        M0.f fVar = (M0.f) linkedHashMap.get(f6005a);
        if (fVar != null) {
            b0 b0Var = (b0) linkedHashMap.get(f6006b);
            if (b0Var != null) {
                Bundle bundle2 = (Bundle) linkedHashMap.get(f6007c);
                String str = (String) linkedHashMap.get(W.f6033b);
                if (str != null) {
                    M0.d b6 = fVar.c().b();
                    if (b6 instanceof Q) {
                        q6 = (Q) b6;
                    } else {
                        q6 = null;
                    }
                    if (q6 != null) {
                        LinkedHashMap linkedHashMap2 = e(b0Var).f6021d;
                        M m6 = (M) linkedHashMap2.get(str);
                        if (m6 == null) {
                            Class[] clsArr = M.f5996f;
                            q6.b();
                            Bundle bundle3 = q6.f6019c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = q6.f6019c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = q6.f6019c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                q6.f6019c = null;
                            }
                            M b7 = b(bundle, bundle2);
                            linkedHashMap2.put(str, b7);
                            return b7;
                        }
                        return m6;
                    }
                    throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final void d(M0.f fVar) {
        EnumC0717o enumC0717o = fVar.a().f6056c;
        if (enumC0717o != EnumC0717o.INITIALIZED && enumC0717o != EnumC0717o.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (fVar.c().b() == null) {
            Q q6 = new Q(fVar.c(), (b0) fVar);
            fVar.c().c("androidx.lifecycle.internal.SavedStateHandlesProvider", q6);
            fVar.a().a(new M0.b(3, q6));
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, androidx.lifecycle.Y] */
    public static final S e(b0 b0Var) {
        AbstractC0050m abstractC0050m;
        ?? obj = new Object();
        a0 g6 = b0Var.g();
        if (b0Var instanceof InterfaceC0711i) {
            abstractC0050m = ((InterfaceC0711i) b0Var).f();
        } else {
            abstractC0050m = D0.a.f738b;
        }
        return (S) new C1567k(g6, (Y) obj, abstractC0050m).n(S.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
