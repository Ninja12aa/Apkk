package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import s0.c;

/* loaded from: classes.dex */
public final class LegacySavedStateHandleController {

    /* renamed from: a, reason: collision with root package name */
    public static final LegacySavedStateHandleController f3820a = new LegacySavedStateHandleController();

    public static final class a implements c.a {
        @Override // s0.c.a
        public void a(s0.e eVar) {
            aa.k.f(eVar, "owner");
            if (!(eVar instanceof n0)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
            }
            m0 viewModelStore = ((n0) eVar).getViewModelStore();
            s0.c savedStateRegistry = eVar.getSavedStateRegistry();
            Iterator it = viewModelStore.c().iterator();
            while (it.hasNext()) {
                i0 b10 = viewModelStore.b((String) it.next());
                aa.k.c(b10);
                LegacySavedStateHandleController.a(b10, savedStateRegistry, eVar.getLifecycle());
            }
            if (!viewModelStore.c().isEmpty()) {
                savedStateRegistry.i(a.class);
            }
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void a(i0 i0Var, s0.c cVar, i iVar) {
        aa.k.f(i0Var, "viewModel");
        aa.k.f(cVar, "registry");
        aa.k.f(iVar, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) i0Var.getTag("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.j()) {
            return;
        }
        savedStateHandleController.h(cVar, iVar);
        f3820a.c(cVar, iVar);
    }

    public static final SavedStateHandleController b(s0.c cVar, i iVar, String str, Bundle bundle) {
        aa.k.f(cVar, "registry");
        aa.k.f(iVar, "lifecycle");
        aa.k.c(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, b0.f3875f.a(cVar.b(str), bundle));
        savedStateHandleController.h(cVar, iVar);
        f3820a.c(cVar, iVar);
        return savedStateHandleController;
    }

    private final void c(final s0.c cVar, final i iVar) {
        i.b b10 = iVar.b();
        if (b10 == i.b.INITIALIZED || b10.b(i.b.STARTED)) {
            cVar.i(a.class);
        } else {
            iVar.a(new m() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.m
                public void c(o oVar, i.a aVar) {
                    aa.k.f(oVar, "source");
                    aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
                    if (aVar == i.a.ON_START) {
                        i.this.c(this);
                        cVar.i(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        }
    }
}
