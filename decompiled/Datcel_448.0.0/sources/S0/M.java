package S0;

import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final /* synthetic */ class M implements InterfaceC1511f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5907a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H0.f f5908b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B f5909c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P0.g f5910d;

    public /* synthetic */ M(H0.f fVar, B b9, P0.g gVar, int i9) {
        this.f5907a = i9;
        this.f5908b = fVar;
        this.f5909c = b9;
        this.f5910d = gVar;
    }

    @Override // y0.InterfaceC1511f
    public final void accept(Object obj) {
        P p9 = (P) obj;
        switch (this.f5907a) {
            case 0:
                H0.f fVar = this.f5908b;
                p9.d(fVar.f2487a, fVar.f2488b, this.f5909c, this.f5910d);
                break;
            default:
                H0.f fVar2 = this.f5908b;
                p9.D(fVar2.f2487a, fVar2.f2488b, this.f5909c, this.f5910d);
                break;
        }
    }
}
