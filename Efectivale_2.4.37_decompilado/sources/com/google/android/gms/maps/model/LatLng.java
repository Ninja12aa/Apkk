package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class LatLng extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<LatLng> CREATOR = new p2.h();

    /* renamed from: b, reason: collision with root package name */
    public final double f7919b;

    /* renamed from: e, reason: collision with root package name */
    public final double f7920e;

    public LatLng(double d6, double d7) {
        if (d7 >= -180.0d && d7 < 180.0d) {
            this.f7920e = d7;
        } else {
            this.f7920e = ((((d7 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
        }
        this.f7919b = Math.max(-90.0d, Math.min(90.0d, d6));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLng)) {
            return false;
        }
        LatLng latLng = (LatLng) obj;
        if (Double.doubleToLongBits(this.f7919b) == Double.doubleToLongBits(latLng.f7919b) && Double.doubleToLongBits(this.f7920e) == Double.doubleToLongBits(latLng.f7920e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f7919b);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f7920e);
        return ((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
    }

    public String toString() {
        return "lat/lng: (" + this.f7919b + "," + this.f7920e + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.h(parcel, 2, this.f7919b);
        u1.b.h(parcel, 3, this.f7920e);
        u1.b.b(parcel, a7);
    }
}
