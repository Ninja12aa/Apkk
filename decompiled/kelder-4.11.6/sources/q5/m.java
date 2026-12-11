package q5;

import G4.s;
import G4.t;
import X2.AbstractC0317s;
import X2.AbstractC0333u3;
import Y2.AbstractC0411f0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public class m implements o5.d, b {

    /* renamed from: a, reason: collision with root package name */
    public final String f11571a;

    /* renamed from: b, reason: collision with root package name */
    public final e f11572b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11573c;

    /* renamed from: d, reason: collision with root package name */
    public int f11574d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final String[] f11575e;

    /* renamed from: f, reason: collision with root package name */
    public final List[] f11576f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f11577g;

    /* renamed from: h, reason: collision with root package name */
    public Object f11578h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f11579i;
    public final Object j;

    /* renamed from: k, reason: collision with root package name */
    public final Object f11580k;

    public m(String str, e eVar, int i5) {
        final int i6 = 1;
        this.f11571a = str;
        this.f11572b = eVar;
        this.f11573c = i5;
        String[] strArr = new String[i5];
        final int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            strArr[i8] = "[UNINITIALIZED]";
        }
        this.f11575e = strArr;
        int i9 = this.f11573c;
        this.f11576f = new List[i9];
        this.f11577g = new boolean[i9];
        this.f11578h = t.f1730S;
        F4.e[] eVarArr = F4.e.f1644S;
        this.f11579i = AbstractC0317s.a(new R4.a(this) { // from class: q5.l

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ m f11570T;

            {
                this.f11570T = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [F4.d, java.lang.Object] */
            @Override // R4.a
            public final Object invoke() {
                ArrayList arrayList;
                switch (i7) {
                    case 0:
                        m5.a[] childSerializers = this.f11570T.f11572b.childSerializers();
                        return childSerializers == null ? k.f11568b : childSerializers;
                    case 1:
                        m5.a[] typeParametersSerializers = this.f11570T.f11572b.typeParametersSerializers();
                        if (typeParametersSerializers != null) {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (m5.a aVar : typeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        } else {
                            arrayList = null;
                        }
                        return k.b(arrayList);
                    default:
                        m mVar = this.f11570T;
                        return Integer.valueOf(k.c(mVar, (o5.d[]) mVar.j.getValue()));
                }
            }
        });
        this.j = AbstractC0317s.a(new R4.a(this) { // from class: q5.l

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ m f11570T;

            {
                this.f11570T = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [F4.d, java.lang.Object] */
            @Override // R4.a
            public final Object invoke() {
                ArrayList arrayList;
                switch (i6) {
                    case 0:
                        m5.a[] childSerializers = this.f11570T.f11572b.childSerializers();
                        return childSerializers == null ? k.f11568b : childSerializers;
                    case 1:
                        m5.a[] typeParametersSerializers = this.f11570T.f11572b.typeParametersSerializers();
                        if (typeParametersSerializers != null) {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (m5.a aVar : typeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        } else {
                            arrayList = null;
                        }
                        return k.b(arrayList);
                    default:
                        m mVar = this.f11570T;
                        return Integer.valueOf(k.c(mVar, (o5.d[]) mVar.j.getValue()));
                }
            }
        });
        final int i10 = 2;
        this.f11580k = AbstractC0317s.a(new R4.a(this) { // from class: q5.l

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ m f11570T;

            {
                this.f11570T = this;
            }

            /* JADX WARN: Type inference failed for: r1v3, types: [F4.d, java.lang.Object] */
            @Override // R4.a
            public final Object invoke() {
                ArrayList arrayList;
                switch (i10) {
                    case 0:
                        m5.a[] childSerializers = this.f11570T.f11572b.childSerializers();
                        return childSerializers == null ? k.f11568b : childSerializers;
                    case 1:
                        m5.a[] typeParametersSerializers = this.f11570T.f11572b.typeParametersSerializers();
                        if (typeParametersSerializers != null) {
                            arrayList = new ArrayList(typeParametersSerializers.length);
                            for (m5.a aVar : typeParametersSerializers) {
                                arrayList.add(aVar.getDescriptor());
                            }
                        } else {
                            arrayList = null;
                        }
                        return k.b(arrayList);
                    default:
                        m mVar = this.f11570T;
                        return Integer.valueOf(k.c(mVar, (o5.d[]) mVar.j.getValue()));
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map] */
    @Override // o5.d
    public final int a(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        Integer num = (Integer) this.f11578h.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // o5.d
    public final String b() {
        return this.f11571a;
    }

    @Override // o5.d
    public final AbstractC0411f0 c() {
        return o5.f.f11449b;
    }

    @Override // o5.d
    public final int d() {
        return this.f11573c;
    }

    @Override // o5.d
    public final String e(int i5) {
        return this.f11575e[i5];
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [F4.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [F4.d, java.lang.Object] */
    public boolean equals(Object obj) {
        int i5;
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            o5.d dVar = (o5.d) obj;
            if (this.f11571a.equals(dVar.b()) && Arrays.equals((o5.d[]) this.j.getValue(), (o5.d[]) ((m) obj).j.getValue())) {
                int d4 = dVar.d();
                int i6 = this.f11573c;
                if (i6 == d4) {
                    for (0; i5 < i6; i5 + 1) {
                        i5 = (kotlin.jvm.internal.l.a(i(i5).b(), dVar.i(i5).b()) && kotlin.jvm.internal.l.a(i(i5).c(), dVar.i(i5).c())) ? i5 + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // q5.b
    public final Set f() {
        return this.f11578h.keySet();
    }

    @Override // o5.d
    public final boolean g() {
        return false;
    }

    @Override // o5.d
    public final List getAnnotations() {
        return s.f1729S;
    }

    @Override // o5.d
    public final List h(int i5) {
        List list = this.f11576f[i5];
        return list == null ? s.f1729S : list;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [F4.d, java.lang.Object] */
    public int hashCode() {
        return ((Number) this.f11580k.getValue()).intValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [F4.d, java.lang.Object] */
    @Override // o5.d
    public final o5.d i(int i5) {
        return ((m5.a[]) this.f11579i.getValue())[i5].getDescriptor();
    }

    @Override // o5.d
    public boolean isInline() {
        return false;
    }

    @Override // o5.d
    public final boolean j(int i5) {
        return this.f11577g[i5];
    }

    public final void k(String str, boolean z2) {
        int i5 = this.f11574d + 1;
        this.f11574d = i5;
        String[] strArr = this.f11575e;
        strArr[i5] = str;
        this.f11577g[i5] = z2;
        this.f11576f[i5] = null;
        if (i5 == this.f11573c - 1) {
            HashMap hashMap = new HashMap();
            int length = strArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                hashMap.put(strArr[i6], Integer.valueOf(i6));
            }
            this.f11578h = hashMap;
        }
    }

    public final String toString() {
        return G4.k.p(AbstractC0333u3.a(0, this.f11573c), ", ", this.f11571a.concat("("), ")", new G4.a(2, this), 24);
    }
}
