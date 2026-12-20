package com.google.android.gms.location;

import N5.q;
import N5.u;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.internal.identity.d0;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p275r5.C3246o;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class LocationResult extends a implements ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f19416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f19415b = Collections.emptyList();

    @NonNull
    public static final Parcelable.Creator<LocationResult> CREATOR = new q();

    public LocationResult(List list) {
        this.f19416a = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        int i10 = Build.VERSION.SDK_INT;
        List<Location> list = this.f19416a;
        if (i10 >= 31) {
            return list.equals(locationResult.f19416a);
        }
        if (list.size() != locationResult.f19416a.size()) {
            return false;
        }
        Iterator it = locationResult.f19416a.iterator();
        for (Location location : list) {
            Location location2 = (Location) it.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !C3246o.a(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19416a});
    }

    @NonNull
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder("LocationResult");
        DecimalFormat decimalFormat = u.f5048a;
        List<Location> list = this.f19416a;
        sb2.ensureCapacity(list.size() * 100);
        sb2.append("[");
        boolean z10 = false;
        for (Location location : list) {
            sb2.ensureCapacity(100);
            if (location == null) {
                sb2.append((String) null);
            } else {
                sb2.append("{");
                sb2.append(location.getProvider());
                sb2.append(", ");
                if (location.isFromMockProvider()) {
                    sb2.append("mock, ");
                }
                DecimalFormat decimalFormat2 = u.f5048a;
                sb2.append(decimalFormat2.format(location.getLatitude()));
                sb2.append(",");
                sb2.append(decimalFormat2.format(location.getLongitude()));
                boolean zHasAccuracy = location.hasAccuracy();
                DecimalFormat decimalFormat3 = u.f5049b;
                if (zHasAccuracy) {
                    sb2.append("±");
                    sb2.append(decimalFormat3.format(location.getAccuracy()));
                    sb2.append("m");
                }
                if (location.hasAltitude()) {
                    sb2.append(", alt=");
                    sb2.append(decimalFormat3.format(location.getAltitude()));
                    if (p381y0.a.C0498a.f(location)) {
                        sb2.append("±");
                        sb2.append(decimalFormat3.format(p381y0.a.C0498a.c(location)));
                    }
                    sb2.append("m");
                }
                if (location.hasSpeed()) {
                    sb2.append(", spd=");
                    sb2.append(decimalFormat3.format(location.getSpeed()));
                    if (p381y0.a.C0498a.e(location)) {
                        sb2.append("±");
                        sb2.append(decimalFormat3.format(p381y0.a.C0498a.b(location)));
                    }
                    sb2.append("m/s");
                }
                if (location.hasBearing()) {
                    sb2.append(", brg=");
                    sb2.append(decimalFormat3.format(location.getBearing()));
                    if (p381y0.a.C0498a.d(location)) {
                        sb2.append("±");
                        sb2.append(decimalFormat3.format(p381y0.a.C0498a.a(location)));
                    }
                    sb2.append("°");
                }
                Bundle extras = location.getExtras();
                String string2 = extras != null ? extras.getString("floorLabel") : null;
                if (string2 != null) {
                    sb2.append(", fl=");
                    sb2.append(string2);
                }
                Bundle extras2 = location.getExtras();
                String string3 = extras2 != null ? extras2.getString("levelId") : null;
                if (string3 != null) {
                    sb2.append(", lv=");
                    sb2.append(string3);
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                sb2.append(", ert=");
                long millis = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()) + jCurrentTimeMillis;
                if (millis >= 0) {
                    string = d0.f17227a.format(new Date(millis));
                } else {
                    SimpleDateFormat simpleDateFormat = d0.f17227a;
                    string = Long.toString(millis);
                }
                sb2.append(string);
                sb2.append('}');
            }
            sb2.append(", ");
            z10 = true;
        }
        if (z10) {
            sb2.setLength(sb2.length() - 2);
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.n(parcel, 1, this.f19416a);
        c.q(iP, parcel);
    }
}
