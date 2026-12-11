package i3;

import F2.v;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import g3.C1409v;

/* loaded from: classes.dex */
public final class f extends G2.a {
    public static final Parcelable.Creator<f> CREATOR = new C1409v(9);

    /* renamed from: S, reason: collision with root package name */
    public final int f10005S;

    /* renamed from: T, reason: collision with root package name */
    public final v f10006T;

    public f(int i5, v vVar) {
        this.f10005S = i5;
        this.f10006T = vVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f10005S);
        AbstractC0359z.g(parcel, 2, this.f10006T, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
