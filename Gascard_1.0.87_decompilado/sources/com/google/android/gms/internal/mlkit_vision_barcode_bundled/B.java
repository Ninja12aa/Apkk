package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B extends AbstractC1868a {
    public static final Parcelable.Creator<B> CREATOR = new C0832f(11);

    /* renamed from: H, reason: collision with root package name */
    public final boolean f6698H;

    /* renamed from: L, reason: collision with root package name */
    public final byte[] f6699L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f6700M;

    /* renamed from: Q, reason: collision with root package name */
    public final float f6701Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f6702X;

    public B(boolean z3, byte[] bArr, boolean z4, float f2, boolean z6) {
        this.f6698H = z3;
        this.f6699L = bArr;
        this.f6700M = z4;
        this.f6701Q = f2;
        this.f6702X = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6698H ? 1 : 0);
        AbstractC0332r8.b(parcel, 2, this.f6699L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f6700M ? 1 : 0);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeFloat(this.f6701Q);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f6702X ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
