package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import X2.AbstractC0359z;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.b4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1031b4 extends G2.a {
    public static final Parcelable.Creator<C1031b4> CREATOR = new W3(1);

    /* renamed from: S, reason: collision with root package name */
    public final String f7833S;

    /* renamed from: T, reason: collision with root package name */
    public final Rect f7834T;

    /* renamed from: U, reason: collision with root package name */
    public final List f7835U;

    /* renamed from: V, reason: collision with root package name */
    public final String f7836V;

    /* renamed from: W, reason: collision with root package name */
    public final List f7837W;

    public C1031b4(String str, Rect rect, List list, String str2, List list2) {
        this.f7833S = str;
        this.f7834T = rect;
        this.f7835U = list;
        this.f7836V = str2;
        this.f7837W = list2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f7833S);
        AbstractC0359z.g(parcel, 2, this.f7834T, i5);
        AbstractC0359z.j(parcel, 3, this.f7835U);
        AbstractC0359z.h(parcel, 4, this.f7836V);
        AbstractC0359z.j(parcel, 5, this.f7837W);
        AbstractC0359z.m(parcel, l6);
    }
}
