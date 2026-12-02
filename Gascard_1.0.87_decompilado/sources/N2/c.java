package N2;

import O2.Z0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends d {

    /* renamed from: M, reason: collision with root package name */
    public final transient int f2209M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f2210Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ d f2211X;

    public c(d dVar, int i6, int i7) {
        this.f2211X = dVar;
        this.f2209M = i6;
        this.f2210Q = i7;
    }

    @Override // N2.a
    public final int e() {
        return this.f2211X.f() + this.f2209M + this.f2210Q;
    }

    @Override // N2.a
    public final int f() {
        return this.f2211X.f() + this.f2209M;
    }

    @Override // N2.a
    public final Object[] g() {
        return this.f2211X.g();
    }

    @Override // java.util.List
    public final Object get(int i6) {
        Z0.a(i6, this.f2210Q);
        return this.f2211X.get(i6 + this.f2209M);
    }

    @Override // N2.d, java.util.List
    /* renamed from: h */
    public final d subList(int i6, int i7) {
        Z0.c(i6, i7, this.f2210Q);
        int i8 = this.f2209M;
        return this.f2211X.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2210Q;
    }
}
