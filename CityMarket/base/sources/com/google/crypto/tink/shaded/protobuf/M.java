package com.google.crypto.tink.shaded.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class M implements L {
    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final K a(Object obj, Object obj2) {
        K kD = (K) obj;
        K k10 = (K) obj2;
        if (!k10.isEmpty()) {
            if (!kD.f21224a) {
                kD = kD.d();
            }
            kD.c();
            if (!k10.isEmpty()) {
                kD.putAll(k10);
            }
        }
        return kD;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final Object b(Object obj) {
        ((K) obj).f21224a = false;
        return obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final J.a<?, ?> c(Object obj) {
        return ((J) obj).f21214a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final K d() {
        return K.f21223b.d();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final K e(Object obj) {
        return (K) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final int f(int i10, Object obj, Object obj2) {
        K k10 = (K) obj;
        J j10 = (J) obj2;
        int iW = 0;
        if (!k10.isEmpty()) {
            for (Map.Entry entry : k10.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                j10.getClass();
                int iU = AbstractC2419l.u(i10);
                int iA = J.a(j10.f21214a, key, value);
                iW += AbstractC2419l.w(iA) + iA + iU;
            }
        }
        return iW;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final boolean g(Object obj) {
        return !((K) obj).f21224a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final K h(Object obj) {
        return (K) obj;
    }
}
