package com.google.android.gms.maps.model;

import Q5.J;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p275r5.C3246o;
import p275r5.C3247p;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class CameraPosition extends p291s5.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<CameraPosition> CREATOR = new J();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f19440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19443d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LatLng f19444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f19445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f19446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f19447d;

        public a() {
        }

        public a(@NonNull CameraPosition cameraPosition) {
            C3247p.i(cameraPosition, "previous must not be null.");
            this.f19444a = cameraPosition.f19440a;
            this.f19445b = cameraPosition.f19441b;
            this.f19446c = cameraPosition.f19442c;
            this.f19447d = cameraPosition.f19443d;
        }
    }

    public CameraPosition(@NonNull LatLng latLng, float f10, float f11, float f12) {
        C3247p.i(latLng, "camera target must not be null.");
        boolean z10 = false;
        if (f11 >= 0.0f && f11 <= 90.0f) {
            z10 = true;
        }
        C3247p.c(z10, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f11));
        this.f19440a = latLng;
        this.f19441b = f10;
        this.f19442c = f11 + 0.0f;
        this.f19443d = (((double) f12) <= 0.0d ? (f12 % 360.0f) + 360.0f : f12) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        return this.f19440a.equals(cameraPosition.f19440a) && Float.floatToIntBits(this.f19441b) == Float.floatToIntBits(cameraPosition.f19441b) && Float.floatToIntBits(this.f19442c) == Float.floatToIntBits(cameraPosition.f19442c) && Float.floatToIntBits(this.f19443d) == Float.floatToIntBits(cameraPosition.f19443d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19440a, Float.valueOf(this.f19441b), Float.valueOf(this.f19442c), Float.valueOf(this.f19443d)});
    }

    @NonNull
    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(this.f19440a, "target");
        aVarB.a(Float.valueOf(this.f19441b), "zoom");
        aVarB.a(Float.valueOf(this.f19442c), "tilt");
        aVarB.a(Float.valueOf(this.f19443d), "bearing");
        return aVarB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.i(parcel, 2, this.f19440a, i10);
        c.o(parcel, 3, 4);
        parcel.writeFloat(this.f19441b);
        c.o(parcel, 4, 4);
        parcel.writeFloat(this.f19442c);
        c.o(parcel, 5, 4);
        parcel.writeFloat(this.f19443d);
        c.q(iP, parcel);
    }
}
