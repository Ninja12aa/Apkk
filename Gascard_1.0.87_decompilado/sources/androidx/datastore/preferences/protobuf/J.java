package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J implements Q {

    /* renamed from: a, reason: collision with root package name */
    public Q[] f5842a;

    @Override // androidx.datastore.preferences.protobuf.Q
    public final b0 a(Class cls) {
        for (Q q6 : this.f5842a) {
            if (q6.b(cls)) {
                return q6.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final boolean b(Class cls) {
        for (Q q6 : this.f5842a) {
            if (q6.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
