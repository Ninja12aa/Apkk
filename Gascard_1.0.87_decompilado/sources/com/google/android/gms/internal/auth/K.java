package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K implements InterfaceC0787b0 {

    /* renamed from: b, reason: collision with root package name */
    public static final K f6571b = new K(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6572a;

    public /* synthetic */ K(int i6) {
        this.f6572a = i6;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC0787b0
    public final C0803j0 a(Class cls) {
        switch (this.f6572a) {
            case 0:
                if (L.class.isAssignableFrom(cls)) {
                    try {
                        return (C0803j0) L.a(cls.asSubclass(L.class)).h(3);
                    } catch (Exception e5) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e5);
                    }
                }
                throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC0787b0
    public final boolean b(Class cls) {
        switch (this.f6572a) {
            case 0:
                return L.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
