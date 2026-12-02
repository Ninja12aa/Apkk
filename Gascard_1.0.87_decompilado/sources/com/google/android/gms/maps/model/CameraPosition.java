package com.google.android.gms.maps.model;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import io.sentry.util.q;
import java.util.Arrays;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class CameraPosition extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = new F(25);

    /* renamed from: H, reason: collision with root package name */
    public final LatLng f6957H;

    /* renamed from: L, reason: collision with root package name */
    public final float f6958L;

    /* renamed from: M, reason: collision with root package name */
    public final float f6959M;

    /* renamed from: Q, reason: collision with root package name */
    public final float f6960Q;

    public CameraPosition(LatLng latLng, float f2, float f6, float f7) {
        v.h("camera target must not be null.", latLng);
        boolean z3 = false;
        if (f6 >= 0.0f && f6 <= 90.0f) {
            z3 = true;
        }
        v.b(z3, "Tilt needs to be between 0 and 90 inclusive: %s", Float.valueOf(f6));
        this.f6957H = latLng;
        this.f6958L = f2;
        this.f6959M = f6 + 0.0f;
        this.f6960Q = (((double) f7) <= 0.0d ? (f7 % 360.0f) + 360.0f : f7) % 360.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraPosition)) {
            return false;
        }
        CameraPosition cameraPosition = (CameraPosition) obj;
        if (this.f6957H.equals(cameraPosition.f6957H) && Float.floatToIntBits(this.f6958L) == Float.floatToIntBits(cameraPosition.f6958L) && Float.floatToIntBits(this.f6959M) == Float.floatToIntBits(cameraPosition.f6959M) && Float.floatToIntBits(this.f6960Q) == Float.floatToIntBits(cameraPosition.f6960Q)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6957H, Float.valueOf(this.f6958L), Float.valueOf(this.f6959M), Float.valueOf(this.f6960Q)});
    }

    public final String toString() {
        q qVar = new q(this);
        qVar.n("target", this.f6957H);
        qVar.n("zoom", Float.valueOf(this.f6958L));
        qVar.n("tilt", Float.valueOf(this.f6959M));
        qVar.n("bearing", Float.valueOf(this.f6960Q));
        return qVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 2, this.f6957H, i6);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeFloat(this.f6958L);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeFloat(this.f6959M);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeFloat(this.f6960Q);
        AbstractC0332r8.m(parcel, l4);
    }
}
