package com.google.crypto.tink.shaded.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O implements U {

    /* renamed from: a, reason: collision with root package name */
    public U[] f6972a;

    @Override // com.google.crypto.tink.shaded.protobuf.U
    public final g0 a(Class cls) {
        for (U u6 : this.f6972a) {
            if (u6.b(cls)) {
                return u6.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.U
    public final boolean b(Class cls) {
        for (U u6 : this.f6972a) {
            if (u6.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
