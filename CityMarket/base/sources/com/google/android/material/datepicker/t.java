package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: compiled from: Month.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Comparable<t>, Parcelable {
    public static final Parcelable.Creator<t> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Calendar f19981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f19987g;

    /* JADX INFO: compiled from: Month.java */
    public class a implements Parcelable.Creator<t> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        public final t createFromParcel(@NonNull Parcel parcel) {
            return t.a(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public final t[] newArray(int i10) {
            return new t[i10];
        }
    }

    private t(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarC = C.c(calendar);
        this.f19981a = calendarC;
        this.f19982b = calendarC.get(2);
        this.f19983c = calendarC.get(1);
        this.f19984d = calendarC.getMaximum(7);
        this.f19985e = calendarC.getActualMaximum(5);
        this.f19986f = calendarC.getTimeInMillis();
    }

    @NonNull
    public static t a(int i10, int i11) {
        Calendar calendarE = C.e(null);
        calendarE.set(1, i10);
        calendarE.set(2, i11);
        return new t(calendarE);
    }

    @NonNull
    public static t d(long j10) {
        Calendar calendarE = C.e(null);
        calendarE.setTimeInMillis(j10);
        return new t(calendarE);
    }

    @NonNull
    public static t f() {
        return new t(C.d());
    }

    @Override // java.lang.Comparable
    public final int compareTo(@NonNull t tVar) {
        return this.f19981a.compareTo(tVar.f19981a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f19982b == tVar.f19982b && this.f19983c == tVar.f19983c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f19982b), Integer.valueOf(this.f19983c)});
    }

    @NonNull
    public final String j() {
        if (this.f19987g == null) {
            this.f19987g = C.b("yMMMM", Locale.getDefault()).format(new Date(this.f19981a.getTimeInMillis()));
        }
        return this.f19987g;
    }

    @NonNull
    public final t k(int i10) {
        Calendar calendarC = C.c(this.f19981a);
        calendarC.add(2, i10);
        return new t(calendarC);
    }

    public final int l(@NonNull t tVar) {
        if (!(this.f19981a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (tVar.f19982b - this.f19982b) + ((tVar.f19983c - this.f19983c) * 12);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f19983c);
        parcel.writeInt(this.f19982b);
    }
}
