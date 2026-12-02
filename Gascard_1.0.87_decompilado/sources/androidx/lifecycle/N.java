package androidx.lifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N implements InterfaceC0720s {

    /* renamed from: H, reason: collision with root package name */
    public final String f6002H;

    /* renamed from: L, reason: collision with root package name */
    public final M f6003L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f6004M;

    public N(String str, M m6) {
        this.f6002H = str;
        this.f6003L = m6;
    }

    public final void a(M0.e eVar, AbstractC0718p abstractC0718p) {
        G5.i.f("registry", eVar);
        G5.i.f("lifecycle", abstractC0718p);
        if (!this.f6004M) {
            this.f6004M = true;
            abstractC0718p.a(this);
            eVar.c(this.f6002H, this.f6003L.f6001e);
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    @Override // androidx.lifecycle.InterfaceC0720s
    public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        if (enumC0716n == EnumC0716n.ON_DESTROY) {
            this.f6004M = false;
            interfaceC0722u.a().b(this);
        }
    }
}
