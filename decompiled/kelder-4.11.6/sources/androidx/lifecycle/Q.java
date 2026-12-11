package androidx.lifecycle;

/* loaded from: classes.dex */
public final class Q implements InterfaceC0693s {

    /* renamed from: S, reason: collision with root package name */
    public final String f6143S;

    /* renamed from: T, reason: collision with root package name */
    public final P f6144T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f6145U;

    public Q(String str, P p6) {
        this.f6143S = str;
        this.f6144T = p6;
    }

    public final void a(AbstractC0691p lifecycle, b1.e registry) {
        kotlin.jvm.internal.l.f(registry, "registry");
        kotlin.jvm.internal.l.f(lifecycle, "lifecycle");
        if (this.f6145U) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f6145U = true;
        lifecycle.a(this);
        registry.c(this.f6143S, this.f6144T.f6142e);
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        if (enumC0689n == EnumC0689n.ON_DESTROY) {
            this.f6145U = false;
            interfaceC0695u.getLifecycle().b(this);
        }
    }
}
