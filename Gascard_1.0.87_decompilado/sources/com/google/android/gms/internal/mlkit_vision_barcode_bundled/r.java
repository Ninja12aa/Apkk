package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends AbstractC1868a {
    public static final Parcelable.Creator<r> CREATOR = new C0832f(18);

    /* renamed from: H, reason: collision with root package name */
    public final String f6885H;

    /* renamed from: L, reason: collision with root package name */
    public final String f6886L;

    /* renamed from: M, reason: collision with root package name */
    public final int f6887M;

    public r(String str, int i6, String str2) {
        this.f6885H = str;
        this.f6886L = str2;
        this.f6887M = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f6885H);
        AbstractC0332r8.g(parcel, 2, this.f6886L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f6887M);
        AbstractC0332r8.m(parcel, l4);
    }
}
