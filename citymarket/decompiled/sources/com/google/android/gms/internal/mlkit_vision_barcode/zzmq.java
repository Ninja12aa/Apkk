package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.List;

/* loaded from: classes.dex */
public abstract class zzmq extends zzb implements zzmr {
    public zzmq() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzb
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zzd();
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    return false;
                }
                List<zzmf> zzf = zzf(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), (zzna) zzc.zza(parcel, zzna.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(zzf);
                return true;
            }
            zze();
        }
        parcel2.writeNoException();
        return true;
    }
}
