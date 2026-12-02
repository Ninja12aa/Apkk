package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.lang.reflect.Constructor;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t extends ViewModelProvider.c implements ViewModelProvider.Factory {

    /* renamed from: a, reason: collision with root package name */
    private Application f3835a;

    /* renamed from: b, reason: collision with root package name */
    private final ViewModelProvider.Factory f3836b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f3837c;

    /* renamed from: d, reason: collision with root package name */
    private e f3838d;

    /* renamed from: e, reason: collision with root package name */
    private SavedStateRegistry f3839e;

    public t(Application application, SavedStateRegistryOwner savedStateRegistryOwner, Bundle bundle) {
        ViewModelProvider.a aVar;
        s5.h.f(savedStateRegistryOwner, "owner");
        this.f3839e = savedStateRegistryOwner.getSavedStateRegistry();
        this.f3838d = savedStateRegistryOwner.getLifecycle();
        this.f3837c = bundle;
        this.f3835a = application;
        if (application != null) {
            aVar = ViewModelProvider.a.f3761e.b(application);
        } else {
            aVar = new ViewModelProvider.a();
        }
        this.f3836b = aVar;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public w a(Class cls) {
        s5.h.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public w b(Class cls, CreationExtras creationExtras) {
        List list;
        Constructor c7;
        List list2;
        s5.h.f(cls, "modelClass");
        s5.h.f(creationExtras, "extras");
        String str = (String) creationExtras.a(ViewModelProvider.b.f3768c);
        if (str != null) {
            if (creationExtras.a(q.f3825a) != null && creationExtras.a(q.f3826b) != null) {
                Application application = (Application) creationExtras.a(ViewModelProvider.a.f3763g);
                boolean isAssignableFrom = a.class.isAssignableFrom(cls);
                if (!isAssignableFrom || application == null) {
                    list = u.f3841b;
                    c7 = u.c(cls, list);
                } else {
                    list2 = u.f3840a;
                    c7 = u.c(cls, list2);
                }
                if (c7 == null) {
                    return this.f3836b.b(cls, creationExtras);
                }
                if (isAssignableFrom && application != null) {
                    return u.d(cls, c7, application, q.a(creationExtras));
                }
                return u.d(cls, c7, q.a(creationExtras));
            }
            if (this.f3838d != null) {
                return d(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.ViewModelProvider.c
    public void c(w wVar) {
        s5.h.f(wVar, "viewModel");
        if (this.f3838d != null) {
            SavedStateRegistry savedStateRegistry = this.f3839e;
            s5.h.c(savedStateRegistry);
            e eVar = this.f3838d;
            s5.h.c(eVar);
            LegacySavedStateHandleController.a(wVar, savedStateRegistry, eVar);
        }
    }

    public final w d(String str, Class cls) {
        List list;
        Constructor c7;
        w d6;
        Application application;
        List list2;
        s5.h.f(str, "key");
        s5.h.f(cls, "modelClass");
        e eVar = this.f3838d;
        if (eVar != null) {
            boolean isAssignableFrom = a.class.isAssignableFrom(cls);
            if (!isAssignableFrom || this.f3835a == null) {
                list = u.f3841b;
                c7 = u.c(cls, list);
            } else {
                list2 = u.f3840a;
                c7 = u.c(cls, list2);
            }
            if (c7 == null) {
                if (this.f3835a != null) {
                    return this.f3836b.a(cls);
                }
                return ViewModelProvider.b.f3766a.a().a(cls);
            }
            SavedStateRegistry savedStateRegistry = this.f3839e;
            s5.h.c(savedStateRegistry);
            SavedStateHandleController b7 = LegacySavedStateHandleController.b(savedStateRegistry, eVar, str, this.f3837c);
            if (isAssignableFrom && (application = this.f3835a) != null) {
                s5.h.c(application);
                d6 = u.d(cls, c7, application, b7.f());
            } else {
                d6 = u.d(cls, c7, b7.f());
            }
            d6.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", b7);
            return d6;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
