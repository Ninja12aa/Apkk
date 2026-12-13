package o5;

/* loaded from: classes.dex */
public final class a extends o {

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14658c;

    public a(Boolean bool, s sVar) {
        super(sVar);
        this.f14658c = bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f14658c == aVar.f14658c && this.f14689a.equals(aVar.f14689a);
    }

    @Override // o5.s
    public final Object getValue() {
        return Boolean.valueOf(this.f14658c);
    }

    public final int hashCode() {
        return this.f14689a.hashCode() + (this.f14658c ? 1 : 0);
    }

    @Override // o5.o
    public final int i(o oVar) {
        boolean z8 = ((a) oVar).f14658c;
        boolean z9 = this.f14658c;
        if (z9 == z8) {
            return 0;
        }
        return z9 ? 1 : -1;
    }

    @Override // o5.s
    public final s j(s sVar) {
        return new a(Boolean.valueOf(this.f14658c), sVar);
    }

    @Override // o5.o
    public final int k() {
        return 2;
    }

    @Override // o5.s
    public final String n(int i9) {
        return v(i9) + "boolean:" + this.f14658c;
    }
}
