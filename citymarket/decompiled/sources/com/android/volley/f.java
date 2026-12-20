package com.android.volley;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class f implements q {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f6166a;

    class a implements Executor {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Handler f6167a;

        a(Handler handler) {
            this.f6167a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f6167a.post(runnable);
        }
    }

    private static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final n f6169a;

        /* renamed from: b, reason: collision with root package name */
        private final p f6170b;

        /* renamed from: c, reason: collision with root package name */
        private final Runnable f6171c;

        public b(n nVar, p pVar, Runnable runnable) {
            this.f6169a = nVar;
            this.f6170b = pVar;
            this.f6171c = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f6169a.isCanceled()) {
                this.f6169a.finish("canceled-at-delivery");
                return;
            }
            if (this.f6170b.b()) {
                this.f6169a.deliverResponse(this.f6170b.f6204a);
            } else {
                this.f6169a.deliverError(this.f6170b.f6206c);
            }
            if (this.f6170b.f6207d) {
                this.f6169a.addMarker("intermediate-response");
            } else {
                this.f6169a.finish("done");
            }
            Runnable runnable = this.f6171c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public f(Handler handler) {
        this.f6166a = new a(handler);
    }

    @Override // com.android.volley.q
    public void a(n nVar, p pVar) {
        b(nVar, pVar, null);
    }

    @Override // com.android.volley.q
    public void b(n nVar, p pVar, Runnable runnable) {
        nVar.markDelivered();
        nVar.addMarker("post-response");
        this.f6166a.execute(new b(nVar, pVar, runnable));
    }

    @Override // com.android.volley.q
    public void c(n nVar, u uVar) {
        nVar.addMarker("post-error");
        this.f6166a.execute(new b(nVar, p.a(uVar), null));
    }
}
