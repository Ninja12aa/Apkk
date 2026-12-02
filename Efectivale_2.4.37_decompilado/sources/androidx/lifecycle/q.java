package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.e;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final CreationExtras.Key f3825a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final CreationExtras.Key f3826b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final CreationExtras.Key f3827c = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements CreationExtras.Key {
        a() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b implements CreationExtras.Key {
        b() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c implements CreationExtras.Key {
        c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d extends s5.i implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final d f3828b = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final s invoke(CreationExtras creationExtras) {
            s5.h.f(creationExtras, "$this$initializer");
            return new s();
        }
    }

    public static final p a(CreationExtras creationExtras) {
        s5.h.f(creationExtras, "<this>");
        SavedStateRegistryOwner savedStateRegistryOwner = (SavedStateRegistryOwner) creationExtras.a(f3825a);
        if (savedStateRegistryOwner != null) {
            ViewModelStoreOwner viewModelStoreOwner = (ViewModelStoreOwner) creationExtras.a(f3826b);
            if (viewModelStoreOwner != null) {
                Bundle bundle = (Bundle) creationExtras.a(f3827c);
                String str = (String) creationExtras.a(ViewModelProvider.b.f3768c);
                if (str != null) {
                    return b(savedStateRegistryOwner, viewModelStoreOwner, str, bundle);
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    private static final p b(SavedStateRegistryOwner savedStateRegistryOwner, ViewModelStoreOwner viewModelStoreOwner, String str, Bundle bundle) {
        r d6 = d(savedStateRegistryOwner);
        s e6 = e(viewModelStoreOwner);
        p pVar = (p) e6.d().get(str);
        if (pVar == null) {
            p a7 = p.f3818f.a(d6.b(str), bundle);
            e6.d().put(str, a7);
            return a7;
        }
        return pVar;
    }

    public static final void c(SavedStateRegistryOwner savedStateRegistryOwner) {
        s5.h.f(savedStateRegistryOwner, "<this>");
        e.b b7 = savedStateRegistryOwner.getLifecycle().b();
        if (b7 != e.b.INITIALIZED && b7 != e.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (savedStateRegistryOwner.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            r rVar = new r(savedStateRegistryOwner.getSavedStateRegistry(), (ViewModelStoreOwner) savedStateRegistryOwner);
            savedStateRegistryOwner.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", rVar);
            savedStateRegistryOwner.getLifecycle().a(new SavedStateHandleAttacher(rVar));
        }
    }

    public static final r d(SavedStateRegistryOwner savedStateRegistryOwner) {
        r rVar;
        s5.h.f(savedStateRegistryOwner, "<this>");
        SavedStateRegistry.SavedStateProvider c7 = savedStateRegistryOwner.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        if (c7 instanceof r) {
            rVar = (r) c7;
        } else {
            rVar = null;
        }
        if (rVar != null) {
            return rVar;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final s e(ViewModelStoreOwner viewModelStoreOwner) {
        s5.h.f(viewModelStoreOwner, "<this>");
        z.b bVar = new z.b();
        bVar.a(s5.q.a(s.class), d.f3828b);
        return (s) new ViewModelProvider(viewModelStoreOwner, bVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", s.class);
    }
}
