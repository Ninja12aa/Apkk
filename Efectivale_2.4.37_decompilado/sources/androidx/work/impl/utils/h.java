package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h implements Executor {

    /* renamed from: e, reason: collision with root package name */
    private final Executor f5275e;

    /* renamed from: g, reason: collision with root package name */
    private volatile Runnable f5277g;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque f5274b = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private final Object f5276f = new Object();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final h f5278b;

        /* renamed from: e, reason: collision with root package name */
        final Runnable f5279e;

        a(h hVar, Runnable runnable) {
            this.f5278b = hVar;
            this.f5279e = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5279e.run();
            } finally {
                this.f5278b.c();
            }
        }
    }

    public h(Executor executor) {
        this.f5275e = executor;
    }

    public boolean a() {
        boolean z6;
        synchronized (this.f5276f) {
            z6 = !this.f5274b.isEmpty();
        }
        return z6;
    }

    void c() {
        synchronized (this.f5276f) {
            try {
                Runnable runnable = (Runnable) this.f5274b.poll();
                this.f5277g = runnable;
                if (runnable != null) {
                    this.f5275e.execute(this.f5277g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f5276f) {
            try {
                this.f5274b.add(new a(this, runnable));
                if (this.f5277g == null) {
                    c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
