package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.annotation.NonNull;
import androidx.lifecycle.C1495s;
import androidx.lifecycle.InterfaceC1485h;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.U;
import androidx.lifecycle.V;
import androidx.lifecycle.W;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: classes.dex */
public class J implements InterfaceC1485h, p255q1.e, W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentCallbacksC1470g f14949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f14950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f14951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U.c f14952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1495s f14953e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p255q1.d f14954f = null;

    public J(@NonNull ComponentCallbacksC1470g componentCallbacksC1470g, @NonNull V v10, @NonNull Runnable runnable) {
        this.f14949a = componentCallbacksC1470g;
        this.f14950b = v10;
        this.f14951c = runnable;
    }

    public final void a(@NonNull Lifecycle.Event event) {
        this.f14953e.f(event);
    }

    public final void b() {
        if (this.f14953e == null) {
            this.f14953e = new C1495s(this);
            p255q1.d.f34877c.getClass();
            p255q1.d dVarA = q1.d.a.a(this);
            this.f14954f = dVarA;
            dVarA.f34878a.a();
            this.f14951c.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC1485h
    @NonNull
    public final p049d1.a getDefaultViewModelCreationExtras() {
        Application application;
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f14949a;
        Context applicationContext = componentCallbacksC1470g.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        p049d1.b bVar = new p049d1.b();
        if (application != null) {
            bVar.b(U.a.f15286f, application);
        }
        bVar.b(androidx.lifecycle.J.f15249a, componentCallbacksC1470g);
        bVar.b(androidx.lifecycle.J.f15250b, this);
        if (componentCallbacksC1470g.getArguments() != null) {
            bVar.b(androidx.lifecycle.J.f15251c, componentCallbacksC1470g.getArguments());
        }
        return bVar;
    }

    @Override // androidx.lifecycle.InterfaceC1485h
    @NonNull
    public final U.c getDefaultViewModelProviderFactory() {
        Application application;
        ComponentCallbacksC1470g componentCallbacksC1470g = this.f14949a;
        U.c defaultViewModelProviderFactory = componentCallbacksC1470g.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(componentCallbacksC1470g.mDefaultFactory)) {
            this.f14952d = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f14952d == null) {
            Context applicationContext = componentCallbacksC1470g.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f14952d = new androidx.lifecycle.M(application, componentCallbacksC1470g, componentCallbacksC1470g.getArguments());
        }
        return this.f14952d;
    }

    @Override // androidx.lifecycle.InterfaceC1494q
    @NonNull
    public final Lifecycle getLifecycle() {
        b();
        return this.f14953e;
    }

    @Override // p255q1.e
    @NonNull
    public final p255q1.c getSavedStateRegistry() {
        b();
        return this.f14954f.f34879b;
    }

    @Override // androidx.lifecycle.W
    @NonNull
    public final V getViewModelStore() {
        b();
        return this.f14950b;
    }
}
