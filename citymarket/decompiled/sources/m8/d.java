package m8;

/* loaded from: classes3.dex */
public final class d implements e, ea.a {

    /* renamed from: a, reason: collision with root package name */
    private final int f31246a;

    /* renamed from: b, reason: collision with root package name */
    private final int f31247b;

    /* renamed from: c, reason: collision with root package name */
    private final /* synthetic */ ea.d f31248c;

    public d(int i10, int i11) {
        this.f31248c = new ea.d(i10, i11);
        this.f31246a = i10;
        this.f31247b = i11;
    }

    public boolean a(int i10) {
        return this.f31248c.v(i10);
    }

    @Override // ea.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer m() {
        return this.f31248c.m();
    }

    public final int c() {
        return this.f31247b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ea.a
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return a(((Number) comparable).intValue());
    }

    public final int d() {
        return this.f31246a;
    }

    @Override // ea.a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Integer l() {
        return this.f31248c.l();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f31246a == dVar.f31246a && this.f31247b == dVar.f31247b;
    }

    public final boolean f() {
        return this.f31247b == this.f31246a;
    }

    public int hashCode() {
        return (this.f31246a * 31) + this.f31247b;
    }

    public String toString() {
        return "FpsRange(min=" + this.f31246a + ", max=" + this.f31247b + ")";
    }
}
