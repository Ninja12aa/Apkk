package Y2;

/* renamed from: Y2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0526s extends AbstractC0535t {

    /* renamed from: U, reason: collision with root package name */
    public final transient int f4872U;

    /* renamed from: V, reason: collision with root package name */
    public final transient int f4873V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ AbstractC0535t f4874W;

    public C0526s(AbstractC0535t abstractC0535t, int i5, int i6) {
        this.f4874W = abstractC0535t;
        this.f4872U = i5;
        this.f4873V = i6;
    }

    @Override // Y2.AbstractC0500p
    public final int b() {
        return this.f4874W.c() + this.f4872U + this.f4873V;
    }

    @Override // Y2.AbstractC0500p
    public final int c() {
        return this.f4874W.c() + this.f4872U;
    }

    @Override // Y2.AbstractC0500p
    public final Object[] f() {
        return this.f4874W.f();
    }

    @Override // java.util.List
    public final Object get(int i5) {
        X2.C3.a(i5, this.f4873V);
        return this.f4874W.get(i5 + this.f4872U);
    }

    @Override // Y2.AbstractC0535t, java.util.List
    /* renamed from: i */
    public final AbstractC0535t subList(int i5, int i6) {
        X2.C3.b(i5, i6, this.f4873V);
        int i7 = this.f4872U;
        return this.f4874W.subList(i5 + i7, i6 + i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4873V;
    }
}
