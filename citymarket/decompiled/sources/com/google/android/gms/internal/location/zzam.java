package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;

/* loaded from: classes.dex */
public abstract class zzam extends zza implements zzaj {
    public zzam() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zza
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zza(parcel.readInt(), parcel.createStringArray());
        } else if (i10 == 2) {
            zzb(parcel.readInt(), parcel.createStringArray());
        } else {
            if (i10 != 3) {
                return false;
            }
            zza(parcel.readInt(), (PendingIntent) zzd.zza(parcel, PendingIntent.CREATOR));
        }
        return true;
    }
}
