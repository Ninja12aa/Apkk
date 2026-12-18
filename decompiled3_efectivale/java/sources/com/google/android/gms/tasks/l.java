package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class l implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f8969b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ m f8970e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(m mVar, c cVar) {
        this.f8970e = mVar;
        this.f8969b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0Var;
        a0 a0Var2;
        a0 a0Var3;
        Continuation continuation;
        try {
            continuation = this.f8970e.f8972b;
            c cVar = (c) continuation.a(this.f8969b);
            if (cVar == null) {
                this.f8970e.c(new NullPointerException("Continuation returned null"));
                return;
            }
            m mVar = this.f8970e;
            Executor executor = e.f8954b;
            cVar.e(executor, mVar);
            cVar.d(executor, this.f8970e);
            cVar.a(executor, this.f8970e);
        } catch (b e6) {
            if (e6.getCause() instanceof Exception) {
                a0Var3 = this.f8970e.f8973c;
                a0Var3.q((Exception) e6.getCause());
            } else {
                a0Var2 = this.f8970e.f8973c;
                a0Var2.q(e6);
            }
        } catch (Exception e7) {
            a0Var = this.f8970e.f8973c;
            a0Var.q(e7);
        }
    }
}
