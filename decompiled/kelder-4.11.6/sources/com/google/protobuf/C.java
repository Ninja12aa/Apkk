package com.google.protobuf;

/* loaded from: classes.dex */
public final class C implements InterfaceC1241m0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C f8250b = new C(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8251a;

    public /* synthetic */ C(int i5) {
        this.f8251a = i5;
    }

    @Override // com.google.protobuf.InterfaceC1241m0
    public final C1266z0 a(Class cls) {
        switch (this.f8251a) {
            case 0:
                if (!I.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C1266z0) I.getDefaultInstance(cls.asSubclass(I.class)).buildMessageInfo();
                } catch (Exception e6) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e6);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.protobuf.InterfaceC1241m0
    public final boolean b(Class cls) {
        switch (this.f8251a) {
            case 0:
                return I.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
