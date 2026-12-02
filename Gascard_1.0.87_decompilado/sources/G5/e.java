package G5;

import O2.AbstractC0394y0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import s5.C1678f;
import t5.AbstractC1728g;
import t5.AbstractC1731j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements M5.b, d {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f1121b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f1122c;

    /* renamed from: d, reason: collision with root package name */
    public static final LinkedHashMap f1123d;

    /* renamed from: a, reason: collision with root package name */
    public final Class f1124a;

    static {
        List a6 = AbstractC1728g.a(new Class[]{Function0.class, Function1.class, Function2.class, F5.n.class, R4.o.class, F5.o.class, F5.p.class, F5.q.class, F5.r.class, F5.s.class, F5.a.class, F5.b.class, F5.c.class, F5.d.class, F5.e.class, F5.f.class, F5.g.class, F5.h.class, F5.i.class, F5.j.class, F5.k.class, F5.l.class, F5.m.class});
        ArrayList arrayList = new ArrayList(AbstractC1731j.f(a6));
        int i6 = 0;
        for (Object obj : a6) {
            int i7 = i6 + 1;
            if (i6 >= 0) {
                arrayList.add(new C1678f((Class) obj, Integer.valueOf(i6)));
                i6 = i7;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        f1121b = t5.s.g(arrayList);
        HashMap hashMap = new HashMap();
        hashMap.put("boolean", "kotlin.Boolean");
        hashMap.put("char", "kotlin.Char");
        hashMap.put("byte", "kotlin.Byte");
        hashMap.put("short", "kotlin.Short");
        hashMap.put("int", "kotlin.Int");
        hashMap.put("float", "kotlin.Float");
        hashMap.put("long", "kotlin.Long");
        hashMap.put("double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap2.put("java.lang.Character", "kotlin.Char");
        hashMap2.put("java.lang.Byte", "kotlin.Byte");
        hashMap2.put("java.lang.Short", "kotlin.Short");
        hashMap2.put("java.lang.Integer", "kotlin.Int");
        hashMap2.put("java.lang.Float", "kotlin.Float");
        hashMap2.put("java.lang.Long", "kotlin.Long");
        hashMap2.put("java.lang.Double", "kotlin.Double");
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
        i.e("<get-values>(...)", values);
        for (String str : values) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            i.c(str);
            sb.append(O5.h.s(str, str));
            sb.append("CompanionObject");
            hashMap3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f1121b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int intValue = ((Number) entry.getValue()).intValue();
            hashMap3.put(cls.getName(), "kotlin.Function" + intValue);
        }
        f1122c = hashMap3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(t5.s.c(hashMap3.size()));
        for (Map.Entry entry2 : hashMap3.entrySet()) {
            Object key = entry2.getKey();
            String str2 = (String) entry2.getValue();
            i.c(str2);
            linkedHashMap.put(key, O5.h.s(str2, str2));
        }
        f1123d = linkedHashMap;
    }

    public e(Class cls) {
        i.f("jClass", cls);
        this.f1124a = cls;
    }

    @Override // G5.d
    public final Class a() {
        return this.f1124a;
    }

    public final String b() {
        String str;
        Class cls = this.f1124a;
        i.f("jClass", cls);
        String str2 = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return O5.h.r(simpleName, enclosingMethod.getName() + '$');
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return O5.h.r(simpleName, enclosingConstructor.getName() + '$');
            }
            int indexOf = simpleName.indexOf(36, 0);
            if (indexOf == -1) {
                return simpleName;
            }
            String substring = simpleName.substring(indexOf + 1, simpleName.length());
            i.e("substring(...)", substring);
            return substring;
        }
        boolean isArray = cls.isArray();
        LinkedHashMap linkedHashMap = f1123d;
        if (isArray) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                str2 = str.concat("Array");
            }
            if (str2 == null) {
                return "Array";
            }
            return str2;
        }
        String str3 = (String) linkedHashMap.get(cls.getName());
        if (str3 == null) {
            return cls.getSimpleName();
        }
        return str3;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof e) && AbstractC0394y0.a(this).equals(AbstractC0394y0.a((M5.b) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0394y0.a(this).hashCode();
    }

    public final String toString() {
        return this.f1124a + " (Kotlin reflection is not available)";
    }
}
