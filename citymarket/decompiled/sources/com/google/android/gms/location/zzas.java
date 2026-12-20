package com.google.android.gms.location;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: classes2.dex */
public final class zzas extends com.google.android.gms.internal.location.zzb implements zzaq {
    zzas(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.ILocationListener");
    }

    @Override // com.google.android.gms.location.zzaq
    public final void zza(Location location) {
        Parcel b_ = b_();
        com.google.android.gms.internal.location.zzd.zza(b_, location);
        zzc(1, b_);
    }
}
