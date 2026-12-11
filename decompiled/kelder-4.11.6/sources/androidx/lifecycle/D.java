package androidx.lifecycle;

import u.C1749A;

/* loaded from: classes.dex */
public final class D implements F {

    /* renamed from: a, reason: collision with root package name */
    public final E f6120a;

    /* renamed from: b, reason: collision with root package name */
    public final C1749A f6121b;

    /* renamed from: c, reason: collision with root package name */
    public int f6122c = -1;

    public D(E e6, C1749A c1749a) {
        this.f6120a = e6;
        this.f6121b = c1749a;
    }

    @Override // androidx.lifecycle.F
    public final void a(Object obj) {
        int i5 = this.f6122c;
        E e6 = this.f6120a;
        if (i5 != e6.getVersion()) {
            this.f6122c = e6.getVersion();
            this.f6121b.a(obj);
        }
    }
}
