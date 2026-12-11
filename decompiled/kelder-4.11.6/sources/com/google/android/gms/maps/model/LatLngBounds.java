package com.google.android.gms.maps.model;

import B.C0009c0;
import F2.C;
import G2.a;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import b3.j;
import com.google.android.gms.common.internal.ReflectedParcelable;
import e3.m;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class LatLngBounds extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new j(15);

    /* renamed from: S, reason: collision with root package name */
    public final LatLng f8015S;

    /* renamed from: T, reason: collision with root package name */
    public final LatLng f8016T;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        C.i(latLng, "southwest must not be null.");
        C.i(latLng2, "northeast must not be null.");
        double d4 = latLng.f8013S;
        Double valueOf = Double.valueOf(d4);
        double d6 = latLng2.f8013S;
        C.c(d6 >= d4, "southern latitude exceeds northern latitude (%s > %s)", valueOf, Double.valueOf(d6));
        this.f8015S = latLng;
        this.f8016T = latLng2;
    }

    public static m a() {
        m mVar = new m();
        mVar.f8672a = Double.POSITIVE_INFINITY;
        mVar.f8673b = Double.NEGATIVE_INFINITY;
        mVar.f8674c = Double.NaN;
        mVar.f8675d = Double.NaN;
        return mVar;
    }

    public final boolean b(LatLng latLng) {
        C.i(latLng, "point must not be null.");
        LatLng latLng2 = this.f8015S;
        double d4 = latLng2.f8013S;
        double d6 = latLng.f8013S;
        if (d4 > d6) {
            return false;
        }
        LatLng latLng3 = this.f8016T;
        if (d6 > latLng3.f8013S) {
            return false;
        }
        double d7 = latLng2.f8014T;
        double d8 = latLng3.f8014T;
        double d9 = latLng.f8014T;
        return d7 <= d8 ? d7 <= d9 && d9 <= d8 : d7 <= d9 || d9 <= d8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f8015S.equals(latLngBounds.f8015S) && this.f8016T.equals(latLngBounds.f8016T);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8015S, this.f8016T});
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(this.f8015S, "southwest");
        c0009c0.l(this.f8016T, "northeast");
        return c0009c0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 2, this.f8015S, i5);
        AbstractC0359z.g(parcel, 3, this.f8016T, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
