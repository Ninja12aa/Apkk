package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0894w implements U {

    /* renamed from: b, reason: collision with root package name */
    public static final C0894w f7074b = new C0894w(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7075a;

    public /* synthetic */ C0894w(int i6) {
        this.f7075a = i6;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.U
    public final g0 a(Class cls) {
        switch (this.f7075a) {
            case 0:
                if (A.class.isAssignableFrom(cls)) {
                    try {
                        return (g0) A.j(cls.asSubclass(A.class)).i(EnumC0897z.BUILD_MESSAGE_INFO);
                    } catch (Exception e5) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e5);
                    }
                }
                throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.U
    public final boolean b(Class cls) {
        switch (this.f7075a) {
            case 0:
                return A.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
