package R;

import N.InterfaceC0906l;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements h0.b.c, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f6422a;

    public /* synthetic */ e(ListenableFuture listenableFuture) {
        this.f6422a = listenableFuture;
    }

    @Override // R.a, p301t.a
    public ListenableFuture apply(Object obj) {
        int i10 = p000a0.j.f10493d;
        return ((InterfaceC0906l) this.f6422a.get()).b();
    }

    @Override // h0.b.c
    public Object f(h0.b.a aVar) {
        g.a aVar2 = g.f6424a;
        androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
        ListenableFuture listenableFuture = this.f6422a;
        g.e(false, listenableFuture, aVar2, aVar, bVarA);
        return "nonCancellationPropagating[" + listenableFuture + "]";
    }
}
