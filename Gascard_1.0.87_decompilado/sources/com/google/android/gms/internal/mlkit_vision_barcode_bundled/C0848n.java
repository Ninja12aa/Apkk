package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0848n extends AbstractC1868a {
    public static final Parcelable.Creator<C0848n> CREATOR = new C0832f(14);

    /* renamed from: H, reason: collision with root package name */
    public final String f6870H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6871L;

    /* renamed from: M, reason: collision with root package name */
    public final String f6872M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f6873Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f6874X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f6875Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f6876Z;

    public C0848n(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.f6870H = str;
        this.f6871L = str2;
        this.f6872M = str3;
        this.f6873Q = str4;
        this.f6874X = str5;
        this.f6875Y = str6;
        this.f6876Z = str7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f6870H);
        AbstractC0332r8.g(parcel, 2, this.f6871L);
        AbstractC0332r8.g(parcel, 3, this.f6872M);
        AbstractC0332r8.g(parcel, 4, this.f6873Q);
        AbstractC0332r8.g(parcel, 5, this.f6874X);
        AbstractC0332r8.g(parcel, 6, this.f6875Y);
        AbstractC0332r8.g(parcel, 7, this.f6876Z);
        AbstractC0332r8.m(parcel, l4);
    }
}
