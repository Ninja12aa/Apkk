package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import p2.o;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class StreetViewPanoramaOrientation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaOrientation> CREATOR = new o();

    /* renamed from: b, reason: collision with root package name */
    public final float f7976b;

    /* renamed from: e, reason: collision with root package name */
    public final float f7977e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public float f7978a;

        /* renamed from: b, reason: collision with root package name */
        public float f7979b;

        public a a(float f6) {
            this.f7978a = f6;
            return this;
        }

        public StreetViewPanoramaOrientation b() {
            return new StreetViewPanoramaOrientation(this.f7979b, this.f7978a);
        }

        public a c(float f6) {
            this.f7979b = f6;
            return this;
        }
    }

    public StreetViewPanoramaOrientation(float f6, float f7) {
        boolean z6 = false;
        if (f6 >= -90.0f && f6 <= 90.0f) {
            z6 = true;
        }
        t1.e.b(z6, "Tilt needs to be between -90 and 90 inclusive: " + f6);
        this.f7976b = f6 + 0.0f;
        this.f7977e = (((double) f7) <= 0.0d ? (f7 % 360.0f) + 360.0f : f7) % 360.0f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaOrientation)) {
            return false;
        }
        StreetViewPanoramaOrientation streetViewPanoramaOrientation = (StreetViewPanoramaOrientation) obj;
        if (Float.floatToIntBits(this.f7976b) == Float.floatToIntBits(streetViewPanoramaOrientation.f7976b) && Float.floatToIntBits(this.f7977e) == Float.floatToIntBits(streetViewPanoramaOrientation.f7977e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Float.valueOf(this.f7976b), Float.valueOf(this.f7977e));
    }

    public String toString() {
        return t1.d.c(this).a("tilt", Float.valueOf(this.f7976b)).a("bearing", Float.valueOf(this.f7977e)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.j(parcel, 2, this.f7976b);
        u1.b.j(parcel, 3, this.f7977e);
        u1.b.b(parcel, a7);
    }
}
