package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0638v implements N {

    /* renamed from: b, reason: collision with root package name */
    public static final C0638v f5808b = new C0638v(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5809a;

    public /* synthetic */ C0638v(int i5) {
        this.f5809a = i5;
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public final X a(Class cls) {
        switch (this.f5809a) {
            case 0:
                if (!AbstractC0641y.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (X) AbstractC0641y.d(cls.asSubclass(AbstractC0641y.class)).c(3);
                } catch (Exception e6) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e6);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public final boolean b(Class cls) {
        switch (this.f5809a) {
            case 0:
                return AbstractC0641y.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
