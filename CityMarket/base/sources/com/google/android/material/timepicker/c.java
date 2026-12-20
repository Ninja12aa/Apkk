package com.google.android.material.timepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: TimeModel.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f20466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20468d;

    /* JADX INFO: compiled from: TimeModel.java */
    public class a implements Parcelable.Creator<c> {
        @Override // android.os.Parcelable.Creator
        public final c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c() {
        this(0);
    }

    public c(int i10) {
        this(0, 0, 10, i10);
    }

    public c(int i10, int i11, int i12, int i13) {
        this.f20466b = i10;
        this.f20467c = i11;
        this.f20468d = i12;
        this.f20465a = i13;
        new com.google.android.material.timepicker.a(59);
        new com.google.android.material.timepicker.a(i13 == 1 ? 23 : 12);
    }

    public c(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f20466b == cVar.f20466b && this.f20467c == cVar.f20467c && this.f20465a == cVar.f20465a && this.f20468d == cVar.f20468d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20465a), Integer.valueOf(this.f20466b), Integer.valueOf(this.f20467c), Integer.valueOf(this.f20468d)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f20466b);
        parcel.writeInt(this.f20467c);
        parcel.writeInt(this.f20468d);
        parcel.writeInt(this.f20465a);
    }
}
