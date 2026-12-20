package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D9 extends p291s5.a {
    public static final Parcelable.Creator<D9> CREATOR = new E9();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f17356a;

    public D9(List list) {
        this.f17356a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof D9) {
            return this.f17356a.equals(((D9) obj).f17356a);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlagOverrides(");
        boolean z10 = true;
        for (B9 b10 : this.f17356a) {
            if (!z10) {
                sb2.append(", ");
            }
            b10.t(sb2);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.n(parcel, 2, this.f17356a);
        p291s5.c.q(iP, parcel);
    }
}
