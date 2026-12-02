package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0857s extends AbstractC1868a {
    public static final Parcelable.Creator<C0857s> CREATOR = new C0832f(1);

    /* renamed from: H, reason: collision with root package name */
    public final int f6888H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6889L;

    /* renamed from: M, reason: collision with root package name */
    public final String f6890M;

    /* renamed from: Q, reason: collision with root package name */
    public final byte[] f6891Q;

    /* renamed from: X, reason: collision with root package name */
    public final Point[] f6892X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f6893Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C0844l f6894Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C0850o f6895a0;

    /* renamed from: b0, reason: collision with root package name */
    public final C0852p f6896b0;

    /* renamed from: c0, reason: collision with root package name */
    public final r f6897c0;

    /* renamed from: d0, reason: collision with root package name */
    public final C0854q f6898d0;

    /* renamed from: e0, reason: collision with root package name */
    public final C0846m f6899e0;

    /* renamed from: f0, reason: collision with root package name */
    public final C0838i f6900f0;

    /* renamed from: g0, reason: collision with root package name */
    public final C0840j f6901g0;
    public final C0842k h0;

    public C0857s(int i6, String str, String str2, byte[] bArr, Point[] pointArr, int i7, C0844l c0844l, C0850o c0850o, C0852p c0852p, r rVar, C0854q c0854q, C0846m c0846m, C0838i c0838i, C0840j c0840j, C0842k c0842k) {
        this.f6888H = i6;
        this.f6889L = str;
        this.f6890M = str2;
        this.f6891Q = bArr;
        this.f6892X = pointArr;
        this.f6893Y = i7;
        this.f6894Z = c0844l;
        this.f6895a0 = c0850o;
        this.f6896b0 = c0852p;
        this.f6897c0 = rVar;
        this.f6898d0 = c0854q;
        this.f6899e0 = c0846m;
        this.f6900f0 = c0838i;
        this.f6901g0 = c0840j;
        this.h0 = c0842k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6888H);
        AbstractC0332r8.g(parcel, 2, this.f6889L);
        AbstractC0332r8.g(parcel, 3, this.f6890M);
        AbstractC0332r8.b(parcel, 4, this.f6891Q);
        AbstractC0332r8.i(parcel, 5, this.f6892X, i6);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f6893Y);
        AbstractC0332r8.f(parcel, 7, this.f6894Z, i6);
        AbstractC0332r8.f(parcel, 8, this.f6895a0, i6);
        AbstractC0332r8.f(parcel, 9, this.f6896b0, i6);
        AbstractC0332r8.f(parcel, 10, this.f6897c0, i6);
        AbstractC0332r8.f(parcel, 11, this.f6898d0, i6);
        AbstractC0332r8.f(parcel, 12, this.f6899e0, i6);
        AbstractC0332r8.f(parcel, 13, this.f6900f0, i6);
        AbstractC0332r8.f(parcel, 14, this.f6901g0, i6);
        AbstractC0332r8.f(parcel, 15, this.h0, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
