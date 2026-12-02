package com.google.android.gms.location;

import O2.AbstractC0332r8;
import T2.h;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class LocationAvailability extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new F(17);

    /* renamed from: H, reason: collision with root package name */
    public final int f6917H;

    /* renamed from: L, reason: collision with root package name */
    public final int f6918L;

    /* renamed from: M, reason: collision with root package name */
    public final long f6919M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f6920Q;

    /* renamed from: X, reason: collision with root package name */
    public final h[] f6921X;

    public LocationAvailability(int i6, int i7, int i8, long j, h[] hVarArr) {
        this.f6920Q = i6 < 1000 ? 0 : 1000;
        this.f6917H = i7;
        this.f6918L = i8;
        this.f6919M = j;
        this.f6921X = hVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f6917H == locationAvailability.f6917H && this.f6918L == locationAvailability.f6918L && this.f6919M == locationAvailability.f6919M && this.f6920Q == locationAvailability.f6920Q && Arrays.equals(this.f6921X, locationAvailability.f6921X)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6920Q)});
    }

    public final String toString() {
        boolean z3;
        if (this.f6920Q < 1000) {
            z3 = true;
        } else {
            z3 = false;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(z3).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(z3);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = 1;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6917H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f6918L);
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeLong(this.f6919M);
        AbstractC0332r8.k(parcel, 4, 4);
        int i8 = this.f6920Q;
        parcel.writeInt(i8);
        AbstractC0332r8.i(parcel, 5, this.f6921X, i6);
        if (i8 >= 1000) {
            i7 = 0;
        }
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.m(parcel, l4);
    }
}
