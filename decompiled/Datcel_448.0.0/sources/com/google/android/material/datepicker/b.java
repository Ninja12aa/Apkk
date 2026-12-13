package com.google.android.material.datepicker;

import X4.I;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new I(28);

    /* renamed from: a, reason: collision with root package name */
    public final o f10364a;

    /* renamed from: b, reason: collision with root package name */
    public final o f10365b;

    /* renamed from: c, reason: collision with root package name */
    public final d f10366c;

    /* renamed from: d, reason: collision with root package name */
    public final o f10367d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10368e;

    /* renamed from: f, reason: collision with root package name */
    public final int f10369f;

    /* renamed from: t, reason: collision with root package name */
    public final int f10370t;

    public b(o oVar, o oVar2, d dVar, o oVar3, int i9) {
        Objects.requireNonNull(oVar, "start cannot be null");
        Objects.requireNonNull(oVar2, "end cannot be null");
        Objects.requireNonNull(dVar, "validator cannot be null");
        this.f10364a = oVar;
        this.f10365b = oVar2;
        this.f10367d = oVar3;
        this.f10368e = i9;
        this.f10366c = dVar;
        if (oVar3 != null && oVar.f10427a.compareTo(oVar3.f10427a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (oVar3 != null && oVar3.f10427a.compareTo(oVar2.f10427a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i9 < 0 || i9 > w.c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f10370t = oVar.d(oVar2) + 1;
        this.f10369f = (oVar2.f10429c - oVar.f10429c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10364a.equals(bVar.f10364a) && this.f10365b.equals(bVar.f10365b) && Objects.equals(this.f10367d, bVar.f10367d) && this.f10368e == bVar.f10368e && this.f10366c.equals(bVar.f10366c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10364a, this.f10365b, this.f10367d, Integer.valueOf(this.f10368e), this.f10366c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f10364a, 0);
        parcel.writeParcelable(this.f10365b, 0);
        parcel.writeParcelable(this.f10367d, 0);
        parcel.writeParcelable(this.f10366c, 0);
        parcel.writeInt(this.f10368e);
    }
}
