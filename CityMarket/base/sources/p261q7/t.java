package p261q7;

import K7.c;
import N7.b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: RestrictedComponentContainer.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<s<?>> f35259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<s<?>> f35260b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set<s<?>> f35261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set<s<?>> f35262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Set<s<?>> f35263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<Class<?>> f35264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f35265g;

    /* JADX INFO: compiled from: RestrictedComponentContainer.java */
    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<Class<?>> f35266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f35267b;

        public a(Set<Class<?>> set, c cVar) {
            this.f35266a = set;
            this.f35267b = cVar;
        }

        @Override // K7.c
        public final void a(K7.a<?> aVar) {
            if (!this.f35266a.contains(aVar.f4227a)) {
                throw new k(String.format("Attempting to publish an undeclared event %s.", aVar));
            }
            this.f35267b.a(aVar);
        }
    }

    public t(p261q7.a<?> aVar, b bVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (i iVar : aVar.f35207c) {
            int i10 = iVar.f35243c;
            boolean z10 = i10 == 0;
            int i11 = iVar.f35242b;
            s<?> sVar = iVar.f35241a;
            if (z10) {
                if (i11 == 2) {
                    hashSet4.add(sVar);
                } else {
                    hashSet.add(sVar);
                }
            } else if (i10 == 2) {
                hashSet3.add(sVar);
            } else if (i11 == 2) {
                hashSet5.add(sVar);
            } else {
                hashSet2.add(sVar);
            }
        }
        Set<Class<?>> set = aVar.f35211g;
        if (!set.isEmpty()) {
            hashSet.add(s.a(c.class));
        }
        this.f35259a = Collections.unmodifiableSet(hashSet);
        this.f35260b = Collections.unmodifiableSet(hashSet2);
        this.f35261c = Collections.unmodifiableSet(hashSet3);
        this.f35262d = Collections.unmodifiableSet(hashSet4);
        this.f35263e = Collections.unmodifiableSet(hashSet5);
        this.f35264f = set;
        this.f35265g = bVar;
    }

    @Override // p261q7.b
    public final <T> b<T> a(s<T> sVar) {
        if (this.f35260b.contains(sVar)) {
            return this.f35265g.a(sVar);
        }
        throw new k("Attempting to request an undeclared dependency Provider<" + sVar + ">.");
    }

    @Override // p261q7.b
    public final <T> b<T> b(Class<T> cls) {
        return a(s.a(cls));
    }

    @Override // p261q7.b
    public final <T> N7.a<T> c(s<T> sVar) {
        if (this.f35261c.contains(sVar)) {
            return this.f35265g.c(sVar);
        }
        throw new k("Attempting to request an undeclared dependency Deferred<" + sVar + ">.");
    }

    @Override // p261q7.b
    public final <T> b<Set<T>> d(s<T> sVar) {
        if (this.f35263e.contains(sVar)) {
            return this.f35265g.d(sVar);
        }
        throw new k("Attempting to request an undeclared dependency Provider<Set<" + sVar + ">>.");
    }

    @Override // p261q7.b
    public final <T> Set<T> e(s<T> sVar) {
        if (this.f35262d.contains(sVar)) {
            return this.f35265g.e(sVar);
        }
        throw new k("Attempting to request an undeclared dependency Set<" + sVar + ">.");
    }

    @Override // p261q7.b
    public final <T> T f(s<T> sVar) {
        if (this.f35259a.contains(sVar)) {
            return (T) this.f35265g.f(sVar);
        }
        throw new k("Attempting to request an undeclared dependency " + sVar + ".");
    }

    public final <T> N7.a<T> g(Class<T> cls) {
        return c(s.a(cls));
    }

    @Override // p261q7.b
    public final <T> T get(Class<T> cls) {
        if (this.f35259a.contains(s.a(cls))) {
            T t10 = (T) this.f35265g.get(cls);
            return !cls.equals(c.class) ? t10 : (T) new a(this.f35264f, (c) t10);
        }
        throw new k("Attempting to request an undeclared dependency " + cls + ".");
    }
}
