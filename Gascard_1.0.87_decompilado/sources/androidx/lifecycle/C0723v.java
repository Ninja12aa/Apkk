package androidx.lifecycle;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0723v {

    /* renamed from: a, reason: collision with root package name */
    public EnumC0717o f6052a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC0720s f6053b;

    public final void a(InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n) {
        EnumC0717o a6 = enumC0716n.a();
        EnumC0717o enumC0717o = this.f6052a;
        G5.i.f("state1", enumC0717o);
        if (a6 != null && a6.compareTo(enumC0717o) < 0) {
            enumC0717o = a6;
        }
        this.f6052a = enumC0717o;
        this.f6053b.o(interfaceC0722u, enumC0716n);
        this.f6052a = a6;
    }
}
