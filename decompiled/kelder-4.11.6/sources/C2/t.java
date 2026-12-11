package C2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;

/* loaded from: classes.dex */
public final class t extends G2.a {
    public static final Parcelable.Creator<t> CREATOR = new H(3);

    /* renamed from: S, reason: collision with root package name */
    public final boolean f853S;

    /* renamed from: T, reason: collision with root package name */
    public final String f854T;

    /* renamed from: U, reason: collision with root package name */
    public final int f855U;

    /* renamed from: V, reason: collision with root package name */
    public final int f856V;

    /* renamed from: W, reason: collision with root package name */
    public final long f857W;

    public t(int i5, int i6, long j, String str, boolean z2) {
        this.f853S = z2;
        this.f854T = str;
        this.f855U = N3.c.a(i5) - 1;
        this.f856V = N2.a.b(i6) - 1;
        this.f857W = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f853S ? 1 : 0);
        AbstractC0359z.h(parcel, 2, this.f854T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f855U);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f856V);
        AbstractC0359z.k(parcel, 5, 8);
        parcel.writeLong(this.f857W);
        AbstractC0359z.m(parcel, l6);
    }
}
