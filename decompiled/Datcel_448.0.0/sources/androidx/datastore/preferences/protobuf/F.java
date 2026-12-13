package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class F implements M {

    /* renamed from: a, reason: collision with root package name */
    public M[] f8879a;

    @Override // androidx.datastore.preferences.protobuf.M
    public final W a(Class cls) {
        for (M m : this.f8879a) {
            if (m.b(cls)) {
                return m.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.M
    public final boolean b(Class cls) {
        for (M m : this.f8879a) {
            if (m.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
