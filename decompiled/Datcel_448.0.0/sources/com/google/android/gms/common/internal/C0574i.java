package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import v3.AbstractC1390a;

/* renamed from: com.google.android.gms.common.internal.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0574i extends AbstractC1390a {
    public static final Parcelable.Creator<C0574i> CREATOR = new X4.I(26);

    /* renamed from: a, reason: collision with root package name */
    public final C0584t f10155a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10156b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10157c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f10158d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10159e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f10160f;

    public C0574i(C0584t c0584t, boolean z8, boolean z9, int[] iArr, int i9, int[] iArr2) {
        this.f10155a = c0584t;
        this.f10156b = z8;
        this.f10157c = z9;
        this.f10158d = iArr;
        this.f10159e = i9;
        this.f10160f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.K(parcel, 1, this.f10155a, i9, false);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f10156b ? 1 : 0);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f10157c ? 1 : 0);
        p8.a.H(parcel, 4, this.f10158d, false);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f10159e);
        p8.a.H(parcel, 6, this.f10160f, false);
        p8.a.S(R8, parcel);
    }
}
