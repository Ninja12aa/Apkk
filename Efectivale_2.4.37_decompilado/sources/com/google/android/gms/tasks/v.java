package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class v implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f8993b;

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ w f8994e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(w wVar, c cVar) {
        this.f8994e = wVar;
        this.f8993b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SuccessContinuation successContinuation;
        try {
            successContinuation = this.f8994e.f8996b;
            c a7 = successContinuation.a(this.f8993b.j());
            if (a7 == null) {
                this.f8994e.c(new NullPointerException("Continuation returned null"));
                return;
            }
            w wVar = this.f8994e;
            Executor executor = e.f8954b;
            a7.e(executor, wVar);
            a7.d(executor, this.f8994e);
            a7.a(executor, this.f8994e);
        } catch (b e6) {
            if (e6.getCause() instanceof Exception) {
                this.f8994e.c((Exception) e6.getCause());
            } else {
                this.f8994e.c(e6);
            }
        } catch (CancellationException unused) {
            this.f8994e.b();
        } catch (Exception e7) {
            this.f8994e.c(e7);
        }
    }
}
