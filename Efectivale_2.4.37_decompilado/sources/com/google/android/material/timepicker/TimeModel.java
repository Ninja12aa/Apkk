package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final b f10200b;

    /* renamed from: e, reason: collision with root package name */
    private final b f10201e;

    /* renamed from: f, reason: collision with root package name */
    final int f10202f;

    /* renamed from: g, reason: collision with root package name */
    int f10203g;

    /* renamed from: h, reason: collision with root package name */
    int f10204h;

    /* renamed from: i, reason: collision with root package name */
    int f10205i;

    /* renamed from: j, reason: collision with root package name */
    int f10206j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i6) {
            return new TimeModel[i6];
        }
    }

    public TimeModel(int i6, int i7, int i8, int i9) {
        this.f10203g = i6;
        this.f10204h = i7;
        this.f10205i = i8;
        this.f10202f = i9;
        this.f10206j = e(i6);
        this.f10200b = new b(59);
        this.f10201e = new b(i9 == 1 ? 24 : 12);
    }

    public static String a(Resources resources, CharSequence charSequence) {
        return d(resources, charSequence, "%02d");
    }

    public static String d(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int e(int i6) {
        if (i6 >= 12) {
            return 1;
        }
        return 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        if (this.f10203g == timeModel.f10203g && this.f10204h == timeModel.f10204h && this.f10202f == timeModel.f10202f && this.f10205i == timeModel.f10205i) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10202f), Integer.valueOf(this.f10203g), Integer.valueOf(this.f10204h), Integer.valueOf(this.f10205i)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f10203g);
        parcel.writeInt(this.f10204h);
        parcel.writeInt(this.f10205i);
        parcel.writeInt(this.f10202f);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
