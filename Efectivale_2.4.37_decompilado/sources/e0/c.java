package e0;

import android.os.Bundle;
import androidx.lifecycle.e;
import androidx.savedstate.Recreator;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f11691d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final SavedStateRegistryOwner f11692a;

    /* renamed from: b, reason: collision with root package name */
    private final SavedStateRegistry f11693b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f11694c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
        return f11691d.a(savedStateRegistryOwner);
    }

    public final SavedStateRegistry b() {
        return this.f11693b;
    }

    public final void c() {
        e lifecycle = this.f11692a.getLifecycle();
        if (lifecycle.b() == e.b.INITIALIZED) {
            lifecycle.a(new Recreator(this.f11692a));
            this.f11693b.e(lifecycle);
            this.f11694c = true;
            return;
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public final void d(Bundle bundle) {
        if (!this.f11694c) {
            c();
        }
        e lifecycle = this.f11692a.getLifecycle();
        if (!lifecycle.b().b(e.b.STARTED)) {
            this.f11693b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle bundle) {
        h.f(bundle, "outBundle");
        this.f11693b.g(bundle);
    }

    private c(SavedStateRegistryOwner savedStateRegistryOwner) {
        this.f11692a = savedStateRegistryOwner;
        this.f11693b = new SavedStateRegistry();
    }
}
