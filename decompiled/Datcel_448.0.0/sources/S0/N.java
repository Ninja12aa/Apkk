package S0;

import java.io.IOException;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final /* synthetic */ class N implements InterfaceC1511f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H0.f f5911a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f5912b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0.g f5913c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IOException f5914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f5915e;

    public /* synthetic */ N(H0.f fVar, B b9, P0.g gVar, IOException iOException, boolean z8) {
        this.f5911a = fVar;
        this.f5912b = b9;
        this.f5913c = gVar;
        this.f5914d = iOException;
        this.f5915e = z8;
    }

    @Override // y0.InterfaceC1511f
    public final void accept(Object obj) {
        P p9 = (P) obj;
        H0.f fVar = this.f5911a;
        p9.f(fVar.f2487a, fVar.f2488b, this.f5912b, this.f5913c, this.f5914d, this.f5915e);
    }
}
