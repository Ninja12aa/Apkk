package F2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: F2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0141q extends G2.a {
    public static final Parcelable.Creator<C0141q> CREATOR = new e3.H(7);

    /* renamed from: S, reason: collision with root package name */
    public final int f1602S;

    /* renamed from: T, reason: collision with root package name */
    public List f1603T;

    public C0141q(List list, int i5) {
        this.f1602S = i5;
        this.f1603T = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f1602S);
        AbstractC0359z.j(parcel, 2, this.f1603T);
        AbstractC0359z.m(parcel, l6);
    }
}
