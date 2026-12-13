package com.google.protobuf;

/* loaded from: classes.dex */
public final class N implements U {

    /* renamed from: a, reason: collision with root package name */
    public U[] f11309a;

    @Override // com.google.protobuf.U
    public final C0620d0 a(Class cls) {
        for (U u6 : this.f11309a) {
            if (u6.b(cls)) {
                return u6.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.protobuf.U
    public final boolean b(Class cls) {
        for (U u6 : this.f11309a) {
            if (u6.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
