package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import v3.AbstractC1390a;

/* renamed from: com.google.android.gms.common.internal.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0584t extends AbstractC1390a {
    public static final Parcelable.Creator<C0584t> CREATOR = new X4.I(24);

    /* renamed from: a, reason: collision with root package name */
    public final int f10195a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10196b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10197c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10198d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10199e;

    public C0584t(int i9, boolean z8, boolean z9, int i10, int i11) {
        this.f10195a = i9;
        this.f10196b = z8;
        this.f10197c = z9;
        this.f10198d = i10;
        this.f10199e = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f10195a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f10196b ? 1 : 0);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f10197c ? 1 : 0);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f10198d);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f10199e);
        p8.a.S(R8, parcel);
    }
}
