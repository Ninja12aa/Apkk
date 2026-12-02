package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F extends G {

    /* renamed from: M, reason: collision with root package name */
    public final transient int f2381M;

    /* renamed from: Q, reason: collision with root package name */
    public final transient int f2382Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ G f2383X;

    public F(G g6, int i6, int i7) {
        this.f2383X = g6;
        this.f2381M = i6;
        this.f2382Q = i7;
    }

    @Override // O2.B
    public final int e() {
        return this.f2383X.f() + this.f2381M + this.f2382Q;
    }

    @Override // O2.B
    public final int f() {
        return this.f2383X.f() + this.f2381M;
    }

    @Override // O2.B
    public final Object[] g() {
        return this.f2383X.g();
    }

    @Override // java.util.List
    public final Object get(int i6) {
        AbstractC0236i1.a(i6, this.f2382Q);
        return this.f2383X.get(i6 + this.f2381M);
    }

    @Override // O2.G, java.util.List
    /* renamed from: h */
    public final G subList(int i6, int i7) {
        AbstractC0236i1.b(i6, i7, this.f2382Q);
        int i8 = this.f2381M;
        return this.f2383X.subList(i6 + i8, i7 + i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2382Q;
    }
}
