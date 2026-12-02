package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final Calendar f9420b;

    /* renamed from: e, reason: collision with root package name */
    final int f9421e;

    /* renamed from: f, reason: collision with root package name */
    final int f9422f;

    /* renamed from: g, reason: collision with root package name */
    final int f9423g;

    /* renamed from: h, reason: collision with root package name */
    final int f9424h;

    /* renamed from: i, reason: collision with root package name */
    final long f9425i;

    /* renamed from: j, reason: collision with root package name */
    private String f9426j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.d(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i6) {
            return new Month[i6];
        }
    }

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar f6 = q.f(calendar);
        this.f9420b = f6;
        this.f9421e = f6.get(2);
        this.f9422f = f6.get(1);
        this.f9423g = f6.getMaximum(7);
        this.f9424h = f6.getActualMaximum(5);
        this.f9425i = f6.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Month d(int i6, int i7) {
        Calendar q6 = q.q();
        q6.set(1, i6);
        q6.set(2, i7);
        return new Month(q6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Month e(long j6) {
        Calendar q6 = q.q();
        q6.setTimeInMillis(j6);
        return new Month(q6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Month f() {
        return new Month(q.o());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f9420b.compareTo(month.f9420b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        if (this.f9421e == month.f9421e && this.f9422f == month.f9422f) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g(int i6) {
        int i7 = this.f9420b.get(7);
        if (i6 <= 0) {
            i6 = this.f9420b.getFirstDayOfWeek();
        }
        int i8 = i7 - i6;
        if (i8 < 0) {
            return i8 + this.f9423g;
        }
        return i8;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long h(int i6) {
        Calendar f6 = q.f(this.f9420b);
        f6.set(5, i6);
        return f6.getTimeInMillis();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f9421e), Integer.valueOf(this.f9422f)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i(long j6) {
        Calendar f6 = q.f(this.f9420b);
        f6.setTimeInMillis(j6);
        return f6.get(5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String j() {
        if (this.f9426j == null) {
            this.f9426j = h.l(this.f9420b.getTimeInMillis());
        }
        return this.f9426j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long k() {
        return this.f9420b.getTimeInMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Month l(int i6) {
        Calendar f6 = q.f(this.f9420b);
        f6.add(2, i6);
        return new Month(f6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n(Month month) {
        if (this.f9420b instanceof GregorianCalendar) {
            return ((month.f9422f - this.f9422f) * 12) + (month.f9421e - this.f9421e);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f9422f);
        parcel.writeInt(this.f9421e);
    }
}
