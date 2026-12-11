package com.google.android.gms.maps.model;

import B.C0009c0;
import F2.C;
import G2.a;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import b3.j;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class CameraPosition extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new j(5);

    /* renamed from: S, reason: collision with root package name */
    public final LatLng f8009S;

    /* renamed from: T, reason: collision with root package name */
    public final float f8010T;

    /* renamed from: U, reason: collision with root package name */
    public final float f8011U;

    /* renamed from: V, reason: collision with root package name */
    public final float f8012V;

    public CameraPosition(LatLng latLng, float f6, float f7, float f8) {
        C.i(latLng, "camera target must not be null.");
        boolean z2 = false;
        if (f7 >= 0.0f && f7 <= 90.0f) {
            z2 = true;
        }
        C.c(z2, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f7));
        this.f8009S = latLng;
        this.f8010T = f6;
        this.f8011U = f7 + 0.0f;
        this.f8012V = (((double) f8) <= 0.0d ? (f8 % 360.0f) + 360.0f : f8) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f8009S.equals(cameraPosition.f8009S) && Float.floatToIntBits(this.f8010T) == Float.floatToIntBits(cameraPosition.f8010T) && Float.floatToIntBits(this.f8011U) == Float.floatToIntBits(cameraPosition.f8011U) && Float.floatToIntBits(this.f8012V) == Float.floatToIntBits(cameraPosition.f8012V);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8009S, Float.valueOf(this.f8010T), Float.valueOf(this.f8011U), Float.valueOf(this.f8012V)});
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(this.f8009S, "target");
        c0009c0.l(Float.valueOf(this.f8010T), "zoom");
        c0009c0.l(Float.valueOf(this.f8011U), "tilt");
        c0009c0.l(Float.valueOf(this.f8012V), "bearing");
        return c0009c0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 2, this.f8009S, i5);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeFloat(this.f8010T);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeFloat(this.f8011U);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeFloat(this.f8012V);
        AbstractC0359z.m(parcel, l6);
    }
}
