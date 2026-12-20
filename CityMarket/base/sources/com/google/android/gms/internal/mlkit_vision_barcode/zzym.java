package com.google.android.gms.internal.mlkit_vision_barcode;

import A5.b;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: classes.dex */
public final class zzym extends zza implements zzyo {
    public zzym(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzyo
    public final zzyl zzd(b bVar, zzyd zzydVar) {
        zzyl zzylVar;
        Parcel parcelZza = zza();
        zzc.zzb(parcelZza, bVar);
        zzc.zza(parcelZza, zzydVar);
        Parcel parcelZzb = zzb(1, parcelZza);
        IBinder strongBinder = parcelZzb.readStrongBinder();
        if (strongBinder == null) {
            zzylVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            zzylVar = iInterfaceQueryLocalInterface instanceof zzyl ? (zzyl) iInterfaceQueryLocalInterface : new zzyl(strongBinder);
        }
        parcelZzb.recycle();
        return zzylVar;
    }
}
