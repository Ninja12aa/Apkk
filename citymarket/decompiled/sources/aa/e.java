package aa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o9.e0;
import o9.f0;

/* loaded from: classes3.dex */
public final class e implements fa.b, d {

    /* renamed from: b, reason: collision with root package name */
    public static final a f531b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final Map f532c;

    /* renamed from: d, reason: collision with root package name */
    private static final HashMap f533d;

    /* renamed from: e, reason: collision with root package name */
    private static final HashMap f534e;

    /* renamed from: f, reason: collision with root package name */
    private static final HashMap f535f;

    /* renamed from: g, reason: collision with root package name */
    private static final Map f536g;

    /* renamed from: a, reason: collision with root package name */
    private final Class f537a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    static {
        List j10;
        Map j11;
        int a10;
        String z02;
        String z03;
        int i10 = 0;
        j10 = o9.o.j(z9.a.class, z9.l.class, z9.p.class, z9.q.class, z9.r.class, z9.s.class, z9.t.class, z9.u.class, z9.v.class, z9.w.class, z9.b.class, z9.c.class, z9.d.class, z9.e.class, z9.f.class, z9.g.class, z9.h.class, z9.i.class, z9.j.class, z9.k.class, z9.m.class, z9.n.class, z9.o.class);
        List list = j10;
        ArrayList arrayList = new ArrayList(o9.p.p(list, 10));
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                o9.o.o();
            }
            arrayList.add(n9.q.a((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        j11 = f0.j(arrayList);
        f532c = j11;
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        f533d = hashMap;
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
        f534e = hashMap2;
        HashMap hashMap3 = new HashMap();
        hashMap3.put("java.lang.Object", "kotlin.Any");
        hashMap3.put("java.lang.String", "kotlin.String");
        hashMap3.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap3.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap3.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap3.put("java.lang.Number", "kotlin.Number");
        hashMap3.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap3.put("java.lang.Enum", "kotlin.Enum");
        hashMap3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap3.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap3.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap3.put("java.util.List", "kotlin.collections.List");
        hashMap3.put("java.util.Set", "kotlin.collections.Set");
        hashMap3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap3.put("java.util.Map", "kotlin.collections.Map");
        hashMap3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap3.putAll(hashMap);
        hashMap3.putAll(hashMap2);
        Collection<String> values = hashMap.values();
        k.e(values, "primitiveFqNames.values");
        for (String str : values) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("kotlin.jvm.internal.");
            k.e(str, "kotlinName");
            z03 = ha.r.z0(str, '.', null, 2, null);
            sb2.append(z03);
            sb2.append("CompanionObject");
            n9.m a11 = n9.q.a(sb2.toString(), str + ".Companion");
            hashMap3.put(a11.c(), a11.d());
        }
        for (Map.Entry entry : f532c.entrySet()) {
            hashMap3.put(((Class) entry.getKey()).getName(), "kotlin.Function" + ((Number) entry.getValue()).intValue());
        }
        f535f = hashMap3;
        a10 = e0.a(hashMap3.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            z02 = ha.r.z0((String) entry2.getValue(), '.', null, 2, null);
            linkedHashMap.put(key, z02);
        }
        f536g = linkedHashMap;
    }

    public e(Class cls) {
        k.f(cls, "jClass");
        this.f537a = cls;
    }

    @Override // aa.d
    public Class a() {
        return this.f537a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && k.a(y9.a.b(this), y9.a.b((fa.b) obj));
    }

    public int hashCode() {
        return y9.a.b(this).hashCode();
    }

    public String toString() {
        return a().toString() + " (Kotlin reflection is not available)";
    }
}
