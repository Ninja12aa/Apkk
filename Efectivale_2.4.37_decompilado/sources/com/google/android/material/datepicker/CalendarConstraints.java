package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final Month f9344b;

    /* renamed from: e, reason: collision with root package name */
    private final Month f9345e;

    /* renamed from: f, reason: collision with root package name */
    private final DateValidator f9346f;

    /* renamed from: g, reason: collision with root package name */
    private Month f9347g;

    /* renamed from: h, reason: collision with root package name */
    private final int f9348h;

    /* renamed from: i, reason: collision with root package name */
    private final int f9349i;

    /* renamed from: j, reason: collision with root package name */
    private final int f9350j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface DateValidator extends Parcelable {
        boolean T(long j6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i6) {
            return new CalendarConstraints[i6];
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: f, reason: collision with root package name */
        static final long f9351f = q.a(Month.d(1900, 0).f9425i);

        /* renamed from: g, reason: collision with root package name */
        static final long f9352g = q.a(Month.d(2100, 11).f9425i);

        /* renamed from: a, reason: collision with root package name */
        private long f9353a;

        /* renamed from: b, reason: collision with root package name */
        private long f9354b;

        /* renamed from: c, reason: collision with root package name */
        private Long f9355c;

        /* renamed from: d, reason: collision with root package name */
        private int f9356d;

        /* renamed from: e, reason: collision with root package name */
        private DateValidator f9357e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(CalendarConstraints calendarConstraints) {
            this.f9353a = f9351f;
            this.f9354b = f9352g;
            this.f9357e = DateValidatorPointForward.a(Long.MIN_VALUE);
            this.f9353a = calendarConstraints.f9344b.f9425i;
            this.f9354b = calendarConstraints.f9345e.f9425i;
            this.f9355c = Long.valueOf(calendarConstraints.f9347g.f9425i);
            this.f9356d = calendarConstraints.f9348h;
            this.f9357e = calendarConstraints.f9346f;
        }

        public CalendarConstraints a() {
            Month e6;
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f9357e);
            Month e7 = Month.e(this.f9353a);
            Month e8 = Month.e(this.f9354b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l6 = this.f9355c;
            if (l6 == null) {
                e6 = null;
            } else {
                e6 = Month.e(l6.longValue());
            }
            return new CalendarConstraints(e7, e8, dateValidator, e6, this.f9356d, null);
        }

        public b b(long j6) {
            this.f9355c = Long.valueOf(j6);
            return this;
        }
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i6, a aVar) {
        this(month, month2, dateValidator, month3, i6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        if (this.f9344b.equals(calendarConstraints.f9344b) && this.f9345e.equals(calendarConstraints.f9345e) && androidx.core.util.b.a(this.f9347g, calendarConstraints.f9347g) && this.f9348h == calendarConstraints.f9348h && this.f9346f.equals(calendarConstraints.f9346f)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Month h(Month month) {
        if (month.compareTo(this.f9344b) < 0) {
            return this.f9344b;
        }
        if (month.compareTo(this.f9345e) > 0) {
            return this.f9345e;
        }
        return month;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9344b, this.f9345e, this.f9347g, Integer.valueOf(this.f9348h), this.f9346f});
    }

    public DateValidator i() {
        return this.f9346f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Month j() {
        return this.f9345e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f9348h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l() {
        return this.f9350j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Month n() {
        return this.f9347g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Month o() {
        return this.f9344b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int p() {
        return this.f9349i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q(long j6) {
        if (this.f9344b.h(1) <= j6) {
            Month month = this.f9345e;
            if (j6 <= month.h(month.f9424h)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeParcelable(this.f9344b, 0);
        parcel.writeParcelable(this.f9345e, 0);
        parcel.writeParcelable(this.f9347g, 0);
        parcel.writeParcelable(this.f9346f, 0);
        parcel.writeInt(this.f9348h);
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i6) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f9344b = month;
        this.f9345e = month2;
        this.f9347g = month3;
        this.f9348h = i6;
        this.f9346f = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i6 >= 0 && i6 <= q.q().getMaximum(7)) {
            this.f9350j = month.n(month2) + 1;
            this.f9349i = (month2.f9422f - month.f9422f) + 1;
            return;
        }
        throw new IllegalArgumentException("firstDayOfWeek is not valid");
    }
}
