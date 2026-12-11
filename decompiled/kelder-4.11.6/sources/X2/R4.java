package X2;

/* loaded from: classes.dex */
public final class R4 extends S4 {

    /* renamed from: U, reason: collision with root package name */
    public final transient int f3721U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3722V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ S4 f3723W;

    public R4(S4 s42, int i5, int i6) {
        this.f3723W = s42;
        this.f3721U = i5;
        this.f3722V = i6;
    }

    @Override // X2.AbstractC0281l4
    public final int b() {
        return this.f3723W.c() + this.f3721U + this.f3722V;
    }

    @Override // X2.AbstractC0281l4
    public final int c() {
        return this.f3723W.c() + this.f3721U;
    }

    @Override // X2.AbstractC0281l4
    public final Object[] f() {
        return this.f3723W.f();
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0321s3.a(i5, this.f3722V);
        return this.f3723W.get(i5 + this.f3721U);
    }

    @Override // X2.S4, java.util.List
    /* renamed from: i */
    public final S4 subList(int i5, int i6) {
        AbstractC0321s3.b(i5, i6, this.f3722V);
        int i7 = this.f3721U;
        return this.f3723W.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3722V;
    }
}
