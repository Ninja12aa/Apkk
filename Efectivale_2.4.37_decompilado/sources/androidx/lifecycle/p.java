package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.SavedStateRegistry;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.c0;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: f, reason: collision with root package name */
    public static final a f3818f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final Class[] f3819g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    private final Map f3820a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f3821b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f3822c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f3823d;

    /* renamed from: e, reason: collision with root package name */
    private final SavedStateRegistry.SavedStateProvider f3824e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final p a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new p();
                }
                HashMap hashMap = new HashMap();
                for (String str : bundle2.keySet()) {
                    s5.h.e(str, "key");
                    hashMap.put(str, bundle2.get(str));
                }
                return new p(hashMap);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList != null && parcelableArrayList2 != null && parcelableArrayList.size() == parcelableArrayList2.size()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = parcelableArrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    Object obj = parcelableArrayList.get(i6);
                    s5.h.d(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, parcelableArrayList2.get(i6));
                }
                return new p(linkedHashMap);
            }
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : p.f3819g) {
                s5.h.c(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public p(Map map) {
        s5.h.f(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f3820a = linkedHashMap;
        this.f3821b = new LinkedHashMap();
        this.f3822c = new LinkedHashMap();
        this.f3823d = new LinkedHashMap();
        this.f3824e = new SavedStateRegistry.SavedStateProvider() { // from class: androidx.lifecycle.o
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            public final Bundle a() {
                Bundle d6;
                d6 = p.d(p.this);
                return d6;
            }
        };
        linkedHashMap.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(p pVar) {
        s5.h.f(pVar, "this$0");
        for (Map.Entry entry : c0.k(pVar.f3821b).entrySet()) {
            pVar.e((String) entry.getKey(), ((SavedStateRegistry.SavedStateProvider) entry.getValue()).a());
        }
        Set<String> keySet = pVar.f3820a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(pVar.f3820a.get(str));
        }
        return androidx.core.os.c.a(g5.o.a("keys", arrayList), g5.o.a("values", arrayList2));
    }

    public final SavedStateRegistry.SavedStateProvider c() {
        return this.f3824e;
    }

    public final void e(String str, Object obj) {
        l lVar;
        s5.h.f(str, "key");
        if (f3818f.b(obj)) {
            Object obj2 = this.f3822c.get(str);
            if (obj2 instanceof l) {
                lVar = (l) obj2;
            } else {
                lVar = null;
            }
            if (lVar != null) {
                lVar.k(obj);
            } else {
                this.f3820a.put(str, obj);
            }
            MutableStateFlow mutableStateFlow = (MutableStateFlow) this.f3823d.get(str);
            if (mutableStateFlow == null) {
                return;
            }
            mutableStateFlow.setValue(obj);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't put value with type ");
        s5.h.c(obj);
        sb.append(obj.getClass());
        sb.append(" into saved state");
        throw new IllegalArgumentException(sb.toString());
    }

    public p() {
        this.f3820a = new LinkedHashMap();
        this.f3821b = new LinkedHashMap();
        this.f3822c = new LinkedHashMap();
        this.f3823d = new LinkedHashMap();
        this.f3824e = new SavedStateRegistry.SavedStateProvider() { // from class: androidx.lifecycle.o
            @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
            public final Bundle a() {
                Bundle d6;
                d6 = p.d(p.this);
                return d6;
            }
        };
    }
}
