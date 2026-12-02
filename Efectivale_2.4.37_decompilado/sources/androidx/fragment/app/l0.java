package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.e;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l0 implements HasDefaultViewModelProviderFactory, SavedStateRegistryOwner, ViewModelStoreOwner {

    /* renamed from: b, reason: collision with root package name */
    private final Fragment f3636b;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.lifecycle.z f3637e;

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f3638f;

    /* renamed from: g, reason: collision with root package name */
    private ViewModelProvider.Factory f3639g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.lifecycle.h f3640h = null;

    /* renamed from: i, reason: collision with root package name */
    private e0.c f3641i = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0(Fragment fragment, androidx.lifecycle.z zVar, Runnable runnable) {
        this.f3636b = fragment;
        this.f3637e = zVar;
        this.f3638f = runnable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(e.a aVar) {
        this.f3640h.h(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        if (this.f3640h == null) {
            this.f3640h = new androidx.lifecycle.h(this);
            e0.c a7 = e0.c.a(this);
            this.f3641i = a7;
            a7.c();
            this.f3638f.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        if (this.f3640h != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Bundle bundle) {
        this.f3641i.d(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Bundle bundle) {
        this.f3641i.e(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(e.b bVar) {
        this.f3640h.n(bVar);
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public CreationExtras getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f3636b.requireContext().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        androidx.lifecycle.viewmodel.a aVar = new androidx.lifecycle.viewmodel.a();
        if (application != null) {
            aVar.c(ViewModelProvider.a.f3763g, application);
        }
        aVar.c(androidx.lifecycle.q.f3825a, this.f3636b);
        aVar.c(androidx.lifecycle.q.f3826b, this);
        if (this.f3636b.getArguments() != null) {
            aVar.c(androidx.lifecycle.q.f3827c, this.f3636b.getArguments());
        }
        return aVar;
    }

    @Override // androidx.lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        Application application;
        ViewModelProvider.Factory defaultViewModelProviderFactory = this.f3636b.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f3636b.mDefaultFactory)) {
            this.f3639g = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f3639g == null) {
            Context applicationContext = this.f3636b.requireContext().getApplicationContext();
            while (true) {
                if (applicationContext instanceof ContextWrapper) {
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    }
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                } else {
                    application = null;
                    break;
                }
            }
            Fragment fragment = this.f3636b;
            this.f3639g = new androidx.lifecycle.t(application, fragment, fragment.getArguments());
        }
        return this.f3639g;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public androidx.lifecycle.e getLifecycle() {
        b();
        return this.f3640h;
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public SavedStateRegistry getSavedStateRegistry() {
        b();
        return this.f3641i.b();
    }

    @Override // androidx.lifecycle.ViewModelStoreOwner
    public androidx.lifecycle.z getViewModelStore() {
        b();
        return this.f3637e;
    }
}
