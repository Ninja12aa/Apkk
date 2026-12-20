package com.google.android.gms.internal.identity;

import N5.C0924e;
import N5.f;
import N5.j;
import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public interface w0 extends IInterface {
    void A(V v10, G g10);

    void J3(j jVar, E e10);

    @Deprecated
    void O1(C0924e c0924e, PendingIntent pendingIntent, F f10);

    void O3(C0924e c0924e, PendingIntent pendingIntent, G g10);

    void T(f fVar, V v10);

    @Deprecated
    void a2(Z z10);

    @Deprecated
    void i0(f fVar, H h10);

    void i1(V v10, LocationRequest locationRequest, G g10);

    @Deprecated
    Location zzs();
}
