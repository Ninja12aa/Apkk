package com.google.android.gms.location;

import N5.o;
import N5.v;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class LocationAvailability extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v[] f19386e;

    static {
        new LocationAvailability(0, 1, 1, 0L, null, true);
        new LocationAvailability(1000, 1, 1, 0L, null, false);
        CREATOR = new o();
    }

    public LocationAvailability(int i10, int i11, int i12, long j10, v[] vVarArr, boolean z10) {
        this.f19385d = i10 < 1000 ? 0 : 1000;
        this.f19382a = i11;
        this.f19383b = i12;
        this.f19384c = j10;
        this.f19386e = vVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f19382a == locationAvailability.f19382a && this.f19383b == locationAvailability.f19383b && this.f19384c == locationAvailability.f19384c && this.f19385d == locationAvailability.f19385d && Arrays.equals(this.f19386e, locationAvailability.f19386e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19385d)});
    }

    @NonNull
    public final String toString() {
        boolean z10 = this.f19385d < 1000;
        StringBuilder sb2 = new StringBuilder(String.valueOf(z10).length() + 22);
        sb2.append("LocationAvailability[");
        sb2.append(z10);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f19382a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f19383b);
        c.o(parcel, 3, 8);
        parcel.writeLong(this.f19384c);
        c.o(parcel, 4, 4);
        int i11 = this.f19385d;
        parcel.writeInt(i11);
        c.m(parcel, 5, this.f19386e, i10);
        int i12 = i11 >= 1000 ? 0 : 1;
        c.o(parcel, 6, 4);
        parcel.writeInt(i12);
        c.q(iP, parcel);
    }
}
