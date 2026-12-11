package b3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class i extends G2.a {
    public static final Parcelable.Creator<i> CREATOR = new j(0);

    /* renamed from: S, reason: collision with root package name */
    public final boolean f6371S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f6372T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f6373U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f6374V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f6375W;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f6376X;

    public i(boolean z2, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f6371S = z2;
        this.f6372T = z6;
        this.f6373U = z7;
        this.f6374V = z8;
        this.f6375W = z9;
        this.f6376X = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f6371S ? 1 : 0);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f6372T ? 1 : 0);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f6373U ? 1 : 0);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f6374V ? 1 : 0);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f6375W ? 1 : 0);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(this.f6376X ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
