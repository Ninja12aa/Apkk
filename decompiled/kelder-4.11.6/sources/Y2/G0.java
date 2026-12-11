package Y2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class G0 extends G2.a {
    public static final Parcelable.Creator<G0> CREATOR = new C0430h1(0);

    /* renamed from: S, reason: collision with root package name */
    public final int f4487S;

    /* renamed from: T, reason: collision with root package name */
    public final int f4488T;

    /* renamed from: U, reason: collision with root package name */
    public final int f4489U;

    /* renamed from: V, reason: collision with root package name */
    public final int f4490V;

    /* renamed from: W, reason: collision with root package name */
    public final float f4491W;

    public G0(int i5, int i6, int i7, int i8, float f6) {
        this.f4487S = i5;
        this.f4488T = i6;
        this.f4489U = i7;
        this.f4490V = i8;
        this.f4491W = f6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f4487S);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f4488T);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f4489U);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f4490V);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(this.f4491W);
        AbstractC0359z.m(parcel, l6);
    }
}
