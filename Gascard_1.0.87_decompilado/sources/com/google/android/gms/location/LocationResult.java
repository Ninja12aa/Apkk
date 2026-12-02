package com.google.android.gms.location;

import E2.a;
import L2.m;
import O2.AbstractC0332r8;
import T2.g;
import W2.F;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import c0.AbstractC0748G;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class LocationResult extends AbstractC1868a implements ReflectedParcelable {

    /* renamed from: H, reason: collision with root package name */
    public final List f6937H;

    /* renamed from: L, reason: collision with root package name */
    public static final List f6936L = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<LocationResult> CREATOR = new F(19);

    public LocationResult(List list) {
        this.f6937H = list;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        List list = ((LocationResult) obj).f6937H;
        int i6 = Build.VERSION.SDK_INT;
        List<Location> list2 = this.f6937H;
        if (i6 >= 31) {
            return list2.equals(list);
        }
        if (list2.size() != list.size()) {
            return false;
        }
        Iterator it = list.iterator();
        for (Location location : list2) {
            Location location2 = (Location) it.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !v.k(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6937H});
    }

    public final String toString() {
        boolean isFromMockProvider;
        String str;
        String l4;
        boolean z3;
        boolean z4;
        float f2;
        boolean z6;
        float f6;
        StringBuilder sb = new StringBuilder("LocationResult");
        DecimalFormat decimalFormat = g.f4252a;
        List<Location> list = this.f6937H;
        int i6 = 100;
        sb.ensureCapacity(list.size() * 100);
        sb.append("[");
        boolean z7 = false;
        for (Location location : list) {
            DecimalFormat decimalFormat2 = g.f4253b;
            sb.ensureCapacity(i6);
            String str2 = null;
            if (location == null) {
                sb.append((String) null);
            } else {
                sb.append("{");
                sb.append(location.getProvider());
                sb.append(", ");
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 31) {
                    isFromMockProvider = AbstractC0748G.a(location);
                } else {
                    isFromMockProvider = location.isFromMockProvider();
                }
                if (isFromMockProvider) {
                    sb.append("mock, ");
                }
                DecimalFormat decimalFormat3 = g.f4252a;
                sb.append(decimalFormat3.format(location.getLatitude()));
                sb.append(",");
                sb.append(decimalFormat3.format(location.getLongitude()));
                if (location.hasAccuracy()) {
                    sb.append("±");
                    sb.append(decimalFormat2.format(location.getAccuracy()));
                    sb.append("m");
                }
                float f7 = 0.0f;
                if (location.hasAltitude()) {
                    sb.append(", alt=");
                    sb.append(decimalFormat2.format(location.getAltitude()));
                    if (i7 >= 26) {
                        z6 = a.l(location);
                    } else {
                        Bundle extras = location.getExtras();
                        if (extras != null && extras.containsKey("verticalAccuracy")) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    }
                    if (z6) {
                        sb.append("±");
                        if (i7 >= 26) {
                            f6 = a.i(location);
                        } else {
                            Bundle extras2 = location.getExtras();
                            if (extras2 == null) {
                                f6 = 0.0f;
                            } else {
                                f6 = extras2.getFloat("verticalAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat2.format(f6));
                    }
                    sb.append("m");
                }
                if (location.hasSpeed()) {
                    sb.append(", spd=");
                    sb.append(decimalFormat2.format(location.getSpeed()));
                    if (i7 >= 26) {
                        z4 = a.k(location);
                    } else {
                        Bundle extras3 = location.getExtras();
                        if (extras3 != null && extras3.containsKey("speedAccuracy")) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                    if (z4) {
                        sb.append("±");
                        if (i7 >= 26) {
                            f2 = a.h(location);
                        } else {
                            Bundle extras4 = location.getExtras();
                            if (extras4 == null) {
                                f2 = 0.0f;
                            } else {
                                f2 = extras4.getFloat("speedAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat2.format(f2));
                    }
                    sb.append("m/s");
                }
                if (location.hasBearing()) {
                    sb.append(", brg=");
                    sb.append(decimalFormat2.format(location.getBearing()));
                    if (i7 >= 26) {
                        z3 = a.j(location);
                    } else {
                        Bundle extras5 = location.getExtras();
                        if (extras5 != null && extras5.containsKey("bearingAccuracy")) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                    if (z3) {
                        sb.append("±");
                        if (i7 >= 26) {
                            f7 = a.e(location);
                        } else {
                            Bundle extras6 = location.getExtras();
                            if (extras6 != null) {
                                f7 = extras6.getFloat("bearingAccuracy", 0.0f);
                            }
                        }
                        sb.append(decimalFormat2.format(f7));
                    }
                    sb.append("°");
                }
                Bundle extras7 = location.getExtras();
                if (extras7 != null) {
                    str = extras7.getString("floorLabel");
                } else {
                    str = null;
                }
                if (str != null) {
                    sb.append(", fl=");
                    sb.append(str);
                }
                Bundle extras8 = location.getExtras();
                if (extras8 != null) {
                    str2 = extras8.getString("levelId");
                }
                if (str2 != null) {
                    sb.append(", lv=");
                    sb.append(str2);
                }
                long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
                sb.append(", ert=");
                long millis = TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos()) + currentTimeMillis;
                if (millis >= 0) {
                    l4 = m.f1903a.format(new Date(millis));
                } else {
                    SimpleDateFormat simpleDateFormat = m.f1903a;
                    l4 = Long.toString(millis);
                }
                sb.append(l4);
                sb.append('}');
            }
            sb.append(", ");
            z7 = true;
            i6 = 100;
        }
        if (z7) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.j(parcel, 1, this.f6937H);
        AbstractC0332r8.m(parcel, l4);
    }
}
