package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0846m extends AbstractC1868a {
    public static final Parcelable.Creator<C0846m> CREATOR = new C0832f(10);

    /* renamed from: H, reason: collision with root package name */
    public final double f6868H;

    /* renamed from: L, reason: collision with root package name */
    public final double f6869L;

    public C0846m(double d6, double d7) {
        this.f6868H = d6;
        this.f6869L = d7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 8);
        parcel.writeDouble(this.f6868H);
        AbstractC0332r8.k(parcel, 2, 8);
        parcel.writeDouble(this.f6869L);
        AbstractC0332r8.m(parcel, l4);
    }
}
