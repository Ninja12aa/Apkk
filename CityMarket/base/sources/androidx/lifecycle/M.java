package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateViewModelFactory.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0003\u0010\tB%\b\u0017\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0003\u0010\f¨\u0006\r"}, d2 = {"Landroidx/lifecycle/M;", "Landroidx/lifecycle/U$e;", "Landroidx/lifecycle/U$c;", "<init>", "()V", "Landroid/app/Application;", "application", "Lq1/e;", "owner", "(Landroid/app/Application;Lq1/e;)V", "Landroid/os/Bundle;", "defaultArgs", "(Landroid/app/Application;Lq1/e;Landroid/os/Bundle;)V", "lifecycle-viewmodel-savedstate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class M extends U.e implements U.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Application f15260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final U.a f15261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Bundle f15262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Lifecycle f15263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final p255q1.c f15264e;

    public M() {
        this.f15261b = new U.a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public M(@Nullable Application application, @NotNull p255q1.e owner) {
        this(application, owner, null);
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @SuppressLint({"LambdaLast"})
    public M(@Nullable Application application, @NotNull p255q1.e owner, @Nullable Bundle bundle) {
        U.a aVar;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f15264e = owner.getSavedStateRegistry();
        this.f15263d = owner.getLifecycle();
        this.f15262c = bundle;
        this.f15260a = application;
        if (application != null) {
            U.a.f15284d.getClass();
            Intrinsics.checkNotNullParameter(application, "application");
            if (U.a.f15285e == null) {
                U.a.f15285e = new U.a(application);
            }
            aVar = U.a.f15285e;
            Intrinsics.c(aVar);
        } else {
            aVar = new U.a();
        }
        this.f15261b = aVar;
    }

    @Override // androidx.lifecycle.U.c
    @NotNull
    public final <T extends Q> T a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) e(modelClass, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.U.c
    @NotNull
    public final Q b(@NotNull Class modelClass, @NotNull p049d1.b extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.a(U.f15282c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.a(J.f15249a) == null || extras.a(J.f15250b) == null) {
            if (this.f15263d != null) {
                return e(modelClass, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.a(U.a.f15286f);
        boolean zIsAssignableFrom = C1478a.class.isAssignableFrom(modelClass);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? N.a(N.f15266b, modelClass) : N.a(N.f15265a, modelClass);
        if (constructorA == null) {
            return this.f15261b.b(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? N.b(modelClass, constructorA, J.a(extras)) : N.b(modelClass, constructorA, application, J.a(extras));
    }

    @Override // androidx.lifecycle.U.c
    @NotNull
    public final Q c(@NotNull p174kotlin.reflect.c modelClass, @NotNull p049d1.b extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return b(p188ld.a.b(modelClass), extras);
    }

    @Override // androidx.lifecycle.U.e
    public final void d(@NotNull Q viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Lifecycle lifecycle = this.f15263d;
        if (lifecycle != null) {
            p255q1.c cVar = this.f15264e;
            Intrinsics.c(cVar);
            C1486i.a(viewModel, cVar, lifecycle);
        }
    }

    @NotNull
    public final Q e(@NotNull Class modelClass, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Lifecycle lifecycle = this.f15263d;
        if (lifecycle == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = C1478a.class.isAssignableFrom(modelClass);
        Application application = this.f15260a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? N.a(N.f15266b, modelClass) : N.a(N.f15265a, modelClass);
        if (constructorA == null) {
            if (application != null) {
                return this.f15261b.a(modelClass);
            }
            U.d.f15289a.getClass();
            if (U.d.f15290b == null) {
                U.d.f15290b = new U.d();
            }
            U.d dVar = U.d.f15290b;
            Intrinsics.c(dVar);
            return dVar.a(modelClass);
        }
        p255q1.c registry = this.f15264e;
        Intrinsics.c(registry);
        C1486i c1486i = C1486i.f15304a;
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Bundle bundleA = registry.a(key);
        G.a aVar = G.f15243b;
        Bundle bundle = this.f15262c;
        aVar.getClass();
        I closeable = new I(key, G.a.a(bundleA, bundle));
        closeable.a(lifecycle, registry);
        C1486i.f15304a.getClass();
        C1486i.b(lifecycle, registry);
        G g10 = closeable.f15247b;
        Q qB = (!zIsAssignableFrom || application == null) ? N.b(modelClass, constructorA, g10) : N.b(modelClass, constructorA, application, g10);
        qB.getClass();
        Intrinsics.checkNotNullParameter("androidx.lifecycle.savedstate.vm.tag", Constants.KEY);
        Intrinsics.checkNotNullParameter(closeable, "closeable");
        p065e1.e eVar = qB.f15274a;
        if (eVar != null) {
            eVar.a("androidx.lifecycle.savedstate.vm.tag", closeable);
        }
        return qB;
    }
}
