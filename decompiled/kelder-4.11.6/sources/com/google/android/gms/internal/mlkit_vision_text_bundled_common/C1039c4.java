package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.c4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1039c4 extends G2.a {
    public static final Parcelable.Creator<C1039c4> CREATOR = new W3(2);

    /* renamed from: S, reason: collision with root package name */
    public final String f7841S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f7842T;

    /* renamed from: U, reason: collision with root package name */
    public final List f7843U;

    /* renamed from: V, reason: collision with root package name */
    public final String f7844V;

    /* renamed from: W, reason: collision with root package name */
    public final float f7845W;

    /* renamed from: X, reason: collision with root package name */
    public final float f7846X;

    /* renamed from: Y, reason: collision with root package name */
    public final List f7847Y;

    public C1039c4(float f6, float f7, Rect rect, String str, String str2, List list, List list2) {
        this.f7841S = str;
        this.f7842T = rect;
        this.f7843U = list;
        this.f7844V = str2;
        this.f7845W = f6;
        this.f7846X = f7;
        this.f7847Y = list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f7841S);
        AbstractC0359z.g(parcel, 2, this.f7842T, i5);
        AbstractC0359z.j(parcel, 3, this.f7843U);
        AbstractC0359z.h(parcel, 4, this.f7844V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeFloat(this.f7845W);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(this.f7846X);
        AbstractC0359z.j(parcel, 7, this.f7847Y);
        AbstractC0359z.m(parcel, l6);
    }
}
