package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0865w extends AbstractC1868a {
    public static final Parcelable.Creator<C0865w> CREATOR = new C0832f(4);

    /* renamed from: H, reason: collision with root package name */
    public final B f6912H;

    public C0865w(B b6) {
        this.f6912H = b6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f6912H, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
