package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class zzmp extends zza implements zzmr {
    zzmp(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzmr
    public final void zzd() {
        zzc(1, zza());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzmr
    public final void zze() {
        zzc(2, zza());
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzmr
    public final List<zzmf> zzf(IObjectWrapper iObjectWrapper, zzna zznaVar) {
        Parcel zza = zza();
        zzc.zzc(zza, iObjectWrapper);
        zzc.zzb(zza, zznaVar);
        Parcel zzb = zzb(3, zza);
        ArrayList createTypedArrayList = zzb.createTypedArrayList(zzmf.CREATOR);
        zzb.recycle();
        return createTypedArrayList;
    }
}
