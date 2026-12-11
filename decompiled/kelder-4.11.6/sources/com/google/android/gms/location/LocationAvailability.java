package com.google.android.gms.location;

import G2.a;
import U2.x;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import b3.l;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class LocationAvailability extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new x(25);

    /* renamed from: S, reason: collision with root package name */
    public final int f7968S;

    /* renamed from: T, reason: collision with root package name */
    public final int f7969T;

    /* renamed from: U, reason: collision with root package name */
    public final long f7970U;

    /* renamed from: V, reason: collision with root package name */
    public final int f7971V;

    /* renamed from: W, reason: collision with root package name */
    public final l[] f7972W;

    public LocationAvailability(int i5, int i6, int i7, long j, l[] lVarArr) {
        this.f7971V = i5 < 1000 ? 0 : 1000;
        this.f7968S = i6;
        this.f7969T = i7;
        this.f7970U = j;
        this.f7972W = lVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f7968S == locationAvailability.f7968S && this.f7969T == locationAvailability.f7969T && this.f7970U == locationAvailability.f7970U && this.f7971V == locationAvailability.f7971V && Arrays.equals(this.f7972W, locationAvailability.f7972W)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7971V)});
    }

    public final String toString() {
        boolean z2 = this.f7971V < 1000;
        StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(z2);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f7968S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f7969T);
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeLong(this.f7970U);
        AbstractC0359z.k(parcel, 4, 4);
        int i6 = this.f7971V;
        parcel.writeInt(i6);
        AbstractC0359z.i(parcel, 5, this.f7972W, i5);
        int i7 = i6 >= 1000 ? 0 : 1;
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(i7);
        AbstractC0359z.m(parcel, l6);
    }
}
