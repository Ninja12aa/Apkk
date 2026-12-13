package androidx.lifecycle;

/* renamed from: androidx.lifecycle.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0413y extends AbstractC0414z implements r {

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0408t f9124e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ A f9125f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0413y(A a2, InterfaceC0408t interfaceC0408t, C c3) {
        super(a2, c3);
        this.f9125f = a2;
        this.f9124e = interfaceC0408t;
    }

    @Override // androidx.lifecycle.r
    public final void d(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        InterfaceC0408t interfaceC0408t2 = this.f9124e;
        EnumC0403n enumC0403n = interfaceC0408t2.k().f9115c;
        if (enumC0403n == EnumC0403n.f9104a) {
            this.f9125f.i(this.f9126a);
            return;
        }
        EnumC0403n enumC0403n2 = null;
        while (enumC0403n2 != enumC0403n) {
            h(k());
            enumC0403n2 = enumC0403n;
            enumC0403n = interfaceC0408t2.k().f9115c;
        }
    }

    @Override // androidx.lifecycle.AbstractC0414z
    public final void i() {
        this.f9124e.k().b(this);
    }

    @Override // androidx.lifecycle.AbstractC0414z
    public final boolean j(InterfaceC0408t interfaceC0408t) {
        return this.f9124e == interfaceC0408t;
    }

    @Override // androidx.lifecycle.AbstractC0414z
    public final boolean k() {
        return this.f9124e.k().f9115c.compareTo(EnumC0403n.f9107d) >= 0;
    }
}
