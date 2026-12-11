package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.j3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0866j3 extends G2.a {
    public static final Parcelable.Creator<C0866j3> CREATOR = new C0856i3(1);

    /* renamed from: S, reason: collision with root package name */
    public final int f7392S;

    /* renamed from: T, reason: collision with root package name */
    public final String f7393T;

    /* renamed from: U, reason: collision with root package name */
    public final Intent f7394U;

    public C0866j3(int i5, String str, Intent intent) {
        this.f7392S = i5;
        this.f7393T = str;
        this.f7394U = intent;
    }

    public static C0866j3 a(Activity activity) {
        return new C0866j3(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0866j3)) {
            return false;
        }
        C0866j3 c0866j3 = (C0866j3) obj;
        return this.f7392S == c0866j3.f7392S && Objects.equals(this.f7393T, c0866j3.f7393T) && Objects.equals(this.f7394U, c0866j3.f7394U);
    }

    public final int hashCode() {
        return this.f7392S;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f7392S);
        AbstractC0359z.h(parcel, 2, this.f7393T);
        AbstractC0359z.g(parcel, 3, this.f7394U, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
