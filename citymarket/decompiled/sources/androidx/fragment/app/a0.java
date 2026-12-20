package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.j0;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;

/* loaded from: classes.dex */
class a0 implements androidx.lifecycle.h, s0.e, n0 {

    /* renamed from: a, reason: collision with root package name */
    private final Fragment f3488a;

    /* renamed from: b, reason: collision with root package name */
    private final m0 f3489b;

    /* renamed from: c, reason: collision with root package name */
    private j0.b f3490c;

    /* renamed from: d, reason: collision with root package name */
    private androidx.lifecycle.p f3491d = null;

    /* renamed from: e, reason: collision with root package name */
    private s0.d f3492e = null;

    a0(Fragment fragment, m0 m0Var) {
        this.f3488a = fragment;
        this.f3489b = m0Var;
    }

    void a(i.a aVar) {
        this.f3491d.h(aVar);
    }

    void b() {
        if (this.f3491d == null) {
            this.f3491d = new androidx.lifecycle.p(this);
            this.f3492e = s0.d.a(this);
        }
    }

    boolean c() {
        return this.f3491d != null;
    }

    void d(Bundle bundle) {
        this.f3492e.d(bundle);
    }

    void e(Bundle bundle) {
        this.f3492e.e(bundle);
    }

    void f(i.b bVar) {
        this.f3491d.n(bVar);
    }

    @Override // androidx.lifecycle.h
    public /* synthetic */ j0.a getDefaultViewModelCreationExtras() {
        return androidx.lifecycle.g.a(this);
    }

    @Override // androidx.lifecycle.h
    public j0.b getDefaultViewModelProviderFactory() {
        Application application;
        j0.b defaultViewModelProviderFactory = this.f3488a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f3488a.mDefaultFactory)) {
            this.f3490c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f3490c == null) {
            Context applicationContext = this.f3488a.requireContext().getApplicationContext();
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
            this.f3490c = new f0(application, this, this.f3488a.getArguments());
        }
        return this.f3490c;
    }

    @Override // androidx.lifecycle.o
    public androidx.lifecycle.i getLifecycle() {
        b();
        return this.f3491d;
    }

    @Override // s0.e
    public s0.c getSavedStateRegistry() {
        b();
        return this.f3492e.b();
    }

    @Override // androidx.lifecycle.n0
    public m0 getViewModelStore() {
        b();
        return this.f3489b;
    }
}
