package L2;

import O2.V0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class p extends q {

    /* renamed from: M, reason: collision with root package name */
    public final transient int f1909M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f1910Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ q f1911X;

    public p(q qVar, int i6, int i7) {
        this.f1911X = qVar;
        this.f1909M = i6;
        this.f1910Q = i7;
    }

    @Override // L2.n
    public final Object[] d() {
        return this.f1911X.d();
    }

    @Override // L2.n
    public final int e() {
        return this.f1911X.e() + this.f1909M;
    }

    @Override // L2.n
    public final int f() {
        return this.f1911X.e() + this.f1909M + this.f1910Q;
    }

    @Override // L2.n
    public final boolean g() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i6) {
        V0.a(i6, this.f1910Q);
        return this.f1911X.get(i6 + this.f1909M);
    }

    @Override // L2.q, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final q subList(int i6, int i7) {
        V0.b(i6, i7, this.f1910Q);
        int i8 = this.f1909M;
        return this.f1911X.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1910Q;
    }
}
