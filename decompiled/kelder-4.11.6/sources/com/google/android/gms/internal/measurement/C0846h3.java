package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.internal.measurement.h3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0846h3 extends G2.a {
    public static final Parcelable.Creator<C0846h3> CREATOR = new C0856i3(0);

    /* renamed from: S, reason: collision with root package name */
    public final long f7350S;

    /* renamed from: T, reason: collision with root package name */
    public final long f7351T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f7352U;

    /* renamed from: V, reason: collision with root package name */
    public final Bundle f7353V;

    /* renamed from: W, reason: collision with root package name */
    public final String f7354W;

    public C0846h3(long j, long j6, boolean z2, Bundle bundle, String str) {
        this.f7350S = j;
        this.f7351T = j6;
        this.f7352U = z2;
        this.f7353V = bundle;
        this.f7354W = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 8);
        parcel.writeLong(this.f7350S);
        AbstractC0359z.k(parcel, 2, 8);
        parcel.writeLong(this.f7351T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f7352U ? 1 : 0);
        AbstractC0359z.a(parcel, 7, this.f7353V);
        AbstractC0359z.h(parcel, 8, this.f7354W);
        AbstractC0359z.m(parcel, l6);
    }
}
