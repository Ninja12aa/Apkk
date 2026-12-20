package mb;

/* loaded from: classes3.dex */
public class p extends d implements z {

    /* renamed from: g, reason: collision with root package name */
    protected transient int f31392g;

    p(s sVar, int i10) {
        super(sVar, null);
        this.f31392g = i10;
        T0(true);
    }

    @Override // mb.z
    public int H() {
        return this.f31392g;
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        this.f31303e = ((s) W0()).a3(this.f31392g);
    }
}
