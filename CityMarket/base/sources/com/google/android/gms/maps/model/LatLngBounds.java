package com.google.android.gms.maps.model;

import Q5.X;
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
public final class LatLngBounds extends p291s5.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new X();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LatLng f19450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LatLng f19451b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f19452a = Double.POSITIVE_INFINITY;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f19453b = Double.NEGATIVE_INFINITY;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f19454c = Double.NaN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f19455d = Double.NaN;

        @NonNull
        public final LatLngBounds a() {
            C3247p.j("no included points", !Double.isNaN(this.f19454c));
            return new LatLngBounds(new LatLng(this.f19452a, this.f19454c), new LatLng(this.f19453b, this.f19455d));
        }

        @NonNull
        public final void b(@NonNull LatLng latLng) {
            C3247p.i(latLng, "point must not be null");
            double d10 = this.f19452a;
            double d11 = latLng.f19448a;
            this.f19452a = Math.min(d10, d11);
            this.f19453b = Math.max(this.f19453b, d11);
            boolean zIsNaN = Double.isNaN(this.f19454c);
            double d12 = latLng.f19449b;
            if (zIsNaN) {
                this.f19454c = d12;
                this.f19455d = d12;
                return;
            }
            double d13 = this.f19454c;
            double d14 = this.f19455d;
            if (d13 <= d14) {
                if (d13 <= d12 && d12 <= d14) {
                    return;
                }
            } else if (d13 <= d12 || d12 <= d14) {
                return;
            }
            Parcelable.Creator<LatLngBounds> creator = LatLngBounds.CREATOR;
            if (((d13 - d12) + 360.0d) % 360.0d < ((d12 - d14) + 360.0d) % 360.0d) {
                this.f19454c = d12;
            } else {
                this.f19455d = d12;
            }
        }
    }

    public LatLngBounds(@NonNull LatLng latLng, @NonNull LatLng latLng2) {
        C3247p.i(latLng, "southwest must not be null.");
        C3247p.i(latLng2, "northeast must not be null.");
        double d10 = latLng.f19448a;
        Double dValueOf = Double.valueOf(d10);
        double d11 = latLng2.f19448a;
        C3247p.c(d11 >= d10, "southern latitude exceeds northern latitude (%s > %s)", dValueOf, Double.valueOf(d11));
        this.f19450a = latLng;
        this.f19451b = latLng2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        return this.f19450a.equals(latLngBounds.f19450a) && this.f19451b.equals(latLngBounds.f19451b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19450a, this.f19451b});
    }

    public final boolean t(@NonNull LatLng latLng) {
        C3247p.i(latLng, "point must not be null.");
        LatLng latLng2 = this.f19450a;
        double d10 = latLng2.f19448a;
        double d11 = latLng.f19448a;
        if (d10 > d11) {
            return false;
        }
        LatLng latLng3 = this.f19451b;
        if (d11 > latLng3.f19448a) {
            return false;
        }
        double d12 = latLng2.f19449b;
        double d13 = latLng3.f19449b;
        double d14 = latLng.f19449b;
        if (d12 <= d13) {
            return d12 <= d14 && d14 <= d13;
        }
        return d12 <= d14 || d14 <= d13;
    }

    @NonNull
    public final String toString() {
        C3246o.a aVarB = C3246o.b(this);
        aVarB.a(this.f19450a, "southwest");
        aVarB.a(this.f19451b, "northeast");
        return aVarB.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.i(parcel, 2, this.f19450a, i10);
        c.i(parcel, 3, this.f19451b, i10);
        c.q(iP, parcel);
    }
}
