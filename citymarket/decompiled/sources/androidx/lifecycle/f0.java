package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.j0;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public final class f0 extends j0.d implements j0.b {

    /* renamed from: a, reason: collision with root package name */
    private Application f3892a;

    /* renamed from: b, reason: collision with root package name */
    private final j0.b f3893b;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f3894c;

    /* renamed from: d, reason: collision with root package name */
    private i f3895d;

    /* renamed from: e, reason: collision with root package name */
    private s0.c f3896e;

    public f0(Application application, s0.e eVar, Bundle bundle) {
        aa.k.f(eVar, "owner");
        this.f3896e = eVar.getSavedStateRegistry();
        this.f3895d = eVar.getLifecycle();
        this.f3894c = bundle;
        this.f3892a = application;
        this.f3893b = application != null ? j0.a.f3917e.b(application) : new j0.a();
    }

    @Override // androidx.lifecycle.j0.d
    public void a(i0 i0Var) {
        aa.k.f(i0Var, "viewModel");
        if (this.f3895d != null) {
            s0.c cVar = this.f3896e;
            aa.k.c(cVar);
            i iVar = this.f3895d;
            aa.k.c(iVar);
            LegacySavedStateHandleController.a(i0Var, cVar, iVar);
        }
    }

    public final i0 b(String str, Class cls) {
        i0 d10;
        Application application;
        aa.k.f(str, "key");
        aa.k.f(cls, "modelClass");
        i iVar = this.f3895d;
        if (iVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor c10 = g0.c(cls, (!isAssignableFrom || this.f3892a == null) ? g0.f3898b : g0.f3897a);
        if (c10 == null) {
            return this.f3892a != null ? this.f3893b.create(cls) : j0.c.f3922a.a().create(cls);
        }
        s0.c cVar = this.f3896e;
        aa.k.c(cVar);
        SavedStateHandleController b10 = LegacySavedStateHandleController.b(cVar, iVar, str, this.f3894c);
        if (!isAssignableFrom || (application = this.f3892a) == null) {
            d10 = g0.d(cls, c10, b10.i());
        } else {
            aa.k.c(application);
            d10 = g0.d(cls, c10, application, b10.i());
        }
        d10.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", b10);
        return d10;
    }

    @Override // androidx.lifecycle.j0.b
    public i0 create(Class cls) {
        aa.k.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.j0.b
    public i0 create(Class cls, j0.a aVar) {
        aa.k.f(cls, "modelClass");
        aa.k.f(aVar, "extras");
        String str = (String) aVar.a(j0.c.f3924c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (aVar.a(c0.f3882a) == null || aVar.a(c0.f3883b) == null) {
            if (this.f3895d != null) {
                return b(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) aVar.a(j0.a.f3919g);
        boolean isAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor c10 = g0.c(cls, (!isAssignableFrom || application == null) ? g0.f3898b : g0.f3897a);
        return c10 == null ? this.f3893b.create(cls, aVar) : (!isAssignableFrom || application == null) ? g0.d(cls, c10, c0.a(aVar)) : g0.d(cls, c10, application, c0.a(aVar));
    }
}
