package com.google.mlkit.vision.barcode.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmh;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmt;

@KeepForSdk
@DynamiteApi
/* loaded from: classes2.dex */
public class ThickBarcodeScannerCreator extends zzmt {
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzmu
    public zzmr newBarcodeScanner(IObjectWrapper iObjectWrapper, zzmh zzmhVar) {
        return new zzo(zzmhVar);
    }
}
