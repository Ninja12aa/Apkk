package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<CameraPosition> CREATOR = new p2.e();

    /* renamed from: b, reason: collision with root package name */
    public final LatLng f7882b;

    /* renamed from: e, reason: collision with root package name */
    public final float f7883e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7884f;

    /* renamed from: g, reason: collision with root package name */
    public final float f7885g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private LatLng f7886a;

        /* renamed from: b, reason: collision with root package name */
        private float f7887b;

        /* renamed from: c, reason: collision with root package name */
        private float f7888c;

        /* renamed from: d, reason: collision with root package name */
        private float f7889d;

        public a a(float f6) {
            this.f7889d = f6;
            return this;
        }

        public CameraPosition b() {
            return new CameraPosition(this.f7886a, this.f7887b, this.f7888c, this.f7889d);
        }

        public a c(LatLng latLng) {
            this.f7886a = (LatLng) t1.e.n(latLng, "location must not be null.");
            return this;
        }

        public a d(float f6) {
            this.f7888c = f6;
            return this;
        }

        public a e(float f6) {
            this.f7887b = f6;
            return this;
        }
    }

    public CameraPosition(LatLng latLng, float f6, float f7, float f8) {
        boolean z6;
        t1.e.n(latLng, "camera target must not be null.");
        if (f7 >= 0.0f && f7 <= 90.0f) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.c(z6, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f7));
        this.f7882b = latLng;
        this.f7883e = f6;
        this.f7884f = f7 + 0.0f;
        this.f7885g = (((double) f8) <= 0.0d ? (f8 % 360.0f) + 360.0f : f8) % 360.0f;
    }

    public static a t0() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        if (this.f7882b.equals(cameraPosition.f7882b) && Float.floatToIntBits(this.f7883e) == Float.floatToIntBits(cameraPosition.f7883e) && Float.floatToIntBits(this.f7884f) == Float.floatToIntBits(cameraPosition.f7884f) && Float.floatToIntBits(this.f7885g) == Float.floatToIntBits(cameraPosition.f7885g)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(this.f7882b, Float.valueOf(this.f7883e), Float.valueOf(this.f7884f), Float.valueOf(this.f7885g));
    }

    public String toString() {
        return t1.d.c(this).a("target", this.f7882b).a("zoom", Float.valueOf(this.f7883e)).a("tilt", Float.valueOf(this.f7884f)).a("bearing", Float.valueOf(this.f7885g)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, this.f7882b, i6, false);
        u1.b.j(parcel, 3, this.f7883e);
        u1.b.j(parcel, 4, this.f7884f);
        u1.b.j(parcel, 5, this.f7885g);
        u1.b.b(parcel, a7);
    }
}
