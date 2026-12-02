package androidx.lifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0727z extends A implements InterfaceC0720s {

    /* renamed from: X, reason: collision with root package name */
    public final InterfaceC0722u f6065X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ B f6066Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0727z(B b6, InterfaceC0722u interfaceC0722u, E e5) {
        super(b6, e5);
        this.f6066Y = b6;
        this.f6065X = interfaceC0722u;
    }

    @Override // androidx.lifecycle.A
    public final void b() {
        this.f6065X.a().b(this);
    }

    @Override // androidx.lifecycle.A
    public final boolean c(InterfaceC0722u interfaceC0722u) {
        if (this.f6065X == interfaceC0722u) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.A
    public final boolean d() {
        return this.f6065X.a().f6056c.a(EnumC0717o.STARTED);
    }

    @Override // androidx.lifecycle.InterfaceC0720s
    public final void o(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        InterfaceC0722u interfaceC0722u2 = this.f6065X;
        EnumC0717o enumC0717o = interfaceC0722u2.a().f6056c;
        if (enumC0717o == EnumC0717o.DESTROYED) {
            this.f6066Y.j(this.f5975H);
            return;
        }
        EnumC0717o enumC0717o2 = null;
        while (enumC0717o2 != enumC0717o) {
            a(d());
            enumC0717o2 = enumC0717o;
            enumC0717o = interfaceC0722u2.a().f6056c;
        }
    }
}
