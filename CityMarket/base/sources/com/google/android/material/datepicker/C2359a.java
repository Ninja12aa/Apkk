package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.material.datepicker.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CalendarConstraints.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2359a implements Parcelable {
    public static final Parcelable.Creator<C2359a> CREATOR = new C0227a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final t f19895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final t f19896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final c f19897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f19898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f19901g;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    public class C0227a implements Parcelable.Creator<C2359a> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        public final C2359a createFromParcel(@NonNull Parcel parcel) {
            return new C2359a((t) parcel.readParcelable(t.class.getClassLoader()), (t) parcel.readParcelable(t.class.getClassLoader()), (c) parcel.readParcelable(c.class.getClassLoader()), (t) parcel.readParcelable(t.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public final C2359a[] newArray(int i10) {
            return new C2359a[i10];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$b */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final long f19902f = C.a(t.a(1900, 0).f19986f);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final long f19903g = C.a(t.a(2100, 11).f19986f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f19905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f19906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f19907d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final c f19908e;

        public b() {
            this.f19904a = f19902f;
            this.f19905b = f19903g;
            this.f19908e = C2363e.a();
        }

        public b(@NonNull C2359a c2359a) {
            this.f19904a = f19902f;
            this.f19905b = f19903g;
            this.f19908e = C2363e.a();
            this.f19904a = c2359a.f19895a.f19986f;
            this.f19905b = c2359a.f19896b.f19986f;
            this.f19906c = Long.valueOf(c2359a.f19898d.f19986f);
            this.f19907d = c2359a.f19899e;
            this.f19908e = c2359a.f19897c;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$c */
    /* JADX INFO: compiled from: CalendarConstraints.java */
    public interface c extends Parcelable {
        boolean s0(long j10);
    }

    private C2359a(@NonNull t tVar, @NonNull t tVar2, @NonNull c cVar, t tVar3, int i10) {
        Objects.requireNonNull(tVar, "start cannot be null");
        Objects.requireNonNull(tVar2, "end cannot be null");
        Objects.requireNonNull(cVar, "validator cannot be null");
        this.f19895a = tVar;
        this.f19896b = tVar2;
        this.f19898d = tVar3;
        this.f19899e = i10;
        this.f19897c = cVar;
        if (tVar3 != null && tVar.f19981a.compareTo(tVar3.f19981a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (tVar3 != null && tVar3.f19981a.compareTo(tVar2.f19981a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i10 < 0 || i10 > C.e(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f19901g = tVar.l(tVar2) + 1;
        this.f19900f = (tVar2.f19983c - tVar.f19983c) + 1;
    }

    public /* synthetic */ C2359a(t tVar, t tVar2, c cVar, t tVar3, int i10, C0227a c0227a) {
        this(tVar, tVar2, cVar, tVar3, i10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2359a)) {
            return false;
        }
        C2359a c2359a = (C2359a) obj;
        return this.f19895a.equals(c2359a.f19895a) && this.f19896b.equals(c2359a.f19896b) && Objects.equals(this.f19898d, c2359a.f19898d) && this.f19899e == c2359a.f19899e && this.f19897c.equals(c2359a.f19897c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f19895a, this.f19896b, this.f19898d, Integer.valueOf(this.f19899e), this.f19897c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f19895a, 0);
        parcel.writeParcelable(this.f19896b, 0);
        parcel.writeParcelable(this.f19898d, 0);
        parcel.writeParcelable(this.f19897c, 0);
        parcel.writeInt(this.f19899e);
    }
}
