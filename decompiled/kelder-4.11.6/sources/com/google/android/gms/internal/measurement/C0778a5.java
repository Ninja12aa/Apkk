package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.internal.measurement.a5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0778a5 extends G2.a {
    public static final Parcelable.Creator<C0778a5> CREATOR = new C0856i3(8);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f7237S;

    public C0778a5(ArrayList arrayList) {
        this.f7237S = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0778a5) {
            return this.f7237S.equals(((C0778a5) obj).f7237S);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlagOverrides(");
        boolean z2 = true;
        for (Z4 z42 : this.f7237S) {
            if (!z2) {
                sb.append(", ");
            }
            z42.a(sb);
            z2 = false;
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.j(parcel, 2, this.f7237S);
        AbstractC0359z.m(parcel, l6);
    }
}
