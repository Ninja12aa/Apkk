package com.google.mlkit.vision.barcode.internal;

import android.content.Context;
import com.google.android.gms.internal.mlkit_vision_barcode.zzwp;
import com.google.android.gms.internal.mlkit_vision_barcode.zzxa;
import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import p227o5.C3129f;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzi extends LazyInstanceMap {
    private final MlKitContext zza;

    public zzi(MlKitContext mlKitContext) {
        this.zza = mlKitContext;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002b  */
    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    public final Object create(Object obj) {
        zzm zzoVar;
        BarcodeScannerOptions barcodeScannerOptions = (BarcodeScannerOptions) obj;
        Context applicationContext = this.zza.getApplicationContext();
        zzwp zzwpVarZzb = zzxa.zzb(zzb.zzd());
        if (zzo.zzd(applicationContext)) {
            zzoVar = new zzo(applicationContext, barcodeScannerOptions, zzwpVarZzb);
        } else {
            C3129f.f33903b.getClass();
            if (C3129f.a(applicationContext) >= 204500000) {
                zzoVar = new zzo(applicationContext, barcodeScannerOptions, zzwpVarZzb);
            } else {
                zzoVar = new zzq(applicationContext, barcodeScannerOptions, zzwpVarZzb);
            }
        }
        return new zzl(this.zza, barcodeScannerOptions, zzoVar, zzwpVarZzb);
    }
}
