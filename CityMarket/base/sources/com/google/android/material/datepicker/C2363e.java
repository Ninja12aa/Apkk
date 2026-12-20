package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.material.datepicker.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DateValidatorPointForward.java */
/* JADX INFO: loaded from: classes.dex */
public class C2363e implements C2359a.c {
    public static final Parcelable.Creator<C2363e> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19923a;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.e$a */
    /* JADX INFO: compiled from: DateValidatorPointForward.java */
    public class a implements Parcelable.Creator<C2363e> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        public final C2363e createFromParcel(@NonNull Parcel parcel) {
            return new C2363e(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        public final C2363e[] newArray(int i10) {
            return new C2363e[i10];
        }
    }

    private C2363e(long j10) {
        this.f19923a = j10;
    }

    public /* synthetic */ C2363e(long j10, a aVar) {
        this(j10);
    }

    @NonNull
    public static C2363e a() {
        return new C2363e(Long.MIN_VALUE);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2363e) && this.f19923a == ((C2363e) obj).f19923a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f19923a)});
    }

    @Override // com.google.android.material.datepicker.C2359a.c
    public final boolean s0(long j10) {
        return j10 >= this.f19923a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeLong(this.f19923a);
    }
}
