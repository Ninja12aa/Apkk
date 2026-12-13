package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import v3.AbstractC1390a;

/* renamed from: com.google.android.gms.common.internal.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0582q extends AbstractC1390a {
    public static final Parcelable.Creator<C0582q> CREATOR = new X4.I(21);

    /* renamed from: a, reason: collision with root package name */
    public final int f10183a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10184b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10185c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10186d;

    /* renamed from: e, reason: collision with root package name */
    public final long f10187e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10188f;

    /* renamed from: t, reason: collision with root package name */
    public final String f10189t;

    /* renamed from: u, reason: collision with root package name */
    public final int f10190u;

    /* renamed from: v, reason: collision with root package name */
    public final int f10191v;

    public C0582q(int i9, int i10, int i11, long j9, long j10, String str, String str2, int i12, int i13) {
        this.f10183a = i9;
        this.f10184b = i10;
        this.f10185c = i11;
        this.f10186d = j9;
        this.f10187e = j10;
        this.f10188f = str;
        this.f10189t = str2;
        this.f10190u = i12;
        this.f10191v = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f10183a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f10184b);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f10185c);
        p8.a.Q(parcel, 4, 8);
        parcel.writeLong(this.f10186d);
        p8.a.Q(parcel, 5, 8);
        parcel.writeLong(this.f10187e);
        p8.a.L(parcel, 6, this.f10188f, false);
        p8.a.L(parcel, 7, this.f10189t, false);
        p8.a.Q(parcel, 8, 4);
        parcel.writeInt(this.f10190u);
        p8.a.Q(parcel, 9, 4);
        parcel.writeInt(this.f10191v);
        p8.a.S(R8, parcel);
    }
}
