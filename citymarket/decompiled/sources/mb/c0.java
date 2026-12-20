package mb;

/* loaded from: classes3.dex */
public class c0 extends y0 implements z {

    /* renamed from: g, reason: collision with root package name */
    protected transient int f31301g;

    c0(s sVar, int i10) {
        super(sVar, null);
        this.f31301g = i10;
        T0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31301g;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        s sVar = (s) W0();
        this.f31303e = sVar.a3(this.f31301g);
        I0(sVar.P2(this.f31301g) == 1);
    }
}
