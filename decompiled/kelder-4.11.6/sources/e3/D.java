package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class D extends G2.a {
    public static final Parcelable.Creator<D> CREATOR = new b3.j(9);

    /* renamed from: S, reason: collision with root package name */
    public V2.q f8626S;

    /* renamed from: U, reason: collision with root package name */
    public float f8628U;

    /* renamed from: T, reason: collision with root package name */
    public boolean f8627T = true;

    /* renamed from: V, reason: collision with root package name */
    public boolean f8629V = true;

    /* renamed from: W, reason: collision with root package name */
    public float f8630W = 0.0f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        V2.q qVar = this.f8626S;
        AbstractC0359z.e(parcel, 2, qVar == null ? null : qVar.asBinder());
        boolean z2 = this.f8627T;
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f6 = this.f8628U;
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeFloat(f6);
        boolean z6 = this.f8629V;
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(z6 ? 1 : 0);
        float f7 = this.f8630W;
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(f7);
        AbstractC0359z.m(parcel, l6);
    }
}
