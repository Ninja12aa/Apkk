package com.google.android.gms.location;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public abstract class zzat extends com.google.android.gms.internal.location.zza implements zzaq {
    public zzat() {
        super("com.google.android.gms.location.ILocationListener");
    }

    public static zzaq zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return queryLocalInterface instanceof zzaq ? (zzaq) queryLocalInterface : new zzas(iBinder);
    }

    @Override // com.google.android.gms.internal.location.zza
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        zza((Location) com.google.android.gms.internal.location.zzd.zza(parcel, Location.CREATOR));
        return true;
    }
}
