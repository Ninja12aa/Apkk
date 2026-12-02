package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.EngineResource;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class ActiveResources {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f6052a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f6053b;

    /* renamed from: c, reason: collision with root package name */
    final Map f6054c;

    /* renamed from: d, reason: collision with root package name */
    private final ReferenceQueue f6055d;

    /* renamed from: e, reason: collision with root package name */
    private EngineResource.ResourceListener f6056e;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f6057f;

    /* renamed from: g, reason: collision with root package name */
    private volatile DequeuedResourceCallback f6058g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface DequeuedResourceCallback {
        void a();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ThreadFactory {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: com.bumptech.glide.load.engine.ActiveResources$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0075a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Runnable f6059b;

            RunnableC0075a(Runnable runnable) {
                this.f6059b = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.f6059b.run();
            }
        }

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC0075a(runnable), "glide-active-resources");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActiveResources.this.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c extends WeakReference {

        /* renamed from: a, reason: collision with root package name */
        final Key f6062a;

        /* renamed from: b, reason: collision with root package name */
        final boolean f6063b;

        /* renamed from: c, reason: collision with root package name */
        Resource f6064c;

        c(Key key, EngineResource engineResource, ReferenceQueue referenceQueue, boolean z6) {
            super(engineResource, referenceQueue);
            Resource resource;
            this.f6062a = (Key) a1.j.e(key);
            if (engineResource.f() && z6) {
                resource = (Resource) a1.j.e(engineResource.e());
            } else {
                resource = null;
            }
            this.f6064c = resource;
            this.f6063b = engineResource.f();
        }

        void a() {
            this.f6064c = null;
            clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActiveResources(boolean z6) {
        this(z6, Executors.newSingleThreadExecutor(new a()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(Key key, EngineResource engineResource) {
        c cVar = (c) this.f6054c.put(key, new c(key, engineResource, this.f6055d, this.f6052a));
        if (cVar != null) {
            cVar.a();
        }
    }

    void b() {
        while (!this.f6057f) {
            try {
                c((c) this.f6055d.remove());
                DequeuedResourceCallback dequeuedResourceCallback = this.f6058g;
                if (dequeuedResourceCallback != null) {
                    dequeuedResourceCallback.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    void c(c cVar) {
        Resource resource;
        synchronized (this) {
            this.f6054c.remove(cVar.f6062a);
            if (cVar.f6063b && (resource = cVar.f6064c) != null) {
                this.f6056e.d(cVar.f6062a, new EngineResource(resource, true, false, cVar.f6062a, this.f6056e));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void d(Key key) {
        c cVar = (c) this.f6054c.remove(key);
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public synchronized EngineResource e(Key key) {
        c cVar = (c) this.f6054c.get(key);
        if (cVar == null) {
            return null;
        }
        EngineResource engineResource = (EngineResource) cVar.get();
        if (engineResource == null) {
            c(cVar);
        }
        return engineResource;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(EngineResource.ResourceListener resourceListener) {
        synchronized (resourceListener) {
            synchronized (this) {
                this.f6056e = resourceListener;
            }
        }
    }

    ActiveResources(boolean z6, Executor executor) {
        this.f6054c = new HashMap();
        this.f6055d = new ReferenceQueue();
        this.f6052a = z6;
        this.f6053b = executor;
        executor.execute(new b());
    }
}
