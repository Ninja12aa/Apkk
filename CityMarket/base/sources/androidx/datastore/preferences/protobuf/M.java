package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes.dex */
public final class M implements L {
    @Override // androidx.datastore.preferences.protobuf.L
    public final K a(Object obj, Object obj2) {
        K kD = (K) obj;
        K k10 = (K) obj2;
        if (!k10.isEmpty()) {
            if (!kD.f14663a) {
                kD = kD.d();
            }
            kD.c();
            if (!k10.isEmpty()) {
                kD.putAll(k10);
            }
        }
        return kD;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final Object b(Object obj) {
        ((K) obj).f14663a = false;
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final J.a<?, ?> c(Object obj) {
        return ((J) obj).f14654a;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final K d() {
        return K.f14662b.d();
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final K e(Object obj) {
        return (K) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final int f(int i10, Object obj, Object obj2) {
        K k10 = (K) obj;
        J j10 = (J) obj2;
        int iX = 0;
        if (!k10.isEmpty()) {
            for (Map.Entry entry : k10.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                j10.getClass();
                int iV = AbstractC1450l.v(i10);
                int iA = J.a(j10.f14654a, key, value);
                iX += AbstractC1450l.x(iA) + iA + iV;
            }
        }
        return iX;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final boolean g(Object obj) {
        return !((K) obj).f14663a;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final K h(Object obj) {
        return (K) obj;
    }
}
