package androidx.lifecycle;

/* renamed from: androidx.lifecycle.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0409u {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0403n f9111a;

    /* renamed from: b, reason: collision with root package name */
    public r f9112b;

    public final void a(InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m) {
        EnumC0403n a2 = enumC0402m.a();
        EnumC0403n state1 = this.f9111a;
        kotlin.jvm.internal.k.f(state1, "state1");
        if (a2.compareTo(state1) < 0) {
            state1 = a2;
        }
        this.f9111a = state1;
        this.f9112b.d(interfaceC0408t, enumC0402m);
        this.f9111a = a2;
    }
}
