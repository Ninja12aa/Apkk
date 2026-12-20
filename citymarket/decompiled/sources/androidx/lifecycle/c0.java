package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.lifecycle.j0;
import j0.a;
import s0.c;

/* loaded from: classes.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a.b f3882a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final a.b f3883b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final a.b f3884c = new a();

    public static final class a implements a.b {
        a() {
        }
    }

    public static final class b implements a.b {
        b() {
        }
    }

    public static final class c implements a.b {
        c() {
        }
    }

    static final class d extends aa.l implements z9.l {

        /* renamed from: b, reason: collision with root package name */
        public static final d f3885b = new d();

        d() {
            super(1);
        }

        @Override // z9.l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final e0 j(j0.a aVar) {
            aa.k.f(aVar, "$this$initializer");
            return new e0();
        }
    }

    public static final b0 a(j0.a aVar) {
        aa.k.f(aVar, "<this>");
        s0.e eVar = (s0.e) aVar.a(f3882a);
        if (eVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        n0 n0Var = (n0) aVar.a(f3883b);
        if (n0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f3884c);
        String str = (String) aVar.a(j0.c.f3924c);
        if (str != null) {
            return b(eVar, n0Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final b0 b(s0.e eVar, n0 n0Var, String str, Bundle bundle) {
        d0 d10 = d(eVar);
        e0 e10 = e(n0Var);
        b0 b0Var = (b0) e10.b().get(str);
        if (b0Var != null) {
            return b0Var;
        }
        b0 a10 = b0.f3875f.a(d10.b(str), bundle);
        e10.b().put(str, a10);
        return a10;
    }

    public static final void c(s0.e eVar) {
        aa.k.f(eVar, "<this>");
        i.b b10 = eVar.getLifecycle().b();
        if (b10 != i.b.INITIALIZED && b10 != i.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (eVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            d0 d0Var = new d0(eVar.getSavedStateRegistry(), (n0) eVar);
            eVar.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", d0Var);
            eVar.getLifecycle().a(new SavedStateHandleAttacher(d0Var));
        }
    }

    public static final d0 d(s0.e eVar) {
        aa.k.f(eVar, "<this>");
        c.InterfaceC0285c c10 = eVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        d0 d0Var = c10 instanceof d0 ? (d0) c10 : null;
        if (d0Var != null) {
            return d0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final e0 e(n0 n0Var) {
        aa.k.f(n0Var, "<this>");
        j0.c cVar = new j0.c();
        cVar.a(aa.v.b(e0.class), d.f3885b);
        return (e0) new j0(n0Var, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", e0.class);
    }
}
