package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import s0.c;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: f, reason: collision with root package name */
    public static final a f3875f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final Class[] f3876g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a, reason: collision with root package name */
    private final Map f3877a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f3878b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f3879c;

    /* renamed from: d, reason: collision with root package name */
    private final Map f3880d;

    /* renamed from: e, reason: collision with root package name */
    private final c.InterfaceC0285c f3881e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final b0 a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new b0();
                }
                HashMap hashMap = new HashMap();
                for (String str : bundle2.keySet()) {
                    aa.k.e(str, "key");
                    hashMap.put(str, bundle2.get(str));
                }
                return new b0(hashMap);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state".toString());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = parcelableArrayList.get(i10);
                aa.k.d(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
            }
            return new b0(linkedHashMap);
        }

        public final boolean b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : b0.f3876g) {
                aa.k.c(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    public b0() {
        this.f3877a = new LinkedHashMap();
        this.f3878b = new LinkedHashMap();
        this.f3879c = new LinkedHashMap();
        this.f3880d = new LinkedHashMap();
        this.f3881e = new c.InterfaceC0285c() { // from class: androidx.lifecycle.a0
            @Override // s0.c.InterfaceC0285c
            public final Bundle a() {
                Bundle d10;
                d10 = b0.d(b0.this);
                return d10;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(b0 b0Var) {
        Map l10;
        aa.k.f(b0Var, "this$0");
        l10 = o9.f0.l(b0Var.f3878b);
        for (Map.Entry entry : l10.entrySet()) {
            b0Var.e((String) entry.getKey(), ((c.InterfaceC0285c) entry.getValue()).a());
        }
        Set<String> keySet = b0Var.f3877a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(b0Var.f3877a.get(str));
        }
        return androidx.core.os.d.a(n9.q.a("keys", arrayList), n9.q.a("values", arrayList2));
    }

    public final c.InterfaceC0285c c() {
        return this.f3881e;
    }

    public final void e(String str, Object obj) {
        aa.k.f(str, "key");
        if (!f3875f.b(obj)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't put value with type ");
            aa.k.c(obj);
            sb2.append(obj.getClass());
            sb2.append(" into saved state");
            throw new IllegalArgumentException(sb2.toString());
        }
        Object obj2 = this.f3879c.get(str);
        t tVar = obj2 instanceof t ? (t) obj2 : null;
        if (tVar != null) {
            tVar.n(obj);
        } else {
            this.f3877a.put(str, obj);
        }
        android.support.v4.media.session.b.a(this.f3880d.get(str));
    }

    public b0(Map map) {
        aa.k.f(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f3877a = linkedHashMap;
        this.f3878b = new LinkedHashMap();
        this.f3879c = new LinkedHashMap();
        this.f3880d = new LinkedHashMap();
        this.f3881e = new c.InterfaceC0285c() { // from class: androidx.lifecycle.a0
            @Override // s0.c.InterfaceC0285c
            public final Bundle a() {
                Bundle d10;
                d10 = b0.d(b0.this);
                return d10;
            }
        };
        linkedHashMap.putAll(map);
    }
}
