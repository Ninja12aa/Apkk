package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class Z4 extends G2.a {
    public static final Parcelable.Creator<Z4> CREATOR = new C0856i3(7);

    /* renamed from: S, reason: collision with root package name */
    public final String f7225S;

    /* renamed from: T, reason: collision with root package name */
    public final String f7226T;

    /* renamed from: U, reason: collision with root package name */
    public final Y4 f7227U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f7228V;

    public Z4(String str, String str2, Y4 y42, boolean z2) {
        this.f7225S = str;
        this.f7226T = str2;
        this.f7227U = y42;
        this.f7228V = z2;
    }

    public final void a(StringBuilder sb) {
        sb.append("FlagOverride(");
        sb.append(this.f7225S);
        sb.append(", ");
        sb.append(this.f7226T);
        sb.append(", ");
        this.f7227U.a(sb);
        sb.append(", ");
        sb.append(this.f7228V);
        sb.append(")");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z4)) {
            return false;
        }
        Z4 z42 = (Z4) obj;
        return AbstractC0823f0.b(this.f7225S, z42.f7225S) && AbstractC0823f0.b(this.f7226T, z42.f7226T) && AbstractC0823f0.b(this.f7227U, z42.f7227U) && this.f7228V == z42.f7228V;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        a(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f7225S);
        AbstractC0359z.h(parcel, 3, this.f7226T);
        AbstractC0359z.g(parcel, 4, this.f7227U, i5);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f7228V ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
