package w3;

import O2.F8;
import io.sentry.android.core.Z;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: w3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1870a {

    /* renamed from: a, reason: collision with root package name */
    public final String f13944a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f13945b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f13946c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13947d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13948e;

    /* renamed from: f, reason: collision with root package name */
    public final c f13949f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f13950g;

    public C1870a(String str, Set set, Set set2, int i6, int i7, c cVar, Set set3) {
        this.f13944a = str;
        this.f13945b = Collections.unmodifiableSet(set);
        this.f13946c = Collections.unmodifiableSet(set2);
        this.f13947d = i6;
        this.f13948e = i7;
        this.f13949f = cVar;
        this.f13950g = Collections.unmodifiableSet(set3);
    }

    public static M4.i a(Class cls) {
        return new M4.i(cls, new Class[0]);
    }

    public static M4.i b(r rVar) {
        return new M4.i(rVar, new r[0]);
    }

    public static C1870a c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(r.a(cls));
        for (Class cls2 : clsArr) {
            F8.a("Null interface", cls2);
            hashSet.add(r.a(cls2));
        }
        return new C1870a(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new Z(27, obj), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f13945b.toArray()) + ">{" + this.f13947d + ", type=" + this.f13948e + ", deps=" + Arrays.toString(this.f13946c.toArray()) + "}";
    }
}
