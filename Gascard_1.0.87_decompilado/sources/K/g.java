package K;

import O2.O0;
import d3.InterfaceFutureC0908a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements a0.k {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f1607H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ InterfaceFutureC0908a f1608L;

    public /* synthetic */ g(InterfaceFutureC0908a interfaceFutureC0908a, int i6) {
        this.f1607H = i6;
        this.f1608L = interfaceFutureC0908a;
    }

    @Override // a0.k
    public final Object d(a0.i iVar) {
        switch (this.f1607H) {
            case 0:
                J.a a6 = O0.a();
                InterfaceFutureC0908a interfaceFutureC0908a = this.f1608L;
                i.f(false, interfaceFutureC0908a, iVar, a6);
                return "nonCancellationPropagating[" + interfaceFutureC0908a + "]";
            default:
                A.d dVar = new A.d(10, iVar);
                J.a a7 = O0.a();
                InterfaceFutureC0908a interfaceFutureC0908a2 = this.f1608L;
                interfaceFutureC0908a2.a(dVar, a7);
                return "transformVoidFuture [" + interfaceFutureC0908a2 + "]";
        }
    }
}
