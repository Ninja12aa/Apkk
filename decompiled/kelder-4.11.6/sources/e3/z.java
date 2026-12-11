package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class z extends G2.a {
    public static final Parcelable.Creator<z> CREATOR = new b3.j(6);

    /* renamed from: S, reason: collision with root package name */
    public final float f8731S;

    /* renamed from: T, reason: collision with root package name */
    public final int f8732T;

    /* renamed from: U, reason: collision with root package name */
    public final int f8733U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f8734V;

    /* renamed from: W, reason: collision with root package name */
    public final y f8735W;

    public z(float f6, int i5, int i6, boolean z2, y yVar) {
        this.f8731S = f6;
        this.f8732T = i5;
        this.f8733U = i6;
        this.f8734V = z2;
        this.f8735W = yVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeFloat(this.f8731S);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f8732T);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f8733U);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f8734V ? 1 : 0);
        AbstractC0359z.g(parcel, 6, this.f8735W, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
