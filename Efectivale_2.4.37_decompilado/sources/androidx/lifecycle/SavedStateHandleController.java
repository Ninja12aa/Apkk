package androidx.lifecycle;

import androidx.lifecycle.e;
import androidx.savedstate.SavedStateRegistry;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class SavedStateHandleController implements LifecycleEventObserver {

    /* renamed from: b, reason: collision with root package name */
    private final String f3754b;

    /* renamed from: e, reason: collision with root package name */
    private final p f3755e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f3756f;

    public SavedStateHandleController(String str, p pVar) {
        s5.h.f(str, "key");
        s5.h.f(pVar, "handle");
        this.f3754b = str;
        this.f3755e = pVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void c(LifecycleOwner lifecycleOwner, e.a aVar) {
        s5.h.f(lifecycleOwner, "source");
        s5.h.f(aVar, "event");
        if (aVar == e.a.ON_DESTROY) {
            this.f3756f = false;
            lifecycleOwner.getLifecycle().c(this);
        }
    }

    public final void e(SavedStateRegistry savedStateRegistry, e eVar) {
        s5.h.f(savedStateRegistry, "registry");
        s5.h.f(eVar, "lifecycle");
        if (!this.f3756f) {
            this.f3756f = true;
            eVar.a(this);
            savedStateRegistry.h(this.f3754b, this.f3755e.c());
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    public final p f() {
        return this.f3755e;
    }

    public final boolean g() {
        return this.f3756f;
    }
}
