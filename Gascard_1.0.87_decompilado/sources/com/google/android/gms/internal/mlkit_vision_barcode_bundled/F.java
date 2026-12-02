package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F extends AbstractC1868a {
    public static final Parcelable.Creator<F> CREATOR = new C0832f(19);

    /* renamed from: H, reason: collision with root package name */
    public final int f6717H;

    /* renamed from: L, reason: collision with root package name */
    public final int f6718L;

    /* renamed from: M, reason: collision with root package name */
    public final int f6719M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f6720Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f6721X;

    public F(int i6, int i7, int i8, int i9, long j) {
        this.f6717H = i6;
        this.f6718L = i7;
        this.f6719M = i8;
        this.f6720Q = i9;
        this.f6721X = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6717H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f6718L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f6719M);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f6720Q);
        AbstractC0332r8.k(parcel, 5, 8);
        parcel.writeLong(this.f6721X);
        AbstractC0332r8.m(parcel, l4);
    }
}
