package com.google.android.gms.common.api;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import n2.C1483f;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Scope extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new C1483f(13);

    /* renamed from: H, reason: collision with root package name */
    public final int f6529H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6530L;

    public Scope(int i6, String str) {
        v.e(str, "scopeUri must not be null or empty");
        this.f6529H = i6;
        this.f6530L = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f6530L.equals(((Scope) obj).f6530L);
    }

    public final int hashCode() {
        return this.f6530L.hashCode();
    }

    public final String toString() {
        return this.f6530L;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6529H);
        AbstractC0332r8.g(parcel, 2, this.f6530L);
        AbstractC0332r8.m(parcel, l4);
    }
}
