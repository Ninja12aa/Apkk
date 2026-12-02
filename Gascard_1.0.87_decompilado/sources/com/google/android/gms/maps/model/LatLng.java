package com.google.android.gms.maps.model;

import O2.AbstractC0332r8;
import W2.E;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class LatLng extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLng> CREATOR = new E(5);

    /* renamed from: H, reason: collision with root package name */
    public final double f6961H;

    /* renamed from: L, reason: collision with root package name */
    public final double f6962L;

    public LatLng(double d6, double d7) {
        if (d7 >= -180.0d && d7 < 180.0d) {
            this.f6962L = d7;
        } else {
            this.f6962L = ((((d7 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        }
        this.f6961H = Math.max(-90.0d, Math.min(90.0d, d6));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        if (Double.doubleToLongBits(this.f6961H) == Double.doubleToLongBits(latLng.f6961H) && Double.doubleToLongBits(this.f6962L) == Double.doubleToLongBits(latLng.f6962L)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f6961H);
        long j = doubleToLongBits ^ (doubleToLongBits >>> 32);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f6962L);
        return ((((int) j) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public final String toString() {
        return "lat/lng: (" + this.f6961H + "," + this.f6962L + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 2, 8);
        parcel.writeDouble(this.f6961H);
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeDouble(this.f6962L);
        AbstractC0332r8.m(parcel, l4);
    }
}
