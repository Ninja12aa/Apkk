package androidx.lifecycle;

/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0696v {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0690o f6191a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0693s f6192b;

    public final void a(InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n) {
        EnumC0690o a3 = enumC0689n.a();
        EnumC0690o state1 = this.f6191a;
        kotlin.jvm.internal.l.f(state1, "state1");
        if (a3.compareTo(state1) < 0) {
            state1 = a3;
        }
        this.f6191a = state1;
        this.f6192b.c(interfaceC0695u, enumC0689n);
        this.f6191a = a3;
    }
}
