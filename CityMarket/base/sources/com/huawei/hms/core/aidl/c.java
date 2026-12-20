package com.huawei.hms.core.aidl;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: DataBuffer.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f22846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f22848d;

    /* JADX INFO: compiled from: DataBuffer.java */
    public class a implements Parcelable.Creator<c> {
        @Override // android.os.Parcelable.Creator
        public final c createFromParcel(Parcel parcel) {
            return new c(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        public final c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c() {
        this.f22846b = null;
        this.f22847c = 1;
        this.f22848d = null;
    }

    private c(Parcel parcel) {
        this.f22846b = null;
        this.f22847c = 1;
        this.f22848d = null;
        this.f22847c = parcel.readInt();
        this.f22845a = parcel.readString();
        this.f22846b = parcel.readBundle(Bundle.class.getClassLoader());
        this.f22848d = parcel.readBundle(Bundle.class.getClassLoader());
    }

    public /* synthetic */ c(Parcel parcel, a aVar) {
        this(parcel);
    }

    public c(String str) {
        this.f22846b = null;
        this.f22847c = 1;
        this.f22848d = null;
        this.f22845a = str;
    }

    public c(String str, int i10) {
        this.f22846b = null;
        this.f22848d = null;
        this.f22845a = str;
        this.f22847c = i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (parcel == null) {
            return;
        }
        parcel.writeInt(this.f22847c);
        parcel.writeString(this.f22845a);
        parcel.writeBundle(this.f22846b);
        parcel.writeBundle(this.f22848d);
    }
}
