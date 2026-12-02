package com.google.firebase.messaging;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.firebase.messaging.WithinAppServiceBinder;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class h extends Service {

    /* renamed from: e, reason: collision with root package name */
    private Binder f11059e;

    /* renamed from: g, reason: collision with root package name */
    private int f11061g;

    /* renamed from: b, reason: collision with root package name */
    final ExecutorService f11058b = o.b();

    /* renamed from: f, reason: collision with root package name */
    private final Object f11060f = new Object();

    /* renamed from: h, reason: collision with root package name */
    private int f11062h = 0;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements WithinAppServiceBinder.IntentHandler {
        a() {
        }

        @Override // com.google.firebase.messaging.WithinAppServiceBinder.IntentHandler
        public com.google.android.gms.tasks.c a(Intent intent) {
            return h.this.h(intent);
        }
    }

    private void b(Intent intent) {
        if (intent != null) {
            b1.b(intent);
        }
        synchronized (this.f11060f) {
            try {
                int i6 = this.f11062h - 1;
                this.f11062h = i6;
                if (i6 == 0) {
                    i(this.f11061g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.google.android.gms.tasks.c h(final Intent intent) {
        if (e(intent)) {
            return com.google.android.gms.tasks.f.e(null);
        }
        final com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        this.f11058b.execute(new Runnable() { // from class: com.google.firebase.messaging.f
            @Override // java.lang.Runnable
            public final void run() {
                h.this.g(intent, dVar);
            }
        });
        return dVar.a();
    }

    protected abstract Intent c(Intent intent);

    public abstract void d(Intent intent);

    public boolean e(Intent intent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void f(Intent intent, com.google.android.gms.tasks.c cVar) {
        b(intent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void g(Intent intent, com.google.android.gms.tasks.d dVar) {
        try {
            d(intent);
        } finally {
            dVar.c(null);
        }
    }

    boolean i(int i6) {
        return stopSelfResult(i6);
    }

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (this.f11059e == null) {
                this.f11059e = new WithinAppServiceBinder(new a());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11059e;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f11058b.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(final Intent intent, int i6, int i7) {
        synchronized (this.f11060f) {
            this.f11061g = i7;
            this.f11062h++;
        }
        Intent c7 = c(intent);
        if (c7 == null) {
            b(intent);
            return 2;
        }
        com.google.android.gms.tasks.c h6 = h(c7);
        if (h6.m()) {
            b(intent);
            return 2;
        }
        h6.c(new Executor() { // from class: com.google.firebase.messaging.g
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new OnCompleteListener() { // from class: com.google.firebase.messaging.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void a(com.google.android.gms.tasks.c cVar) {
                h.this.f(intent, cVar);
            }
        });
        return 3;
    }
}
