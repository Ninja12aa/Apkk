package androidx.camera.core;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
public final class P extends O {

    /* JADX INFO: compiled from: ImageAnalysisBlockingAnalyzer.java */
    public class a implements R.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1414b0 f13536a;

        public a(P p10, InterfaceC1414b0 interfaceC1414b0) {
            this.f13536a = interfaceC1414b0;
        }

        @Override // R.c
        public final void onFailure(Throwable th) throws Exception {
            this.f13536a.close();
        }

        @Override // R.c
        public final /* bridge */ /* synthetic */ void onSuccess(Void r10) {
        }
    }

    @Override // androidx.camera.core.O
    public final InterfaceC1414b0 a(O.S s10) {
        return s10.f();
    }

    @Override // androidx.camera.core.O
    public final void c() {
    }

    @Override // androidx.camera.core.O
    public final void f(InterfaceC1414b0 interfaceC1414b0) {
        ListenableFuture<Void> listenableFutureB = b(interfaceC1414b0);
        a aVar = new a(this, interfaceC1414b0);
        androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
        R.g.a aVar2 = R.g.f6424a;
        listenableFutureB.c(new R.g.b(listenableFutureB, aVar), bVarA);
    }
}
