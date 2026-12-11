package com.google.android.gms.maps.model;

import G2.a;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import b3.j;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* loaded from: classes.dex */
public final class LatLng extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new j(16);

    /* renamed from: S, reason: collision with root package name */
    public final double f8013S;

    /* renamed from: T, reason: collision with root package name */
    public final double f8014T;

    public LatLng(double d4, double d6) {
        if (d6 < -180.0d || d6 >= 180.0d) {
            this.f8014T = ((((d6 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        } else {
            this.f8014T = d6;
        }
        this.f8013S = Math.max(-90.0d, Math.min(90.0d, d4));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        return Double.doubleToLongBits(this.f8013S) == Double.doubleToLongBits(latLng.f8013S) && Double.doubleToLongBits(this.f8014T) == Double.doubleToLongBits(latLng.f8014T);
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f8013S);
        long j = doubleToLongBits ^ (doubleToLongBits >>> 32);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f8014T);
        return ((((int) j) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "lat/lng: (" + this.f8013S + "," + this.f8014T + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 8);
        parcel.writeDouble(this.f8013S);
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeDouble(this.f8014T);
        AbstractC0359z.m(parcel, l6);
    }
}
