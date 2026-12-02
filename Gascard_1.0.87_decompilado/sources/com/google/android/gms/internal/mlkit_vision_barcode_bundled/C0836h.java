package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0836h extends AbstractC1868a {
    public static final Parcelable.Creator<C0836h> CREATOR = new C0832f(5);

    /* renamed from: H, reason: collision with root package name */
    public final int f6825H;

    /* renamed from: L, reason: collision with root package name */
    public final int f6826L;

    /* renamed from: M, reason: collision with root package name */
    public final int f6827M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f6828Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f6829X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f6830Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f6831Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f6832a0;

    public C0836h(int i6, int i7, int i8, int i9, int i10, int i11, boolean z3, String str) {
        this.f6825H = i6;
        this.f6826L = i7;
        this.f6827M = i8;
        this.f6828Q = i9;
        this.f6829X = i10;
        this.f6830Y = i11;
        this.f6831Z = z3;
        this.f6832a0 = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6825H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f6826L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f6827M);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f6828Q);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f6829X);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f6830Y);
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeInt(this.f6831Z ? 1 : 0);
        AbstractC0332r8.g(parcel, 8, this.f6832a0);
        AbstractC0332r8.m(parcel, l4);
    }
}
