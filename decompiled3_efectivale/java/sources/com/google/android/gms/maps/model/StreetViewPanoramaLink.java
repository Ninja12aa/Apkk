package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p2.m;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class StreetViewPanoramaLink extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaLink> CREATOR = new m();

    /* renamed from: b, reason: collision with root package name */
    public final String f7971b;

    /* renamed from: e, reason: collision with root package name */
    public final float f7972e;

    public StreetViewPanoramaLink(String str, float f6) {
        this.f7971b = str;
        this.f7972e = (((double) f6) <= 0.0d ? (f6 % 360.0f) + 360.0f : f6) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaLink)) {
            return false;
        }
        StreetViewPanoramaLink streetViewPanoramaLink = (StreetViewPanoramaLink) obj;
        if (this.f7971b.equals(streetViewPanoramaLink.f7971b) && Float.floatToIntBits(this.f7972e) == Float.floatToIntBits(streetViewPanoramaLink.f7972e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(this.f7971b, Float.valueOf(this.f7972e));
    }

    public String toString() {
        return t1.d.c(this).a("panoId", this.f7971b).a("bearing", Float.valueOf(this.f7972e)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.v(parcel, 2, this.f7971b, false);
        u1.b.j(parcel, 3, this.f7972e);
        u1.b.b(parcel, a7);
    }
}
