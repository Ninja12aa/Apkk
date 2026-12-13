package com.google.protobuf;

/* renamed from: com.google.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0636t implements U {

    /* renamed from: b, reason: collision with root package name */
    public static final C0636t f11396b = new C0636t(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11397a;

    public /* synthetic */ C0636t(int i9) {
        this.f11397a = i9;
    }

    @Override // com.google.protobuf.U
    public final C0620d0 a(Class cls) {
        switch (this.f11397a) {
            case 0:
                if (!AbstractC0639w.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C0620d0) AbstractC0639w.e(cls.asSubclass(AbstractC0639w.class)).d(3);
                } catch (Exception e9) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.protobuf.U
    public final boolean b(Class cls) {
        switch (this.f11397a) {
            case 0:
                return AbstractC0639w.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
