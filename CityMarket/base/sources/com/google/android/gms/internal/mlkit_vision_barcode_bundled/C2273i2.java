package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2273i2 extends C2308p2 {
    public C2273i2() {
        super(null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2308p2
    public final void a() {
        if (!this.f19288d) {
            for (int i10 = 0; i10 < this.f19286b; i10++) {
                ((Y0) e(i10).f19255a).getClass();
            }
            Iterator it = c().iterator();
            while (it.hasNext()) {
                ((Y0) ((Map.Entry) it.next()).getKey()).getClass();
            }
        }
        super.a();
    }
}
