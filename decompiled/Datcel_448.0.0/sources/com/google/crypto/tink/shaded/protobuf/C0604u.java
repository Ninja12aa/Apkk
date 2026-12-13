package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0604u implements Q {

    /* renamed from: b, reason: collision with root package name */
    public static final C0604u f10916b = new C0604u(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10917a;

    public /* synthetic */ C0604u(int i9) {
        this.f10917a = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final c0 a(Class cls) {
        switch (this.f10917a) {
            case 0:
                if (!AbstractC0607x.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (c0) AbstractC0607x.j(cls.asSubclass(AbstractC0607x.class)).i(3);
                } catch (Exception e9) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final boolean b(Class cls) {
        switch (this.f10917a) {
            case 0:
                return AbstractC0607x.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
