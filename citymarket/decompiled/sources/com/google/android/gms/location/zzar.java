package com.google.android.gms.location;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class zzar extends com.google.android.gms.internal.location.zzb implements zzap {
    zzar(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.ILocationCallback");
    }

    @Override // com.google.android.gms.location.zzap
    public final void zza(LocationAvailability locationAvailability) {
        Parcel b_ = b_();
        com.google.android.gms.internal.location.zzd.zza(b_, locationAvailability);
        zzc(2, b_);
    }

    @Override // com.google.android.gms.location.zzap
    public final void zza(LocationResult locationResult) {
        Parcel b_ = b_();
        com.google.android.gms.internal.location.zzd.zza(b_, locationResult);
        zzc(1, b_);
    }
}
