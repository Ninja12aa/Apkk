package com.bumptech.glide.manager;

import a1.k;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.e;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class LifecycleLifecycle implements Lifecycle, LifecycleObserver {

    /* renamed from: b, reason: collision with root package name */
    private final Set f6636b = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    private final androidx.lifecycle.e f6637e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LifecycleLifecycle(androidx.lifecycle.e eVar) {
        this.f6637e = eVar;
        eVar.a(this);
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void e(LifecycleListener lifecycleListener) {
        this.f6636b.add(lifecycleListener);
        if (this.f6637e.b() == e.b.DESTROYED) {
            lifecycleListener.onDestroy();
        } else if (this.f6637e.b().b(e.b.STARTED)) {
            lifecycleListener.b();
        } else {
            lifecycleListener.f();
        }
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void f(LifecycleListener lifecycleListener) {
        this.f6636b.remove(lifecycleListener);
    }

    @OnLifecycleEvent(e.a.ON_DESTROY)
    public void onDestroy(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = k.j(this.f6636b).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).onDestroy();
        }
        lifecycleOwner.getLifecycle().c(this);
    }

    @OnLifecycleEvent(e.a.ON_START)
    public void onStart(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = k.j(this.f6636b).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).b();
        }
    }

    @OnLifecycleEvent(e.a.ON_STOP)
    public void onStop(@NonNull LifecycleOwner lifecycleOwner) {
        Iterator it = k.j(this.f6636b).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).f();
        }
    }
}
