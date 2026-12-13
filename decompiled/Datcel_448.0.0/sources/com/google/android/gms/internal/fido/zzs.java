package com.google.android.gms.internal.fido;

import J3.B;
import J3.C0121y;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class zzs extends zza implements IInterface {
    public zzs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzr zzrVar, C0121y c0121y) {
        Parcel zza = zza();
        int i9 = zzc.zza;
        zza.writeStrongBinder(zzrVar);
        zzc.zzd(zza, c0121y);
        zzb(1, zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzr zzrVar, B b9) {
        Parcel zza = zza();
        int i9 = zzc.zza;
        zza.writeStrongBinder(zzrVar);
        zzc.zzd(zza, b9);
        zzb(2, zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zze zzeVar) {
        Parcel zza = zza();
        int i9 = zzc.zza;
        zza.writeStrongBinder(zzeVar);
        zzb(3, zza);
    }
}
