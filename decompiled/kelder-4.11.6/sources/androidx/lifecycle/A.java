package androidx.lifecycle;

/* loaded from: classes.dex */
public final class A extends B implements InterfaceC0693s {

    /* renamed from: W, reason: collision with root package name */
    public final InterfaceC0695u f6114W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ C f6115X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C c6, InterfaceC0695u interfaceC0695u, F f6) {
        super(c6, f6);
        this.f6115X = c6;
        this.f6114W = interfaceC0695u;
    }

    @Override // androidx.lifecycle.B
    public final void b() {
        this.f6114W.getLifecycle().b(this);
    }

    @Override // androidx.lifecycle.InterfaceC0693s
    public final void c(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        InterfaceC0695u interfaceC0695u2 = this.f6114W;
        EnumC0690o enumC0690o = ((C0697w) interfaceC0695u2.getLifecycle()).f6195c;
        if (enumC0690o == EnumC0690o.f6184S) {
            this.f6115X.removeObserver(this.f6116S);
            return;
        }
        EnumC0690o enumC0690o2 = null;
        while (enumC0690o2 != enumC0690o) {
            a(e());
            enumC0690o2 = enumC0690o;
            enumC0690o = ((C0697w) interfaceC0695u2.getLifecycle()).f6195c;
        }
    }

    @Override // androidx.lifecycle.B
    public final boolean d(InterfaceC0695u interfaceC0695u) {
        return this.f6114W == interfaceC0695u;
    }

    @Override // androidx.lifecycle.B
    public final boolean e() {
        return ((C0697w) this.f6114W.getLifecycle()).f6195c.compareTo(EnumC0690o.f6187V) >= 0;
    }
}
