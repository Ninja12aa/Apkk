package U2;

import X2.AbstractC0232d3;

/* loaded from: classes.dex */
public final class u extends v {

    /* renamed from: U, reason: collision with root package name */
    public final transient int f3184U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f3185V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ v f3186W;

    public u(v vVar, int i5, int i6) {
        this.f3186W = vVar;
        this.f3184U = i5;
        this.f3185V = i6;
    }

    @Override // U2.s
    public final Object[] a() {
        return this.f3186W.a();
    }

    @Override // U2.s
    public final int b() {
        return this.f3186W.b() + this.f3184U;
    }

    @Override // U2.s
    public final int c() {
        return this.f3186W.b() + this.f3184U + this.f3185V;
    }

    @Override // U2.s
    public final boolean f() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        AbstractC0232d3.a(i5, this.f3185V);
        return this.f3186W.get(i5 + this.f3184U);
    }

    @Override // U2.v, java.util.List
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public final v subList(int i5, int i6) {
        AbstractC0232d3.b(i5, i6, this.f3185V);
        int i7 = this.f3184U;
        return this.f3186W.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3185V;
    }
}
