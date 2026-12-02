package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C extends AbstractC1868a {
    public static final Parcelable.Creator<C> CREATOR = new C0832f(12);

    /* renamed from: H, reason: collision with root package name */
    public final float[] f6706H;

    /* renamed from: L, reason: collision with root package name */
    public final int f6707L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f6708M;

    public C(float[] fArr, int i6, boolean z3) {
        this.f6706H = fArr;
        this.f6707L = i6;
        this.f6708M = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        float[] fArr = this.f6706H;
        if (fArr != null) {
            int l6 = AbstractC0332r8.l(parcel, 1);
            parcel.writeFloatArray(fArr);
            AbstractC0332r8.m(parcel, l6);
        }
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f6707L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f6708M ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
