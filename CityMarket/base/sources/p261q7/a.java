package p261q7;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p155jc.h;

/* JADX INFO: compiled from: Component.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<s<? super T>> f35206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<i> f35207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d<T> f35210f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<Class<?>> f35211g;

    /* JADX INFO: compiled from: Component.java */
    public static class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f35212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f35213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f35214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f35215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f35216e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public d<T> f35217f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashSet f35218g;

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.f35212a = null;
            HashSet hashSet = new HashSet();
            this.f35213b = hashSet;
            this.f35214c = new HashSet();
            this.f35215d = 0;
            this.f35216e = 0;
            this.f35218g = new HashSet();
            r.a(cls, "Null interface");
            hashSet.add(s.a(cls));
            for (Class<? super T> cls2 : clsArr) {
                r.a(cls2, "Null interface");
                this.f35213b.add(s.a(cls2));
            }
        }

        @SafeVarargs
        private b(s<T> sVar, s<? super T>... sVarArr) {
            this.f35212a = null;
            HashSet hashSet = new HashSet();
            this.f35213b = hashSet;
            this.f35214c = new HashSet();
            this.f35215d = 0;
            this.f35216e = 0;
            this.f35218g = new HashSet();
            r.a(sVar, "Null interface");
            hashSet.add(sVar);
            for (s<? super T> sVar2 : sVarArr) {
                r.a(sVar2, "Null interface");
            }
            Collections.addAll(this.f35213b, sVarArr);
        }

        public final void a(i iVar) {
            if (this.f35213b.contains(iVar.f35241a)) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            this.f35214c.add(iVar);
        }

        public final a<T> b() {
            if (this.f35217f != null) {
                return new a<>(this.f35212a, new HashSet(this.f35213b), new HashSet(this.f35214c), this.f35215d, this.f35216e, this.f35217f, this.f35218g);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        public final void c(d dVar) {
            r.a(dVar, "Null factory");
            this.f35217f = dVar;
        }

        public final void d(int i10) {
            if (!(this.f35215d == 0)) {
                throw new IllegalStateException("Instantiation type has already been set.");
            }
            this.f35215d = i10;
        }
    }

    private a(String str, Set<s<? super T>> set, Set<i> set2, int i10, int i11, d<T> dVar, Set<Class<?>> set3) {
        this.f35205a = str;
        this.f35206b = Collections.unmodifiableSet(set);
        this.f35207c = Collections.unmodifiableSet(set2);
        this.f35208d = i10;
        this.f35209e = i11;
        this.f35210f = dVar;
        this.f35211g = Collections.unmodifiableSet(set3);
    }

    public static <T> b<T> a(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    public static <T> b<T> b(s<T> sVar) {
        return new b<>(sVar, new s[0]);
    }

    @SafeVarargs
    public static <T> a<T> c(T t10, Class<T> cls, Class<? super T>... clsArr) {
        b bVar = new b(cls, clsArr);
        bVar.f35217f = new h(t10, 5);
        return bVar.b();
    }

    public final a d(Cc.a aVar) {
        return new a(this.f35205a, this.f35206b, this.f35207c, this.f35208d, this.f35209e, aVar, this.f35211g);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f35206b.toArray()) + ">{" + this.f35208d + ", type=" + this.f35209e + ", deps=" + Arrays.toString(this.f35207c.toArray()) + "}";
    }
}
