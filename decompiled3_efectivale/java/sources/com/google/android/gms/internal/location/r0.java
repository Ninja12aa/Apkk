package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationRequest;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class r0 extends a implements zzo {
    /* JADX INFO: Access modifiers changed from: package-private */
    public r0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.zzo
    public final void I(zzdb zzdbVar, IStatusCallback iStatusCallback) {
        Parcel O = O();
        m.c(O, zzdbVar);
        m.d(O, iStatusCallback);
        E0(89, O);
    }

    @Override // com.google.android.gms.internal.location.zzo
    public final void t(LastLocationRequest lastLocationRequest, zzq zzqVar) {
        Parcel O = O();
        m.c(O, lastLocationRequest);
        m.d(O, zzqVar);
        E0(82, O);
    }

    @Override // com.google.android.gms.internal.location.zzo
    public final void x0(zzdb zzdbVar, LocationRequest locationRequest, IStatusCallback iStatusCallback) {
        Parcel O = O();
        m.c(O, zzdbVar);
        m.c(O, locationRequest);
        m.d(O, iStatusCallback);
        E0(88, O);
    }

    @Override // com.google.android.gms.internal.location.zzo
    public final void y(zzdf zzdfVar) {
        Parcel O = O();
        m.c(O, zzdfVar);
        E0(59, O);
    }

    @Override // com.google.android.gms.internal.location.zzo
    public final Location zzd() {
        Parcel D0 = D0(7, O());
        Location location = (Location) m.a(D0, Location.CREATOR);
        D0.recycle();
        return location;
    }
}
