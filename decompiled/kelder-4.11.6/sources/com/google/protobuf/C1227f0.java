package com.google.protobuf;

/* renamed from: com.google.protobuf.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1227f0 implements InterfaceC1241m0 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1241m0[] f8345a;

    @Override // com.google.protobuf.InterfaceC1241m0
    public final C1266z0 a(Class cls) {
        for (InterfaceC1241m0 interfaceC1241m0 : this.f8345a) {
            if (interfaceC1241m0.b(cls)) {
                return interfaceC1241m0.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.protobuf.InterfaceC1241m0
    public final boolean b(Class cls) {
        for (InterfaceC1241m0 interfaceC1241m0 : this.f8345a) {
            if (interfaceC1241m0.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
