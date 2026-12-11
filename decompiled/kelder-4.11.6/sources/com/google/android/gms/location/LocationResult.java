package com.google.android.gms.location;

import C0.AbstractC0038a;
import F2.C;
import G2.a;
import U2.r;
import U2.x;
import X2.AbstractC0359z;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import b3.k;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class LocationResult extends a implements ReflectedParcelable {

    /* renamed from: S, reason: collision with root package name */
    public final List f7988S;

    /* renamed from: T, reason: collision with root package name */
    public static final List f7987T = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<LocationResult> CREATOR = new x(27);

    public LocationResult(List list) {
        this.f7988S = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        int i5 = Build.VERSION.SDK_INT;
        List<Location> list = this.f7988S;
        if (i5 >= 31) {
            return list.equals(locationResult.f7988S);
        }
        if (list.size() != locationResult.f7988S.size()) {
            return false;
        }
        Iterator it = locationResult.f7988S.iterator();
        for (Location location : list) {
            Location location2 = (Location) it.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !C.l(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7988S});
    }

    public final String toString() {
        String l6;
        boolean z2;
        boolean z6;
        float f6;
        boolean z7;
        float f7;
        StringBuilder sb = new StringBuilder("LocationResult");
        DecimalFormat decimalFormat = k.f6378a;
        List<Location> list = this.f7988S;
        int i5 = 100;
        sb.ensureCapacity(list.size() * 100);
        sb.append("[");
        boolean z8 = false;
        for (Location location : list) {
            sb.ensureCapacity(i5);
            if (location == null) {
                sb.append((String) null);
            } else {
                sb.append("{");
                sb.append(location.getProvider());
                sb.append(", ");
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 31 ? E.a.c(location) : location.isFromMockProvider()) {
                    sb.append("mock, ");
                }
                DecimalFormat decimalFormat2 = k.f6378a;
                sb.append(decimalFormat2.format(location.getLatitude()));
                sb.append(",");
                sb.append(decimalFormat2.format(location.getLongitude()));
                boolean hasAccuracy = location.hasAccuracy();
                DecimalFormat decimalFormat3 = k.f6379b;
                if (hasAccuracy) {
                    sb.append("±");
                    sb.append(decimalFormat3.format(location.getAccuracy()));
                    sb.append("m");
                }
                float f8 = 0.0f;
                if (location.hasAltitude()) {
                    sb.append(", alt=");
                    sb.append(decimalFormat3.format(location.getAltitude()));
                    if (i6 >= 26) {
                        z7 = AbstractC0038a.k(location);
                    } else {
                        Bundle extras = location.getExtras();
                        z7 = extras != null && extras.containsKey("verticalAccuracy");
                    }
                    if (z7) {
                        sb.append("±");
                        if (i6 >= 26) {
                            f7 = AbstractC0038a.h(location);
                        } else {
                            Bundle extras2 = location.getExtras();
                            f7 = extras2 == null ? 0.0f : extras2.getFloat("verticalAccuracy", 0.0f);
                        }
                        sb.append(decimalFormat3.format(f7));
                    }
                    sb.append("m");
                }
                if (location.hasSpeed()) {
                    sb.append(", spd=");
                    sb.append(decimalFormat3.format(location.getSpeed()));
                    if (i6 >= 26) {
                        z6 = AbstractC0038a.j(location);
                    } else {
                        Bundle extras3 = location.getExtras();
                        z6 = extras3 != null && extras3.containsKey("speedAccuracy");
                    }
                    if (z6) {
                        sb.append("±");
                        if (i6 >= 26) {
                            f6 = AbstractC0038a.g(location);
                        } else {
                            Bundle extras4 = location.getExtras();
                            f6 = extras4 == null ? 0.0f : extras4.getFloat("speedAccuracy", 0.0f);
                        }
                        sb.append(decimalFormat3.format(f6));
                    }
                    sb.append("m/s");
                }
                if (location.hasBearing()) {
                    sb.append(", brg=");
                    sb.append(decimalFormat3.format(location.getBearing()));
                    if (i6 >= 26) {
                        z2 = AbstractC0038a.i(location);
                    } else {
                        Bundle extras5 = location.getExtras();
                        z2 = extras5 != null && extras5.containsKey("bearingAccuracy");
                    }
                    if (z2) {
                        sb.append("±");
                        if (i6 >= 26) {
                            f8 = AbstractC0038a.d(location);
                        } else {
                            Bundle extras6 = location.getExtras();
                            if (extras6 != null) {
                                f8 = extras6.getFloat("bearingAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat3.format(f8));
                    }
                    sb.append("°");
                }
                Bundle extras7 = location.getExtras();
                String string = extras7 != null ? extras7.getString("floorLabel") : null;
                if (string != null) {
                    sb.append(", fl=");
                    sb.append(string);
                }
                Bundle extras8 = location.getExtras();
                String string2 = extras8 != null ? extras8.getString("levelId") : null;
                if (string2 != null) {
                    sb.append(", lv=");
                    sb.append(string2);
                }
                long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                sb.append(", ert=");
                long millis = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()) + currentTimeMillis;
                if (millis >= 0) {
                    l6 = r.f3178a.format(new Date(millis));
                } else {
                    SimpleDateFormat simpleDateFormat = r.f3178a;
                    l6 = Long.toString(millis);
                }
                sb.append(l6);
                sb.append('}');
            }
            sb.append(", ");
            z8 = true;
            i5 = 100;
        }
        if (z8) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.j(parcel, 1, this.f7988S);
        AbstractC0359z.m(parcel, l6);
    }
}
