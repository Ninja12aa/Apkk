package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2331u1 implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map.Entry f19337a;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f19337a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((C2341w1) this.f19337a.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof N1)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        C2341w1 c2341w1 = (C2341w1) this.f19337a.getValue();
        N1 n10 = c2341w1.f19352a;
        c2341w1.f19353b = null;
        c2341w1.f19352a = (N1) obj;
        return n10;
    }
}
