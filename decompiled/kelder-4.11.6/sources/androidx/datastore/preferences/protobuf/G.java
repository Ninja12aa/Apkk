package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class G implements N {

    /* renamed from: a, reason: collision with root package name */
    public N[] f5660a;

    @Override // androidx.datastore.preferences.protobuf.N
    public final X a(Class cls) {
        for (N n4 : this.f5660a) {
            if (n4.b(cls)) {
                return n4.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.N
    public final boolean b(Class cls) {
        for (N n4 : this.f5660a) {
            if (n4.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
