package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes.dex */
public final class l extends G2.a {
    public static final Parcelable.Creator<l> CREATOR = new b3.j(14);

    /* renamed from: S, reason: collision with root package name */
    public C1308c f8660S;

    /* renamed from: T, reason: collision with root package name */
    public LatLng f8661T;

    /* renamed from: U, reason: collision with root package name */
    public float f8662U;

    /* renamed from: V, reason: collision with root package name */
    public float f8663V;

    /* renamed from: W, reason: collision with root package name */
    public LatLngBounds f8664W;

    /* renamed from: X, reason: collision with root package name */
    public float f8665X;

    /* renamed from: Y, reason: collision with root package name */
    public float f8666Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f8667Z;

    /* renamed from: a0, reason: collision with root package name */
    public float f8668a0;

    /* renamed from: b0, reason: collision with root package name */
    public float f8669b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f8670c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f8671d0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.e(parcel, 2, this.f8660S.f8640a.asBinder());
        AbstractC0359z.g(parcel, 3, this.f8661T, i5);
        float f6 = this.f8662U;
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeFloat(f6);
        float f7 = this.f8663V;
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeFloat(f7);
        AbstractC0359z.g(parcel, 6, this.f8664W, i5);
        float f8 = this.f8665X;
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(f8);
        float f9 = this.f8666Y;
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeFloat(f9);
        boolean z2 = this.f8667Z;
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f10 = this.f8668a0;
        AbstractC0359z.k(parcel, 10, 4);
        parcel.writeFloat(f10);
        float f11 = this.f8669b0;
        AbstractC0359z.k(parcel, 11, 4);
        parcel.writeFloat(f11);
        float f12 = this.f8670c0;
        AbstractC0359z.k(parcel, 12, 4);
        parcel.writeFloat(f12);
        boolean z6 = this.f8671d0;
        AbstractC0359z.k(parcel, 13, 4);
        parcel.writeInt(z6 ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
