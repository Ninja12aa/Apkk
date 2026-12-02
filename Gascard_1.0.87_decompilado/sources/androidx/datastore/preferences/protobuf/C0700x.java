package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0700x implements Q {

    /* renamed from: b, reason: collision with root package name */
    public static final C0700x f5971b = new C0700x(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5972a;

    public /* synthetic */ C0700x(int i6) {
        this.f5972a = i6;
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final b0 a(Class cls) {
        switch (this.f5972a) {
            case 0:
                if (B.class.isAssignableFrom(cls)) {
                    try {
                        return (b0) B.d(cls.asSubclass(B.class)).c(A.BUILD_MESSAGE_INFO);
                    } catch (Exception e5) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e5);
                    }
                }
                throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final boolean b(Class cls) {
        switch (this.f5972a) {
            case 0:
                return B.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
