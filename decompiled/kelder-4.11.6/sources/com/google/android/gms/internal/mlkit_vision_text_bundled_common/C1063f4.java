package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.f4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1063f4 extends G2.a {
    public static final Parcelable.Creator<C1063f4> CREATOR = new W3(5);

    /* renamed from: S, reason: collision with root package name */
    public final String f7865S;

    /* renamed from: T, reason: collision with root package name */
    public final String f7866T;

    /* renamed from: U, reason: collision with root package name */
    public final String f7867U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f7868V;

    /* renamed from: W, reason: collision with root package name */
    public final int f7869W;

    /* renamed from: X, reason: collision with root package name */
    public final String f7870X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f7871Y;

    public C1063f4(String str, String str2, String str3, boolean z2, int i5, String str4, boolean z6) {
        this.f7865S = str;
        this.f7866T = str2;
        this.f7867U = str3;
        this.f7870X = str4;
        this.f7869W = i5;
        this.f7868V = z2;
        this.f7871Y = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f7865S);
        AbstractC0359z.h(parcel, 2, this.f7866T);
        AbstractC0359z.h(parcel, 3, this.f7867U);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f7868V ? 1 : 0);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f7869W);
        AbstractC0359z.h(parcel, 6, this.f7870X);
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeInt(this.f7871Y ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
