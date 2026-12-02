package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0838i extends AbstractC1868a {
    public static final Parcelable.Creator<C0838i> CREATOR = new C0832f(6);

    /* renamed from: H, reason: collision with root package name */
    public final String f6833H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6834L;

    /* renamed from: M, reason: collision with root package name */
    public final String f6835M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f6836Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f6837X;

    /* renamed from: Y, reason: collision with root package name */
    public final C0836h f6838Y;

    /* renamed from: Z, reason: collision with root package name */
    public final C0836h f6839Z;

    public C0838i(String str, String str2, String str3, String str4, String str5, C0836h c0836h, C0836h c0836h2) {
        this.f6833H = str;
        this.f6834L = str2;
        this.f6835M = str3;
        this.f6836Q = str4;
        this.f6837X = str5;
        this.f6838Y = c0836h;
        this.f6839Z = c0836h2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f6833H);
        AbstractC0332r8.g(parcel, 2, this.f6834L);
        AbstractC0332r8.g(parcel, 3, this.f6835M);
        AbstractC0332r8.g(parcel, 4, this.f6836Q);
        AbstractC0332r8.g(parcel, 5, this.f6837X);
        AbstractC0332r8.f(parcel, 6, this.f6838Y, i6);
        AbstractC0332r8.f(parcel, 7, this.f6839Z, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
