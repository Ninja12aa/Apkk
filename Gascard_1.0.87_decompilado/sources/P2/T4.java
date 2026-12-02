package P2;

import O2.AbstractC0389x5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T4 extends U4 {

    /* renamed from: M, reason: collision with root package name */
    public final transient int f3481M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f3482Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ U4 f3483X;

    public T4(U4 u42, int i6, int i7) {
        this.f3483X = u42;
        this.f3481M = i6;
        this.f3482Q = i7;
    }

    @Override // P2.AbstractC0503m4
    public final int e() {
        return this.f3483X.f() + this.f3481M + this.f3482Q;
    }

    @Override // P2.AbstractC0503m4
    public final int f() {
        return this.f3483X.f() + this.f3481M;
    }

    @Override // P2.AbstractC0503m4
    public final Object[] g() {
        return this.f3483X.g();
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC0389x5.a(i6, this.f3482Q);
        return this.f3483X.get(i6 + this.f3481M);
    }

    @Override // P2.U4, java.util.List
    /* renamed from: h */
    public final U4 subList(int i6, int i7) {
        AbstractC0389x5.b(i6, i7, this.f3482Q);
        int i8 = this.f3481M;
        return this.f3483X.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3482Q;
    }
}
