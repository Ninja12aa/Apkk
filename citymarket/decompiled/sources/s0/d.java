package s0;

import aa.g;
import aa.k;
import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.savedstate.Recreator;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final a f33611d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final e f33612a;

    /* renamed from: b, reason: collision with root package name */
    private final c f33613b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f33614c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final d a(e eVar) {
            k.f(eVar, "owner");
            return new d(eVar, null);
        }
    }

    private d(e eVar) {
        this.f33612a = eVar;
        this.f33613b = new c();
    }

    public static final d a(e eVar) {
        return f33611d.a(eVar);
    }

    public final c b() {
        return this.f33613b;
    }

    public final void c() {
        i lifecycle = this.f33612a.getLifecycle();
        k.e(lifecycle, "owner.lifecycle");
        if (lifecycle.b() != i.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage".toString());
        }
        lifecycle.a(new Recreator(this.f33612a));
        this.f33613b.e(lifecycle);
        this.f33614c = true;
    }

    public final void d(Bundle bundle) {
        if (!this.f33614c) {
            c();
        }
        i lifecycle = this.f33612a.getLifecycle();
        k.e(lifecycle, "owner.lifecycle");
        if (!lifecycle.b().b(i.b.STARTED)) {
            this.f33613b.f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.b()).toString());
    }

    public final void e(Bundle bundle) {
        k.f(bundle, "outBundle");
        this.f33613b.g(bundle);
    }

    public /* synthetic */ d(e eVar, g gVar) {
        this(eVar);
    }
}
