package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.Geofence;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@VisibleForTesting
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzdh extends AbstractSafeParcelable implements Geofence {
    public static final Parcelable.Creator<zzdh> CREATOR = new z();

    /* renamed from: b, reason: collision with root package name */
    private final String f7691b;

    /* renamed from: e, reason: collision with root package name */
    private final long f7692e;

    /* renamed from: f, reason: collision with root package name */
    private final short f7693f;

    /* renamed from: g, reason: collision with root package name */
    private final double f7694g;

    /* renamed from: h, reason: collision with root package name */
    private final double f7695h;

    /* renamed from: i, reason: collision with root package name */
    private final float f7696i;

    /* renamed from: j, reason: collision with root package name */
    private final int f7697j;

    /* renamed from: k, reason: collision with root package name */
    private final int f7698k;

    /* renamed from: l, reason: collision with root package name */
    private final int f7699l;

    public zzdh(String str, int i6, short s6, double d6, double d7, float f6, long j6, int i7, int i8) {
        if (str != null && str.length() <= 100) {
            if (f6 > 0.0f) {
                if (d6 <= 90.0d && d6 >= -90.0d) {
                    if (d7 <= 180.0d && d7 >= -180.0d) {
                        int i9 = i6 & 7;
                        if (i9 != 0) {
                            this.f7693f = s6;
                            this.f7691b = str;
                            this.f7694g = d6;
                            this.f7695h = d7;
                            this.f7696i = f6;
                            this.f7692e = j6;
                            this.f7697j = i9;
                            this.f7698k = i7;
                            this.f7699l = i8;
                            return;
                        }
                        throw new IllegalArgumentException("No supported transition specified: " + i6);
                    }
                    throw new IllegalArgumentException("invalid longitude: " + d7);
                }
                throw new IllegalArgumentException("invalid latitude: " + d6);
            }
            throw new IllegalArgumentException("invalid radius: " + f6);
        }
        throw new IllegalArgumentException("requestId is null or too long: ".concat(String.valueOf(str)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzdh) {
            zzdh zzdhVar = (zzdh) obj;
            if (this.f7696i == zzdhVar.f7696i && this.f7694g == zzdhVar.f7694g && this.f7695h == zzdhVar.f7695h && this.f7693f == zzdhVar.f7693f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f7694g);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f7695h);
        return ((((((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + Float.floatToIntBits(this.f7696i)) * 31) + this.f7693f) * 31) + this.f7697j;
    }

    public final String toString() {
        String str;
        Locale locale = Locale.US;
        short s6 = this.f7693f;
        if (s6 != -1) {
            if (s6 != 1) {
                str = "UNKNOWN";
            } else {
                str = "CIRCLE";
            }
        } else {
            str = "INVALID";
        }
        return String.format(locale, "Geofence[%s id:%s transitions:%d %.6f, %.6f %.0fm, resp=%ds, dwell=%dms, @%d]", str, this.f7691b.replaceAll("\\p{C}", "?"), Integer.valueOf(this.f7697j), Double.valueOf(this.f7694g), Double.valueOf(this.f7695h), Float.valueOf(this.f7696i), Integer.valueOf(this.f7698k / 1000), Integer.valueOf(this.f7699l), Long.valueOf(this.f7692e));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 1, this.f7691b, false);
        u1.b.q(parcel, 2, this.f7692e);
        u1.b.u(parcel, 3, this.f7693f);
        u1.b.h(parcel, 4, this.f7694g);
        u1.b.h(parcel, 5, this.f7695h);
        u1.b.j(parcel, 6, this.f7696i);
        u1.b.m(parcel, 7, this.f7697j);
        u1.b.m(parcel, 8, this.f7698k);
        u1.b.m(parcel, 9, this.f7699l);
        u1.b.b(parcel, a7);
    }
}
