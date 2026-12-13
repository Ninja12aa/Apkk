package com.google.android.gms.common.api;

import X4.I;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class Scope extends AbstractC1390a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new I(18);

    /* renamed from: a, reason: collision with root package name */
    public final int f9972a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9973b;

    public Scope(int i9, String str) {
        D.e(str, "scopeUri must not be null or empty");
        this.f9972a = i9;
        this.f9973b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f9973b.equals(((Scope) obj).f9973b);
    }

    public final int hashCode() {
        return this.f9973b.hashCode();
    }

    public final String toString() {
        return this.f9973b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f9972a);
        p8.a.L(parcel, 2, this.f9973b, false);
        p8.a.S(R8, parcel);
    }
}
