package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class zzao extends com.google.android.gms.internal.location.zza implements zzap {
    public zzao() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static zzap zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return queryLocalInterface instanceof zzap ? (zzap) queryLocalInterface : new zzar(iBinder);
    }

    @Override // com.google.android.gms.internal.location.zza
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            zza((LocationResult) com.google.android.gms.internal.location.zzd.zza(parcel, LocationResult.CREATOR));
        } else {
            if (i10 != 2) {
                return false;
            }
            zza((LocationAvailability) com.google.android.gms.internal.location.zzd.zza(parcel, LocationAvailability.CREATOR));
        }
        return true;
    }
}
