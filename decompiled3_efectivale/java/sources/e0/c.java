package e0;

import android.os.Bundle;
import androidx.lifecycle.e;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f11688d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final SavedStateRegistryOwner f11689a;

    /* renamed from: b, reason: collision with root package name */
    private final SavedStateRegistry f11690b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f11691c;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(f fVar) {
            this();
        }

        public final c a(SavedStateRegistryOwner savedStateRegistryOwner) {
            h.f(savedStateRegistryOwner, "owner");
            return new c(savedStateRegistryOwner, null);
        }

        private a() {
        }
    }

    public /* synthetic */ c(SavedStateRegistryOwner savedStateRegistryOwner, f fVar) {
        this(savedStateRegistryOwner);
    }

    public static final c a(SavedStateRegistryOwner savedStateRegistryOwner) {
        return f11688d.a(savedStateRegistryOwner);
    }

    public final SavedStateRegistry b() {
        return this.f11690b;
    }

    public final void c() {
        e lifecycle = this.f11689a.getLifecycle();
        if (lifecycle.b() == e.b.INITIALIZED) {
            lifecycle.a(new Recreator(this.f11689a));
            this.f11690b.e(lifecycle);
            this.f11691c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public final void d(Bundle bundle) {
        if (!this.f11691c) {
            c();
        }
        e lifecycle = this.f11689a.getLifecycle();
        if (!lifecycle.b().b(e.b.STARTED)) {
            this.f11690b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle bundle) {
        h.f(bundle, "outBundle");
        this.f11690b.g(bundle);
    }

    private c(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.f11689a = savedStateRegistryOwner;
        this.f11690b = new SavedStateRegistry();
    }
}
