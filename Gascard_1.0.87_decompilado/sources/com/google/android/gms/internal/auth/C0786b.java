package com.google.android.gms.internal.auth;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0786b extends AbstractC1868a {
    public static final Parcelable.Creator<C0786b> CREATOR = new Object();

    /* renamed from: H, reason: collision with root package name */
    public final int f6588H;

    /* renamed from: L, reason: collision with root package name */
    public String f6589L;

    public C0786b() {
        this.f6588H = 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6588H);
        AbstractC0332r8.g(parcel, 2, this.f6589L);
        AbstractC0332r8.m(parcel, l4);
    }

    public C0786b(int i6, String str) {
        this.f6588H = i6;
        this.f6589L = str;
    }
}
