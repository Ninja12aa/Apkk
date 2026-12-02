package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0840j extends AbstractC1868a {
    public static final Parcelable.Creator<C0840j> CREATOR = new C0832f(7);

    /* renamed from: H, reason: collision with root package name */
    public final C0848n f6843H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6844L;

    /* renamed from: M, reason: collision with root package name */
    public final String f6845M;

    /* renamed from: Q, reason: collision with root package name */
    public final C0850o[] f6846Q;

    /* renamed from: X, reason: collision with root package name */
    public final C0844l[] f6847X;

    /* renamed from: Y, reason: collision with root package name */
    public final String[] f6848Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C0834g[] f6849Z;

    public C0840j(C0848n c0848n, String str, String str2, C0850o[] c0850oArr, C0844l[] c0844lArr, String[] strArr, C0834g[] c0834gArr) {
        this.f6843H = c0848n;
        this.f6844L = str;
        this.f6845M = str2;
        this.f6846Q = c0850oArr;
        this.f6847X = c0844lArr;
        this.f6848Y = strArr;
        this.f6849Z = c0834gArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f6843H, i6);
        AbstractC0332r8.g(parcel, 2, this.f6844L);
        AbstractC0332r8.g(parcel, 3, this.f6845M);
        AbstractC0332r8.i(parcel, 4, this.f6846Q, i6);
        AbstractC0332r8.i(parcel, 5, this.f6847X, i6);
        AbstractC0332r8.h(parcel, 6, this.f6848Y);
        AbstractC0332r8.i(parcel, 7, this.f6849Z, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
