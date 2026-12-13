package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class o implements Comparable, Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new n(0);

    /* renamed from: a, reason: collision with root package name */
    public final Calendar f10427a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10428b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10429c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10430d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10431e;

    /* renamed from: f, reason: collision with root package name */
    public final long f10432f;

    /* renamed from: t, reason: collision with root package name */
    public String f10433t;

    public o(Calendar calendar) {
        calendar.set(5, 1);
        Calendar a2 = w.a(calendar);
        this.f10427a = a2;
        this.f10428b = a2.get(2);
        this.f10429c = a2.get(1);
        this.f10430d = a2.getMaximum(7);
        this.f10431e = a2.getActualMaximum(5);
        this.f10432f = a2.getTimeInMillis();
    }

    public static o a(int i9, int i10) {
        Calendar c3 = w.c(null);
        c3.set(1, i9);
        c3.set(2, i10);
        return new o(c3);
    }

    public static o b(long j9) {
        Calendar c3 = w.c(null);
        c3.setTimeInMillis(j9);
        return new o(c3);
    }

    public final String c() {
        if (this.f10433t == null) {
            long timeInMillis = this.f10427a.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = w.f10447a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.f10433t = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.f10433t;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f10427a.compareTo(((o) obj).f10427a);
    }

    public final int d(o oVar) {
        if (!(this.f10427a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (oVar.f10428b - this.f10428b) + ((oVar.f10429c - this.f10429c) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f10428b == oVar.f10428b && this.f10429c == oVar.f10429c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10428b), Integer.valueOf(this.f10429c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f10429c);
        parcel.writeInt(this.f10428b);
    }
}
