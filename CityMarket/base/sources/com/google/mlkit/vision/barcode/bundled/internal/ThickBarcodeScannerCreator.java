package com.google.mlkit.vision.barcode.bundled.internal;

import A5.b;
import A5.c;
import android.content.Context;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.C;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.P;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.S;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class ThickBarcodeScannerCreator extends S {
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public P newBarcodeScanner(b bVar, C c10) {
        return new zza((Context) c.T3(bVar), c10);
    }
}
