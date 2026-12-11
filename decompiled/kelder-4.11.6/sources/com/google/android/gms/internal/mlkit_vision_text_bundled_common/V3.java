package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class V3 extends G2.a {
    public static final Parcelable.Creator<V3> CREATOR = new W3(0);

    /* renamed from: S, reason: collision with root package name */
    public final int f7781S;

    /* renamed from: T, reason: collision with root package name */
    public final int f7782T;

    /* renamed from: U, reason: collision with root package name */
    public final int f7783U;

    /* renamed from: V, reason: collision with root package name */
    public final int f7784V;

    /* renamed from: W, reason: collision with root package name */
    public final long f7785W;

    public V3(int i5, int i6, int i7, int i8, long j) {
        this.f7781S = i5;
        this.f7782T = i6;
        this.f7783U = i7;
        this.f7784V = i8;
        this.f7785W = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f7781S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f7782T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f7783U);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f7784V);
        AbstractC0359z.k(parcel, 5, 8);
        parcel.writeLong(this.f7785W);
        AbstractC0359z.m(parcel, l6);
    }
}
