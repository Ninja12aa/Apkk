package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class VisibleRegion extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VisibleRegion> CREATOR = new p2.f();

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f8004b;

    /* renamed from: e, reason: collision with root package name */
    public final LatLng f8005e;

    /* renamed from: f, reason: collision with root package name */
    public final LatLng f8006f;

    /* renamed from: g, reason: collision with root package name */
    public final LatLng f8007g;

    /* renamed from: h, reason: collision with root package name */
    public final LatLngBounds f8008h;

    public VisibleRegion(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4, LatLngBounds latLngBounds) {
        this.f8004b = latLng;
        this.f8005e = latLng2;
        this.f8006f = latLng3;
        this.f8007g = latLng4;
        this.f8008h = latLngBounds;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisibleRegion)) {
            return false;
        }
        VisibleRegion visibleRegion = (VisibleRegion) obj;
        if (this.f8004b.equals(visibleRegion.f8004b) && this.f8005e.equals(visibleRegion.f8005e) && this.f8006f.equals(visibleRegion.f8006f) && this.f8007g.equals(visibleRegion.f8007g) && this.f8008h.equals(visibleRegion.f8008h)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(this.f8004b, this.f8005e, this.f8006f, this.f8007g, this.f8008h);
    }

    public String toString() {
        return t1.d.c(this).a("nearLeft", this.f8004b).a("nearRight", this.f8005e).a("farLeft", this.f8006f).a("farRight", this.f8007g).a("latLngBounds", this.f8008h).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, this.f8004b, i6, false);
        u1.b.t(parcel, 3, this.f8005e, i6, false);
        u1.b.t(parcel, 4, this.f8006f, i6, false);
        u1.b.t(parcel, 5, this.f8007g, i6, false);
        u1.b.t(parcel, 6, this.f8008h, i6, false);
        u1.b.b(parcel, a7);
    }
}
