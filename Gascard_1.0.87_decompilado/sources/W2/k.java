package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends AbstractC1868a {
    public static final Parcelable.Creator<k> CREATOR = new E(3);

    /* renamed from: H, reason: collision with root package name */
    public C0643b f4849H;

    /* renamed from: L, reason: collision with root package name */
    public LatLng f4850L;

    /* renamed from: M, reason: collision with root package name */
    public float f4851M;

    /* renamed from: Q, reason: collision with root package name */
    public float f4852Q;

    /* renamed from: X, reason: collision with root package name */
    public LatLngBounds f4853X;

    /* renamed from: Y, reason: collision with root package name */
    public float f4854Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f4855Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f4856a0;

    /* renamed from: b0, reason: collision with root package name */
    public float f4857b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f4858c0;

    /* renamed from: d0, reason: collision with root package name */
    public float f4859d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f4860e0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.d(parcel, 2, this.f4849H.f4829a.asBinder());
        AbstractC0332r8.f(parcel, 3, this.f4850L, i6);
        float f2 = this.f4851M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeFloat(f2);
        float f6 = this.f4852Q;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeFloat(f6);
        AbstractC0332r8.f(parcel, 6, this.f4853X, i6);
        float f7 = this.f4854Y;
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeFloat(f7);
        float f8 = this.f4855Z;
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeFloat(f8);
        boolean z3 = this.f4856a0;
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f9 = this.f4857b0;
        AbstractC0332r8.k(parcel, 10, 4);
        parcel.writeFloat(f9);
        float f10 = this.f4858c0;
        AbstractC0332r8.k(parcel, 11, 4);
        parcel.writeFloat(f10);
        float f11 = this.f4859d0;
        AbstractC0332r8.k(parcel, 12, 4);
        parcel.writeFloat(f11);
        boolean z4 = this.f4860e0;
        AbstractC0332r8.k(parcel, 13, 4);
        parcel.writeInt(z4 ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
