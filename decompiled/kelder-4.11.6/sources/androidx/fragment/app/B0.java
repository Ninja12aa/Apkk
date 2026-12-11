package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.C0697w;
import androidx.lifecycle.EnumC0689n;
import androidx.lifecycle.InterfaceC0685j;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class B0 implements InterfaceC0685j, b1.g, androidx.lifecycle.e0 {

    /* renamed from: S, reason: collision with root package name */
    public final H f5814S;

    /* renamed from: T, reason: collision with root package name */
    public final androidx.lifecycle.d0 f5815T;

    /* renamed from: U, reason: collision with root package name */
    public final RunnableC0672w f5816U;

    /* renamed from: V, reason: collision with root package name */
    public C0697w f5817V = null;

    /* renamed from: W, reason: collision with root package name */
    public b1.f f5818W = null;

    public B0(H h6, androidx.lifecycle.d0 d0Var, RunnableC0672w runnableC0672w) {
        this.f5814S = h6;
        this.f5815T = d0Var;
        this.f5816U = runnableC0672w;
    }

    public final void a(EnumC0689n enumC0689n) {
        this.f5817V.e(enumC0689n);
    }

    public final void b() {
        if (this.f5817V == null) {
            this.f5817V = new C0697w(this);
            b1.f fVar = new b1.f(this);
            this.f5818W = fVar;
            fVar.a();
            this.f5816U.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC0685j
    public final P0.b getDefaultViewModelCreationExtras() {
        Application application;
        H h6 = this.f5814S;
        Context applicationContext = h6.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        P0.c cVar = new P0.c(0);
        LinkedHashMap linkedHashMap = cVar.f2839a;
        if (application != null) {
            linkedHashMap.put(androidx.lifecycle.Z.f6164a, application);
        }
        linkedHashMap.put(androidx.lifecycle.T.f6146a, h6);
        linkedHashMap.put(androidx.lifecycle.T.f6147b, this);
        if (h6.getArguments() != null) {
            linkedHashMap.put(androidx.lifecycle.T.f6148c, h6.getArguments());
        }
        return cVar;
    }

    @Override // androidx.lifecycle.InterfaceC0695u
    public final AbstractC0691p getLifecycle() {
        b();
        return this.f5817V;
    }

    @Override // b1.g
    public final b1.e getSavedStateRegistry() {
        b();
        return this.f5818W.f6338b;
    }

    @Override // androidx.lifecycle.e0
    public final androidx.lifecycle.d0 getViewModelStore() {
        b();
        return this.f5815T;
    }
}
