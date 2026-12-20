package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2336v1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Iterator f19342a;

    public C2336v1(Iterator it) {
        this.f19342a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f19342a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f19342a.next();
        return entry.getValue() instanceof C2341w1 ? new C2331u1(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f19342a.remove();
    }
}
