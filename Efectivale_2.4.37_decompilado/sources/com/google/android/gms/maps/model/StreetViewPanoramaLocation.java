package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p2.n;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class StreetViewPanoramaLocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaLocation> CREATOR = new n();

    /* renamed from: b, reason: collision with root package name */
    public final StreetViewPanoramaLink[] f7973b;

    /* renamed from: e, reason: collision with root package name */
    public final LatLng f7974e;

    /* renamed from: f, reason: collision with root package name */
    public final String f7975f;

    public StreetViewPanoramaLocation(StreetViewPanoramaLink[] streetViewPanoramaLinkArr, LatLng latLng, String str) {
        this.f7973b = streetViewPanoramaLinkArr;
        this.f7974e = latLng;
        this.f7975f = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLocation)) {
            return false;
        }
        StreetViewPanoramaLocation streetViewPanoramaLocation = (StreetViewPanoramaLocation) obj;
        if (this.f7975f.equals(streetViewPanoramaLocation.f7975f) && this.f7974e.equals(streetViewPanoramaLocation.f7974e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(this.f7974e, this.f7975f);
    }

    public String toString() {
        return t1.d.c(this).a("panoId", this.f7975f).a("position", this.f7974e.toString()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.y(parcel, 2, this.f7973b, i6, false);
        u1.b.t(parcel, 3, this.f7974e, i6, false);
        u1.b.v(parcel, 4, this.f7975f, false);
        u1.b.b(parcel, a7);
    }
}
