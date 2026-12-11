package X2;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class X4 extends T4 {

    /* renamed from: U, reason: collision with root package name */
    public final transient Z4 f3751U;

    /* renamed from: V, reason: collision with root package name */
    public final transient Y4 f3752V;

    public X4(Z4 z42, Y4 y42) {
        this.f3751U = z42;
        this.f3752V = y42;
    }

    @Override // X2.AbstractC0281l4
    public final int a(Object[] objArr) {
        return this.f3752V.a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3751U.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f3752V.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        this.f3751U.getClass();
        return 1;
    }
}
