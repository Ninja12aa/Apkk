package S0;

import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final /* synthetic */ class L implements InterfaceC1511f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.f f5903a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f5904b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0.g f5905c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5906d;

    public /* synthetic */ L(H0.f fVar, B b9, P0.g gVar, int i9) {
        this.f5903a = fVar;
        this.f5904b = b9;
        this.f5905c = gVar;
        this.f5906d = i9;
    }

    @Override // y0.InterfaceC1511f
    public final void accept(Object obj) {
        P p9 = (P) obj;
        H0.f fVar = this.f5903a;
        p9.n(fVar.f2487a, fVar.f2488b, this.f5904b, this.f5905c, this.f5906d);
    }
}
