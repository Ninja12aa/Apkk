package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.e;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.util.Iterator;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    /* renamed from: a, reason: collision with root package name */
    public static final LegacySavedStateHandleController f3725a = new LegacySavedStateHandleController();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements SavedStateRegistry.AutoRecreated {
        @Override // androidx.savedstate.SavedStateRegistry.AutoRecreated
        public void a(SavedStateRegistryOwner savedStateRegistryOwner) {
            s5.h.f(savedStateRegistryOwner, "owner");
            if (savedStateRegistryOwner instanceof ViewModelStoreOwner) {
                z viewModelStore = ((ViewModelStoreOwner) savedStateRegistryOwner).getViewModelStore();
                SavedStateRegistry savedStateRegistry = savedStateRegistryOwner.getSavedStateRegistry();
                Iterator it = viewModelStore.c().iterator();
                while (it.hasNext()) {
                    w b7 = viewModelStore.b((String) it.next());
                    s5.h.c(b7);
                    LegacySavedStateHandleController.a(b7, savedStateRegistry, savedStateRegistryOwner.getLifecycle());
                }
                if (!viewModelStore.c().isEmpty()) {
                    savedStateRegistry.i(a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(w wVar, SavedStateRegistry savedStateRegistry, e eVar) {
        s5.h.f(wVar, "viewModel");
        s5.h.f(savedStateRegistry, "registry");
        s5.h.f(eVar, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) wVar.getTag("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController != null && !savedStateHandleController.g()) {
            savedStateHandleController.e(savedStateRegistry, eVar);
            f3725a.c(savedStateRegistry, eVar);
        }
    }

    public static final SavedStateHandleController b(SavedStateRegistry savedStateRegistry, e eVar, String str, Bundle bundle) {
        s5.h.f(savedStateRegistry, "registry");
        s5.h.f(eVar, "lifecycle");
        s5.h.c(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, p.f3818f.a(savedStateRegistry.b(str), bundle));
        savedStateHandleController.e(savedStateRegistry, eVar);
        f3725a.c(savedStateRegistry, eVar);
        return savedStateHandleController;
    }

    private final void c(final SavedStateRegistry savedStateRegistry, final e eVar) {
        e.b b7 = eVar.b();
        if (b7 != e.b.INITIALIZED && !b7.b(e.b.STARTED)) {
            eVar.a(new LifecycleEventObserver() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
                    s5.h.f(lifecycleOwner, "source");
                    s5.h.f(aVar, "event");
                    if (aVar == e.a.ON_START) {
                        e.this.c(this);
                        savedStateRegistry.i(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        } else {
            savedStateRegistry.i(a.class);
        }
    }
}
