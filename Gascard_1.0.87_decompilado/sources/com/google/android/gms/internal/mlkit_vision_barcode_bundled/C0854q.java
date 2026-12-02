package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0854q extends AbstractC1868a {
    public static final Parcelable.Creator<C0854q> CREATOR = new C0832f(17);

    /* renamed from: H, reason: collision with root package name */
    public final String f6883H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6884L;

    public C0854q(String str, String str2) {
        this.f6883H = str;
        this.f6884L = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f6883H);
        AbstractC0332r8.g(parcel, 2, this.f6884L);
        AbstractC0332r8.m(parcel, l4);
    }
}
