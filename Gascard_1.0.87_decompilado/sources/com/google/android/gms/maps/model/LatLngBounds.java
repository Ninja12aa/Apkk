package com.google.android.gms.maps.model;

import O2.AbstractC0332r8;
import W2.E;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import io.sentry.util.q;
import java.util.Arrays;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class LatLngBounds extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<LatLngBounds> CREATOR = new E(4);

    /* renamed from: H, reason: collision with root package name */
    public final LatLng f6963H;

    /* renamed from: L, reason: collision with root package name */
    public final LatLng f6964L;

    public LatLngBounds(LatLng latLng, LatLng latLng2) {
        boolean z3;
        v.h("southwest must not be null.", latLng);
        v.h("northeast must not be null.", latLng2);
        double d6 = latLng2.f6961H;
        double d7 = latLng.f6961H;
        Object[] objArr = {Double.valueOf(d7), Double.valueOf(d6)};
        if (d6 >= d7) {
            z3 = true;
        } else {
            z3 = false;
        }
        v.b(z3, "southern latitude exceeds northern latitude (%s > %s)", objArr);
        this.f6963H = latLng;
        this.f6964L = latLng2;
    }

    public final boolean b(LatLng latLng) {
        v.h("point must not be null.", latLng);
        double d6 = latLng.f6961H;
        LatLng latLng2 = this.f6963H;
        if (latLng2.f6961H <= d6) {
            LatLng latLng3 = this.f6964L;
            if (d6 <= latLng3.f6961H) {
                double d7 = latLng.f6962L;
                double d8 = latLng2.f6962L;
                double d9 = latLng3.f6962L;
                if (d8 <= d9) {
                    if (d8 <= d7 && d7 <= d9) {
                        return true;
                    }
                    return false;
                }
                if (d8 <= d7 || d7 <= d9) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LatLngBounds)) {
            return false;
        }
        LatLngBounds latLngBounds = (LatLngBounds) obj;
        if (this.f6963H.equals(latLngBounds.f6963H) && this.f6964L.equals(latLngBounds.f6964L)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f6963H, this.f6964L});
    }

    public final String toString() {
        q qVar = new q(this);
        qVar.n("southwest", this.f6963H);
        qVar.n("northeast", this.f6964L);
        return qVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 2, this.f6963H, i6);
        AbstractC0332r8.f(parcel, 3, this.f6964L, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
