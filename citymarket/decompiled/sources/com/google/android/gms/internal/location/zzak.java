package com.google.android.gms.internal.location;

import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class zzak extends zzb implements zzai {
    zzak(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void a_() {
        zzc(2, b_());
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zza(zzac zzacVar) {
        Parcel b_ = b_();
        zzd.zza(b_, zzacVar);
        zzc(1, b_);
    }
}
