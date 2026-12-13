package Z4;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class r implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Set f8168a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f8169b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f8170c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f8171d;

    /* renamed from: e, reason: collision with root package name */
    public final Set f8172e;

    /* renamed from: f, reason: collision with root package name */
    public final Set f8173f;

    /* renamed from: g, reason: collision with root package name */
    public final b f8174g;

    public r(a aVar, b bVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (h hVar : aVar.f8128c) {
            int i9 = hVar.f8151c;
            boolean z8 = i9 == 0;
            int i10 = hVar.f8150b;
            p pVar = hVar.f8149a;
            if (z8) {
                if (i10 == 2) {
                    hashSet4.add(pVar);
                } else {
                    hashSet.add(pVar);
                }
            } else if (i9 == 2) {
                hashSet3.add(pVar);
            } else if (i10 == 2) {
                hashSet5.add(pVar);
            } else {
                hashSet2.add(pVar);
            }
        }
        Set set = aVar.f8132g;
        if (!set.isEmpty()) {
            hashSet.add(p.a(y5.b.class));
        }
        this.f8168a = Collections.unmodifiableSet(hashSet);
        this.f8169b = Collections.unmodifiableSet(hashSet2);
        this.f8170c = Collections.unmodifiableSet(hashSet3);
        this.f8171d = Collections.unmodifiableSet(hashSet4);
        this.f8172e = Collections.unmodifiableSet(hashSet5);
        this.f8173f = set;
        this.f8174g = bVar;
    }

    @Override // Z4.b
    public final Object a(Class cls) {
        if (this.f8168a.contains(p.a(cls))) {
            Object a2 = this.f8174g.a(cls);
            return !cls.equals(y5.b.class) ? a2 : new q(this.f8173f, (y5.b) a2);
        }
        throw new B6.b("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // Z4.b
    public final B5.b b(p pVar) {
        if (this.f8172e.contains(pVar)) {
            return this.f8174g.b(pVar);
        }
        throw new B6.b("Attempting to request an undeclared dependency Provider<Set<" + pVar + ">>.");
    }

    @Override // Z4.b
    public final B5.b c(p pVar) {
        if (this.f8169b.contains(pVar)) {
            return this.f8174g.c(pVar);
        }
        throw new B6.b("Attempting to request an undeclared dependency Provider<" + pVar + ">.");
    }

    @Override // Z4.b
    public final B5.b d(Class cls) {
        return c(p.a(cls));
    }

    @Override // Z4.b
    public final n e(p pVar) {
        if (this.f8170c.contains(pVar)) {
            return this.f8174g.e(pVar);
        }
        throw new B6.b("Attempting to request an undeclared dependency Deferred<" + pVar + ">.");
    }

    @Override // Z4.b
    public final Object f(p pVar) {
        if (this.f8168a.contains(pVar)) {
            return this.f8174g.f(pVar);
        }
        throw new B6.b("Attempting to request an undeclared dependency " + pVar + ".");
    }

    @Override // Z4.b
    public final Set g(p pVar) {
        if (this.f8171d.contains(pVar)) {
            return this.f8174g.g(pVar);
        }
        throw new B6.b("Attempting to request an undeclared dependency Set<" + pVar + ">.");
    }

    @Override // Z4.b
    public final n h(Class cls) {
        return e(p.a(cls));
    }
}
