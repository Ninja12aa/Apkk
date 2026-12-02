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
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new p2.g();

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f7921b;

    /* renamed from: e, reason: collision with root package name */
    public final LatLng f7922e;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        boolean z6;
        t1.e.n(latLng, "southwest must not be null.");
        t1.e.n(latLng2, "northeast must not be null.");
        double d6 = latLng2.f7919b;
        double d7 = latLng.f7919b;
        if (d6 >= d7) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.c(z6, "southern latitude exceeds northern latitude (%s > %s)", Double.valueOf(d7), Double.valueOf(latLng2.f7919b));
        this.f7921b = latLng;
        this.f7922e = latLng2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        if (this.f7921b.equals(latLngBounds.f7921b) && this.f7922e.equals(latLngBounds.f7922e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(this.f7921b, this.f7922e);
    }

    public String toString() {
        return t1.d.c(this).a("southwest", this.f7921b).a("northeast", this.f7922e).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, this.f7921b, i6, false);
        u1.b.t(parcel, 3, this.f7922e, i6, false);
        u1.b.b(parcel, a7);
    }
}
