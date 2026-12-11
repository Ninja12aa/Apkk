package k3;

import java.util.concurrent.Executor;
import r3.I;

/* renamed from: k3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1501n implements InterfaceC1503p, InterfaceC1493f, InterfaceC1492e, InterfaceC1490c {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f10506S;

    /* renamed from: T, reason: collision with root package name */
    public final Executor f10507T;

    /* renamed from: U, reason: collision with root package name */
    public final InterfaceC1489b f10508U;

    /* renamed from: V, reason: collision with root package name */
    public final C1504q f10509V;

    public /* synthetic */ C1501n(Executor executor, InterfaceC1489b interfaceC1489b, C1504q c1504q, int i5) {
        this.f10506S = i5;
        this.f10507T = executor;
        this.f10508U = interfaceC1489b;
        this.f10509V = c1504q;
    }

    @Override // k3.InterfaceC1503p
    public final void a(AbstractC1497j abstractC1497j) {
        switch (this.f10506S) {
            case 0:
                this.f10507T.execute(new H.k(this, abstractC1497j));
                break;
            default:
                this.f10507T.execute(new I(this, abstractC1497j));
                break;
        }
    }

    @Override // k3.InterfaceC1490c
    public void onCanceled() {
        this.f10509V.r();
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        this.f10509V.q(exc);
    }

    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        this.f10509V.o(obj);
    }
}
