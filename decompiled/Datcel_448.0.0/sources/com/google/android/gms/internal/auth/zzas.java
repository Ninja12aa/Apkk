package com.google.android.gms.internal.auth;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import n3.C1006a;
import n3.C1007b;
import n3.f;

/* loaded from: classes.dex */
public abstract class zzas extends zzb implements zzat {
    public zzas() {
        super("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int i9, Parcel parcel, Parcel parcel2, int i10) {
        switch (i9) {
            case 1:
                Status status = (Status) zzc.zza(parcel, Status.CREATOR);
                zzc.zzb(parcel);
                zzh(status);
                return true;
            case 2:
                Status status2 = (Status) zzc.zza(parcel, Status.CREATOR);
                f fVar = (f) zzc.zza(parcel, f.CREATOR);
                zzc.zzb(parcel);
                zzf(status2, fVar);
                return true;
            case 3:
                Status status3 = (Status) zzc.zza(parcel, Status.CREATOR);
                C1007b c1007b = (C1007b) zzc.zza(parcel, C1007b.CREATOR);
                zzc.zzb(parcel);
                zzg(status3, c1007b);
                return true;
            case 4:
                zze();
                return true;
            case 5:
                Status status4 = (Status) zzc.zza(parcel, Status.CREATOR);
                zzc.zzb(parcel);
                zzd(status4);
                return true;
            case 6:
                byte[] createByteArray = parcel.createByteArray();
                zzc.zzb(parcel);
                zzb(createByteArray);
                return true;
            case 7:
                C1006a c1006a = (C1006a) zzc.zza(parcel, C1006a.CREATOR);
                zzc.zzb(parcel);
                zzc(c1006a);
                return true;
            default:
                return false;
        }
    }
}
