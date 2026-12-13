package androidx.lifecycle;

import java.io.Closeable;

/* loaded from: classes.dex */
public final class N implements r, Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final String f9068a;

    /* renamed from: b, reason: collision with root package name */
    public final M f9069b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9070c;

    public N(String str, M m) {
        this.f9068a = str;
        this.f9069b = m;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // androidx.lifecycle.r
    public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        if (enumC0402m == EnumC0402m.ON_DESTROY) {
            this.f9070c = false;
            interfaceC0408t.k().b(this);
        }
    }

    public final void h(O1.e registry, AbstractC0404o lifecycle) {
        kotlin.jvm.internal.k.f(registry, "registry");
        kotlin.jvm.internal.k.f(lifecycle, "lifecycle");
        if (this.f9070c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f9070c = true;
        lifecycle.a(this);
        registry.g(this.f9068a, this.f9069b.f9067e);
    }
}
