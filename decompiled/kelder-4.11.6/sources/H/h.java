package H;

import X2.AbstractC0329u;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements androidx.concurrent.futures.l, a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1749S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f1750T;

    public /* synthetic */ h(ListenableFuture listenableFuture, int i5) {
        this.f1749S = i5;
        this.f1750T = listenableFuture;
    }

    @Override // H.a, t2.InterfaceC1746f
    public ListenableFuture apply(Object obj) {
        switch (this.f1749S) {
            case 2:
                return ((C.h) this.f1750T.get()).b();
            default:
                return ((C.h) this.f1750T.get()).a();
        }
    }

    @Override // androidx.concurrent.futures.l
    public Object s(androidx.concurrent.futures.k kVar) {
        switch (this.f1749S) {
            case 0:
                i iVar = new i(0, kVar);
                G.b a3 = AbstractC0329u.a();
                ListenableFuture listenableFuture = this.f1750T;
                listenableFuture.addListener(iVar, a3);
                return "transformVoidFuture [" + listenableFuture + "]";
            default:
                G.b a6 = AbstractC0329u.a();
                ListenableFuture listenableFuture2 = this.f1750T;
                l.h(false, listenableFuture2, kVar, a6);
                return "nonCancellationPropagating[" + listenableFuture2 + "]";
        }
    }
}
