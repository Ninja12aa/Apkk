package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W implements InterfaceC0787b0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0787b0[] f6579a;

    public W(InterfaceC0787b0... interfaceC0787b0Arr) {
        this.f6579a = interfaceC0787b0Arr;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC0787b0
    public final C0803j0 a(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            InterfaceC0787b0 interfaceC0787b0 = this.f6579a[i6];
            if (interfaceC0787b0.b(cls)) {
                return interfaceC0787b0.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC0787b0
    public final boolean b(Class cls) {
        for (int i6 = 0; i6 < 2; i6++) {
            if (this.f6579a[i6].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
