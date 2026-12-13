package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0384u implements M {

    /* renamed from: b, reason: collision with root package name */
    public static final C0384u f9026b = new C0384u(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9027a;

    public /* synthetic */ C0384u(int i9) {
        this.f9027a = i9;
    }

    @Override // androidx.datastore.preferences.protobuf.M
    public final W a(Class cls) {
        switch (this.f9027a) {
            case 0:
                if (!AbstractC0387x.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (W) AbstractC0387x.d(cls.asSubclass(AbstractC0387x.class)).c(3);
                } catch (Exception e9) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e9);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.M
    public final boolean b(Class cls) {
        switch (this.f9027a) {
            case 0:
                return AbstractC0387x.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
