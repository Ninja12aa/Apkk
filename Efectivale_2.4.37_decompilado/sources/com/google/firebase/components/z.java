package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class z implements Provider, Deferred {

    /* renamed from: c, reason: collision with root package name */
    private static final Deferred.DeferredHandler f10359c = new Deferred.DeferredHandler() { // from class: com.google.firebase.components.w
        @Override // com.google.firebase.inject.Deferred.DeferredHandler
        public final void a(Provider provider) {
            z.d(provider);
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private static final Provider f10360d = new Provider() { // from class: com.google.firebase.components.x
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return z.b();
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private Deferred.DeferredHandler f10361a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Provider f10362b;

    private z(Deferred.DeferredHandler deferredHandler, Provider provider) {
        this.f10361a = deferredHandler;
        this.f10362b = provider;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(Deferred.DeferredHandler deferredHandler, Deferred.DeferredHandler deferredHandler2, Provider provider) {
        deferredHandler.a(provider);
        deferredHandler2.a(provider);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z e() {
        return new z(f10359c, f10360d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static z f(Provider provider) {
        return new z(null, provider);
    }

    @Override // com.google.firebase.inject.Deferred
    public void a(final Deferred.DeferredHandler deferredHandler) {
        Provider provider;
        Provider provider2;
        Provider provider3 = this.f10362b;
        Provider provider4 = f10360d;
        if (provider3 != provider4) {
            deferredHandler.a(provider3);
            return;
        }
        synchronized (this) {
            provider = this.f10362b;
            if (provider != provider4) {
                provider2 = provider;
            } else {
                final Deferred.DeferredHandler deferredHandler2 = this.f10361a;
                this.f10361a = new Deferred.DeferredHandler() { // from class: com.google.firebase.components.y
                    @Override // com.google.firebase.inject.Deferred.DeferredHandler
                    public final void a(Provider provider5) {
                        z.c(Deferred.DeferredHandler.this, deferredHandler, provider5);
                    }
                };
                provider2 = null;
            }
        }
        if (provider2 != null) {
            deferredHandler.a(provider);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(Provider provider) {
        Deferred.DeferredHandler deferredHandler;
        if (this.f10362b == f10360d) {
            synchronized (this) {
                deferredHandler = this.f10361a;
                this.f10361a = null;
                this.f10362b = provider;
            }
            deferredHandler.a(provider);
            return;
        }
        throw new IllegalStateException("provide() can be called only once.");
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        return this.f10362b.get();
    }

    public static /* synthetic */ void d(Provider provider) {
    }
}
