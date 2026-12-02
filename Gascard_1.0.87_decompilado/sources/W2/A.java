package W2;

import O2.AbstractC0332r8;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A extends AbstractC1868a {
    public static final Parcelable.Creator<A> CREATOR = new F(29);

    /* renamed from: H, reason: collision with root package name */
    public M2.n f4814H;

    /* renamed from: M, reason: collision with root package name */
    public float f4816M;

    /* renamed from: L, reason: collision with root package name */
    public boolean f4815L = true;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f4817Q = true;

    /* renamed from: X, reason: collision with root package name */
    public float f4818X = 0.0f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        int l4 = AbstractC0332r8.l(parcel, 20293);
        M2.n nVar = this.f4814H;
        if (nVar == null) {
            asBinder = null;
        } else {
            asBinder = nVar.asBinder();
        }
        AbstractC0332r8.d(parcel, 2, asBinder);
        boolean z3 = this.f4815L;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f2 = this.f4816M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeFloat(f2);
        boolean z4 = this.f4817Q;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(z4 ? 1 : 0);
        float f6 = this.f4818X;
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeFloat(f6);
        AbstractC0332r8.m(parcel, l4);
    }
}
