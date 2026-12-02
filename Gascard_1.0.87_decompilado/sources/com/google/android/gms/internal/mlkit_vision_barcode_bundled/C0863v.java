package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0863v extends AbstractC1868a {
    public static final Parcelable.Creator<C0863v> CREATOR = new C0832f(3);

    /* renamed from: H, reason: collision with root package name */
    public final C f6907H;

    /* renamed from: L, reason: collision with root package name */
    public final D f6908L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f6909M;

    public C0863v(C c6, D d6, boolean z3) {
        this.f6907H = c6;
        this.f6908L = d6;
        this.f6909M = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f6907H, i6);
        AbstractC0332r8.f(parcel, 2, this.f6908L, i6);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(1);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f6909M ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
