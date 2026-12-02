package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class i implements Executor {

    /* renamed from: b, reason: collision with root package name */
    private final Executor f6807b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final Runnable f6808b;

        a(Runnable runnable) {
            this.f6808b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f6808b.run();
            } catch (Exception e6) {
                f1.a.c("Executor", "Background execution failure.", e6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(Executor executor) {
        this.f6807b = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f6807b.execute(new a(runnable));
    }
}
