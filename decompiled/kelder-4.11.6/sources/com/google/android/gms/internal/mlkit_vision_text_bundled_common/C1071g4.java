package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.g4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1071g4 extends G2.a {
    public static final Parcelable.Creator<C1071g4> CREATOR = new W3(6);

    /* renamed from: S, reason: collision with root package name */
    public final String f7877S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f7878T;

    /* renamed from: U, reason: collision with root package name */
    public final List f7879U;

    /* renamed from: V, reason: collision with root package name */
    public final float f7880V;

    /* renamed from: W, reason: collision with root package name */
    public final float f7881W;

    public C1071g4(String str, Rect rect, List list, float f6, float f7) {
        this.f7877S = str;
        this.f7878T = rect;
        this.f7879U = list;
        this.f7880V = f6;
        this.f7881W = f7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f7877S);
        AbstractC0359z.g(parcel, 2, this.f7878T, i5);
        AbstractC0359z.j(parcel, 3, this.f7879U);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeFloat(this.f7880V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeFloat(this.f7881W);
        AbstractC0359z.m(parcel, l6);
    }
}
