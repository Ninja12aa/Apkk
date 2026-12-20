package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes2.dex */
public class zzan extends com.google.android.gms.internal.location.zza implements zzak {
    public static zzak zza(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
        return queryLocalInterface instanceof zzak ? (zzak) queryLocalInterface : new zzam(iBinder);
    }

    @Override // com.google.android.gms.internal.location.zza
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        throw new NoSuchMethodError();
    }
}
