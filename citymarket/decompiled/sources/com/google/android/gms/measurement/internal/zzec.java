package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import java.util.Collection;

/* loaded from: classes2.dex */
public abstract class zzec extends com.google.android.gms.internal.measurement.zzb implements zzed {
    public zzec() {
        super("com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.internal.measurement.zzb
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        Collection zzi;
        switch (i10) {
            case 1:
                zzd((zzas) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzas.CREATOR), (zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 2:
                zze((zzkl) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzkl.CREATOR), (zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 3:
            case 8:
            default:
                return false;
            case 4:
                zzf((zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 5:
                zzg((zzas) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzas.CREATOR), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 6:
                zzh((zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 7:
                zzi = zzi((zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR), com.google.android.gms.internal.measurement.zzc.zza(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(zzi);
                return true;
            case 9:
                byte[] zzj = zzj((zzas) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzas.CREATOR), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeByteArray(zzj);
                return true;
            case 10:
                zzk(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 11:
                String zzl = zzl((zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                parcel2.writeString(zzl);
                return true;
            case 12:
                zzm((zzaa) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzaa.CREATOR), (zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 13:
                zzn((zzaa) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzaa.CREATOR));
                parcel2.writeNoException();
                return true;
            case 14:
                zzi = zzo(parcel.readString(), parcel.readString(), com.google.android.gms.internal.measurement.zzc.zza(parcel), (zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(zzi);
                return true;
            case 15:
                zzi = zzp(parcel.readString(), parcel.readString(), parcel.readString(), com.google.android.gms.internal.measurement.zzc.zza(parcel));
                parcel2.writeNoException();
                parcel2.writeTypedList(zzi);
                return true;
            case 16:
                zzi = zzq(parcel.readString(), parcel.readString(), (zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                parcel2.writeTypedList(zzi);
                return true;
            case 17:
                zzi = zzr(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeTypedList(zzi);
                return true;
            case 18:
                zzs((zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 19:
                zzt((Bundle) com.google.android.gms.internal.measurement.zzc.zzc(parcel, Bundle.CREATOR), (zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
            case 20:
                zzu((zzp) com.google.android.gms.internal.measurement.zzc.zzc(parcel, zzp.CREATOR));
                parcel2.writeNoException();
                return true;
        }
    }
}
