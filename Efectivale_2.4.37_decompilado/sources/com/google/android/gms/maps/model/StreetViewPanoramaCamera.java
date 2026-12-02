package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import p2.l;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class StreetViewPanoramaCamera extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = new l();

    /* renamed from: b, reason: collision with root package name */
    public final float f7967b;

    /* renamed from: e, reason: collision with root package name */
    public final float f7968e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7969f;

    /* renamed from: g, reason: collision with root package name */
    private final StreetViewPanoramaOrientation f7970g;

    public StreetViewPanoramaCamera(float f6, float f7, float f8) {
        float f9;
        boolean z6 = false;
        if (f7 >= -90.0f && f7 <= 90.0f) {
            z6 = true;
        }
        t1.e.b(z6, "Tilt needs to be between -90 and 90 inclusive: " + f7);
        this.f7967b = ((double) f6) <= 0.0d ? 0.0f : f6;
        this.f7968e = 0.0f + f7;
        if (f8 <= 0.0d) {
            f9 = (f8 % 360.0f) + 360.0f;
        } else {
            f9 = f8;
        }
        this.f7969f = f9 % 360.0f;
        StreetViewPanoramaOrientation.a aVar = new StreetViewPanoramaOrientation.a();
        aVar.c(f7);
        aVar.a(f8);
        this.f7970g = aVar.b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StreetViewPanoramaCamera)) {
            return false;
        }
        StreetViewPanoramaCamera streetViewPanoramaCamera = (StreetViewPanoramaCamera) obj;
        if (Float.floatToIntBits(this.f7967b) == Float.floatToIntBits(streetViewPanoramaCamera.f7967b) && Float.floatToIntBits(this.f7968e) == Float.floatToIntBits(streetViewPanoramaCamera.f7968e) && Float.floatToIntBits(this.f7969f) == Float.floatToIntBits(streetViewPanoramaCamera.f7969f)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Float.valueOf(this.f7967b), Float.valueOf(this.f7968e), Float.valueOf(this.f7969f));
    }

    public String toString() {
        return t1.d.c(this).a("zoom", Float.valueOf(this.f7967b)).a("tilt", Float.valueOf(this.f7968e)).a("bearing", Float.valueOf(this.f7969f)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.j(parcel, 2, this.f7967b);
        u1.b.j(parcel, 3, this.f7968e);
        u1.b.j(parcel, 4, this.f7969f);
        u1.b.b(parcel, a7);
    }
}
