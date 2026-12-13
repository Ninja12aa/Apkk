package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes.dex */
public final class L implements Q {

    /* renamed from: a, reason: collision with root package name */
    public Q[] f10811a;

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final c0 a(Class cls) {
        for (Q q4 : this.f10811a) {
            if (q4.b(cls)) {
                return q4.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final boolean b(Class cls) {
        for (Q q4 : this.f10811a) {
            if (q4.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
