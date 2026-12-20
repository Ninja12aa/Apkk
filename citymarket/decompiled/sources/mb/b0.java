package mb;

/* loaded from: classes3.dex */
public class b0 extends w0 implements z {

    /* renamed from: h, reason: collision with root package name */
    protected transient int f31300h;

    b0(s sVar, int i10) {
        super(sVar, null, null);
        this.f31300h = i10;
        T0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31300h;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) W0();
        this.f31434g = sVar.R2(this.f31300h);
        this.f31303e = sVar.a3(this.f31300h);
    }
}
