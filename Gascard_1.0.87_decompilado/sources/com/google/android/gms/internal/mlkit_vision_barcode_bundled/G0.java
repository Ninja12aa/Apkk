package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G0 extends P {

    /* renamed from: H, reason: collision with root package name */
    public final H0 f6726H;

    /* renamed from: L, reason: collision with root package name */
    public P f6727L = b();

    public G0(I0 i02) {
        this.f6726H = new H0(i02);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.P
    public final byte a() {
        P p6 = this.f6727L;
        if (p6 != null) {
            byte a6 = p6.a();
            if (!this.f6727L.hasNext()) {
                this.f6727L = b();
            }
            return a6;
        }
        throw new NoSuchElementException();
    }

    public final O b() {
        H0 h0 = this.f6726H;
        if (h0.hasNext()) {
            return new O(h0.a());
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6727L != null) {
            return true;
        }
        return false;
    }
}
