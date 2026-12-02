package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0844l extends AbstractC1868a {
    public static final Parcelable.Creator<C0844l> CREATOR = new C0832f(9);

    /* renamed from: H, reason: collision with root package name */
    public final int f6864H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6865L;

    /* renamed from: M, reason: collision with root package name */
    public final String f6866M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f6867Q;

    public C0844l(int i6, String str, String str2, String str3) {
        this.f6864H = i6;
        this.f6865L = str;
        this.f6866M = str2;
        this.f6867Q = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f6864H);
        AbstractC0332r8.g(parcel, 2, this.f6865L);
        AbstractC0332r8.g(parcel, 3, this.f6866M);
        AbstractC0332r8.g(parcel, 4, this.f6867Q);
        AbstractC0332r8.m(parcel, l4);
    }
}
