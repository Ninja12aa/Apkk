package Z4;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f8126a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f8127b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f8128c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8129d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8130e;

    /* renamed from: f, reason: collision with root package name */
    public final c f8131f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f8132g;

    public a(String str, Set set, Set set2, int i9, int i10, c cVar, Set set3) {
        this.f8126a = str;
        this.f8127b = Collections.unmodifiableSet(set);
        this.f8128c = Collections.unmodifiableSet(set2);
        this.f8129d = i9;
        this.f8130e = i10;
        this.f8131f = cVar;
        this.f8132g = Collections.unmodifiableSet(set3);
    }

    public static D6.i a(p pVar) {
        return new D6.i(pVar, new p[0]);
    }

    public static D6.i b(Class cls) {
        return new D6.i(cls, new Class[0]);
    }

    public static a c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(p.a(cls));
        for (Class cls2 : clsArr) {
            AbstractC1404c.b(cls2, "Null interface");
            hashSet.add(p.a(cls2));
        }
        return new a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new D0.d(obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f8127b.toArray()) + ">{" + this.f8129d + ", type=" + this.f8130e + ", deps=" + Arrays.toString(this.f8128c.toArray()) + "}";
    }
}
