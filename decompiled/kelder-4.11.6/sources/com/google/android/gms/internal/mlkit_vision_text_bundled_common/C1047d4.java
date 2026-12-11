package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.d4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1047d4 extends G2.a {
    public static final Parcelable.Creator<C1047d4> CREATOR = new W3(3);

    /* renamed from: S, reason: collision with root package name */
    public final String f7849S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f7850T;

    /* renamed from: U, reason: collision with root package name */
    public final List f7851U;

    /* renamed from: V, reason: collision with root package name */
    public final String f7852V;

    /* renamed from: W, reason: collision with root package name */
    public final List f7853W;

    /* renamed from: X, reason: collision with root package name */
    public final float f7854X;

    /* renamed from: Y, reason: collision with root package name */
    public final float f7855Y;

    public C1047d4(float f6, float f7, Rect rect, String str, String str2, List list, List list2) {
        this.f7849S = str;
        this.f7850T = rect;
        this.f7851U = list;
        this.f7852V = str2;
        this.f7853W = list2;
        this.f7854X = f6;
        this.f7855Y = f7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f7849S);
        AbstractC0359z.g(parcel, 2, this.f7850T, i5);
        AbstractC0359z.j(parcel, 3, this.f7851U);
        AbstractC0359z.h(parcel, 4, this.f7852V);
        AbstractC0359z.j(parcel, 5, this.f7853W);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(this.f7854X);
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(this.f7855Y);
        AbstractC0359z.m(parcel, l6);
    }
}
