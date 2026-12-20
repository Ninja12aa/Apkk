package p391ya;

import N5.i;
import android.location.Location;
import android.os.Looper;
import com.google.android.gms.internal.identity.C1527c;
import com.google.android.gms.internal.identity.C1528d;
import com.google.android.gms.internal.identity.C1532h;
import com.google.android.gms.location.LocationRequest;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p243p5.h;
import p259q5.C3203l;
import p275r5.C3247p;

/* JADX INFO: compiled from: FusedLocationApiWrapperImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lya/a;", "Lya/g;", "<init>", "()V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements g {
    @Override // p391ya.g
    @Nullable
    public final Location a(@NotNull h googleApiClient) {
        Intrinsics.checkNotNullParameter(googleApiClient, "googleApiClient");
        try {
            if (googleApiClient.g()) {
                return i.f5035b.a(googleApiClient);
            }
            return null;
        } catch (Throwable th) {
            S9.a.i("FusedLocationApi.getLastLocation failed!", th);
            return null;
        }
    }

    @Override // p391ya.g
    public final boolean b(@NotNull h googleApiClient, @NotNull LocationRequest locationRequest, @NotNull b.d locationListener) {
        Intrinsics.checkNotNullParameter(googleApiClient, "googleApiClient");
        Intrinsics.checkNotNullParameter(locationRequest, "locationRequest");
        Intrinsics.checkNotNullParameter(locationListener, "locationListener");
        try {
            if (Looper.myLooper() == null) {
                Looper.prepare();
            }
            if (!googleApiClient.g()) {
                return false;
            }
            C1532h c1532h = i.f5035b;
            c1532h.getClass();
            Looper looperMyLooper = Looper.myLooper();
            C3247p.i(looperMyLooper, "invalid null looper");
            googleApiClient.d(new C1527c(c1532h, googleApiClient, C3203l.a(looperMyLooper, locationListener, N5.h.class.getSimpleName()), locationRequest));
            return true;
        } catch (Throwable th) {
            S9.a.i("FusedLocationApi.requestLocationUpdates failed!", th);
            return false;
        }
    }

    @Override // p391ya.g
    public final void c(@NotNull h googleApiClient, @NotNull b.d locationListener) {
        Intrinsics.checkNotNullParameter(googleApiClient, "googleApiClient");
        Intrinsics.checkNotNullParameter(locationListener, "locationListener");
        try {
            if (googleApiClient.g()) {
                C1532h c1532h = i.f5035b;
                c1532h.getClass();
                googleApiClient.d(new C1528d(c1532h, googleApiClient, locationListener));
            } else {
                S9.a.i("GoogleApiClient is not connected. Unable to cancel location updates.", null);
            }
        } catch (Throwable th) {
            S9.a.i("FusedLocationApi.cancelLocationUpdates failed!", th);
        }
    }
}
