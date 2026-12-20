package androidx.camera.core;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends O {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Executor f13537v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Object f13538w = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public InterfaceC1414b0 f13539x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public b f13540y;

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    public class a implements R.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f13541a;

        public a(Q q10, b bVar) {
            this.f13541a = bVar;
        }

        @Override // R.c
        public final void onFailure(Throwable th) throws Exception {
            this.f13541a.close();
        }

        @Override // R.c
        public final /* bridge */ /* synthetic */ void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: compiled from: ImageAnalysisNonBlockingAnalyzer.java */
    public static class b extends J {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final WeakReference<Q> f13542d;

        public b(InterfaceC1414b0 interfaceC1414b0, Q q10) {
            super(interfaceC1414b0);
            this.f13542d = new WeakReference<>(q10);
            a(new J.a() { // from class: androidx.camera.core.S
                @Override // androidx.camera.core.J.a
                public final void a(J j10) {
                    Q q11 = this.f13543a.f13542d.get();
                    if (q11 != null) {
                        q11.f13537v.execute(new C6.h(q11, 14));
                    }
                }
            });
        }
    }

    public Q(Executor executor) {
        this.f13537v = executor;
    }

    @Override // androidx.camera.core.O
    public final InterfaceC1414b0 a(O.S s10) {
        return s10.acquireLatestImage();
    }

    @Override // androidx.camera.core.O
    public final void c() {
        synchronized (this.f13538w) {
            try {
                InterfaceC1414b0 interfaceC1414b0 = this.f13539x;
                if (interfaceC1414b0 != null) {
                    interfaceC1414b0.close();
                    this.f13539x = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.O
    public final void f(InterfaceC1414b0 interfaceC1414b0) {
        synchronized (this.f13538w) {
            try {
                if (!this.f13535u) {
                    interfaceC1414b0.close();
                    return;
                }
                if (this.f13540y != null) {
                    if (interfaceC1414b0.p0().getTimestamp() <= this.f13540y.f13485b.p0().getTimestamp()) {
                        interfaceC1414b0.close();
                    } else {
                        InterfaceC1414b0 interfaceC1414b1 = this.f13539x;
                        if (interfaceC1414b1 != null) {
                            interfaceC1414b1.close();
                        }
                        this.f13539x = interfaceC1414b0;
                    }
                    return;
                }
                b bVar = new b(interfaceC1414b0, this);
                this.f13540y = bVar;
                ListenableFuture<Void> listenableFutureB = b(bVar);
                a aVar = new a(this, bVar);
                androidx.camera.core.impl.utils.executor.b bVarA = androidx.camera.core.impl.utils.executor.a.a();
                R.g.a aVar2 = R.g.f6424a;
                listenableFutureB.c(new R.g.b(listenableFutureB, aVar), bVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
