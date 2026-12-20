package com.google.android.gms.internal.identity;

import N5.C0924e;
import N5.f;
import N5.j;
import android.app.PendingIntent;
import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends C1525a implements w0 {
    public v0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void A(V v10, G g10) {
        Parcel parcelL = l();
        u.b(parcelL, v10);
        parcelL.writeStrongBinder(g10);
        M3(89, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void J3(j jVar, E e10) {
        Parcel parcelL = l();
        u.b(parcelL, jVar);
        parcelL.writeStrongBinder(e10);
        parcelL.writeString(null);
        M3(63, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void O1(C0924e c0924e, PendingIntent pendingIntent, F f10) {
        Parcel parcelL = l();
        u.b(parcelL, c0924e);
        u.b(parcelL, pendingIntent);
        parcelL.writeStrongBinder(f10);
        M3(57, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void O3(C0924e c0924e, PendingIntent pendingIntent, G g10) {
        Parcel parcelL = l();
        u.b(parcelL, c0924e);
        u.b(parcelL, pendingIntent);
        parcelL.writeStrongBinder(g10);
        M3(97, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void T(f fVar, V v10) {
        Parcel parcelL = l();
        u.b(parcelL, fVar);
        u.b(parcelL, v10);
        M3(90, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void a2(Z z10) {
        Parcel parcelL = l();
        u.b(parcelL, z10);
        M3(59, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void i0(f fVar, H h10) {
        Parcel parcelL = l();
        u.b(parcelL, fVar);
        parcelL.writeStrongBinder(h10);
        M3(82, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final void i1(V v10, LocationRequest locationRequest, G g10) {
        Parcel parcelL = l();
        u.b(parcelL, v10);
        u.b(parcelL, locationRequest);
        parcelL.writeStrongBinder(g10);
        M3(88, parcelL);
    }

    @Override // com.google.android.gms.internal.identity.w0
    public final Location zzs() {
        Parcel parcelL = l();
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f17213e.transact(7, parcelL, parcelObtain, 0);
                parcelObtain.readException();
                parcelL.recycle();
                Location location = (Location) u.a(parcelObtain, Location.CREATOR);
                parcelObtain.recycle();
                return location;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th) {
            parcelL.recycle();
            throw th;
        }
    }
}
