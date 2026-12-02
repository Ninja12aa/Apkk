package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Continuation;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10415a;

    /* renamed from: b, reason: collision with root package name */
    private com.google.android.gms.tasks.c f10416b = com.google.android.gms.tasks.f.e(null);

    /* renamed from: c, reason: collision with root package name */
    private final Object f10417c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final ThreadLocal f10418d = new ThreadLocal();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f10418d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Continuation {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f10420a;

        b(Callable callable) {
            this.f10420a = callable;
        }

        @Override // com.google.android.gms.tasks.Continuation
        public Object a(com.google.android.gms.tasks.c cVar) {
            return this.f10420a.call();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Continuation {
        c() {
        }

        @Override // com.google.android.gms.tasks.Continuation
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(com.google.android.gms.tasks.c cVar) {
            return null;
        }
    }

    public h(Executor executor) {
        this.f10415a = executor;
        executor.execute(new a());
    }

    private com.google.android.gms.tasks.c d(com.google.android.gms.tasks.c cVar) {
        return cVar.g(this.f10415a, new c());
    }

    private boolean e() {
        return Boolean.TRUE.equals(this.f10418d.get());
    }

    private Continuation f(Callable callable) {
        return new b(callable);
    }

    public void b() {
        if (e()) {
        } else {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor c() {
        return this.f10415a;
    }

    public com.google.android.gms.tasks.c g(Callable callable) {
        com.google.android.gms.tasks.c g6;
        synchronized (this.f10417c) {
            g6 = this.f10416b.g(this.f10415a, f(callable));
            this.f10416b = d(g6);
        }
        return g6;
    }

    public com.google.android.gms.tasks.c h(Callable callable) {
        com.google.android.gms.tasks.c h6;
        synchronized (this.f10417c) {
            h6 = this.f10416b.h(this.f10415a, f(callable));
            this.f10416b = d(h6);
        }
        return h6;
    }
}
