package com.google.android.gms.common.api;

import F2.C;
import G2.a;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import e3.H;

/* loaded from: classes.dex */
public final class Scope extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new H(4);

    /* renamed from: S, reason: collision with root package name */
    public final int f6716S;

    /* renamed from: T, reason: collision with root package name */
    public final String f6717T;

    public Scope(int i5, String str) {
        C.f(str, "scopeUri must not be null or empty");
        this.f6716S = i5;
        this.f6717T = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f6717T.equals(((Scope) obj).f6717T);
    }

    public final int hashCode() {
        return this.f6717T.hashCode();
    }

    public final String toString() {
        return this.f6717T;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f6716S);
        AbstractC0359z.h(parcel, 2, this.f6717T);
        AbstractC0359z.m(parcel, l6);
    }
}
