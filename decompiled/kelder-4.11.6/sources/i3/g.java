package i3;

import F2.w;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import g3.C1409v;

/* loaded from: classes.dex */
public final class g extends G2.a {
    public static final Parcelable.Creator<g> CREATOR = new C1409v(10);

    /* renamed from: S, reason: collision with root package name */
    public final int f10007S;

    /* renamed from: T, reason: collision with root package name */
    public final C2.b f10008T;

    /* renamed from: U, reason: collision with root package name */
    public final w f10009U;

    public g(int i5, C2.b bVar, w wVar) {
        this.f10007S = i5;
        this.f10008T = bVar;
        this.f10009U = wVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f10007S);
        AbstractC0359z.g(parcel, 2, this.f10008T, i5);
        AbstractC0359z.g(parcel, 3, this.f10009U, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
