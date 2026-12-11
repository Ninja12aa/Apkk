package b1;

import android.os.Bundle;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0690o;
import java.util.Map;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final g f6337a;

    /* renamed from: b, reason: collision with root package name */
    public final e f6338b = new e();

    /* renamed from: c, reason: collision with root package name */
    public boolean f6339c;

    public f(g gVar) {
        this.f6337a = gVar;
    }

    public final void a() {
        g gVar = this.f6337a;
        AbstractC0691p lifecycle = gVar.getLifecycle();
        if (((C0697w) lifecycle).f6195c != EnumC0690o.f6185T) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.a(new b(gVar, 0));
        e eVar = this.f6338b;
        eVar.getClass();
        if (eVar.f6332b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        lifecycle.a(new e.f(2, eVar));
        eVar.f6332b = true;
        this.f6339c = true;
    }

    public final void b(Bundle bundle) {
        if (!this.f6339c) {
            a();
        }
        C0697w c0697w = (C0697w) this.f6337a.getLifecycle();
        if (c0697w.f6195c.compareTo(EnumC0690o.f6187V) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + c0697w.f6195c).toString());
        }
        e eVar = this.f6338b;
        if (!eVar.f6332b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (eVar.f6334d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        eVar.f6333c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f6334d = true;
    }

    public final void c(Bundle bundle) {
        e eVar = this.f6338b;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f6333c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        p.f fVar = eVar.f6331a;
        fVar.getClass();
        p.d dVar = new p.d(fVar);
        fVar.f11469U.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle2.putBundle((String) entry.getKey(), ((d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
