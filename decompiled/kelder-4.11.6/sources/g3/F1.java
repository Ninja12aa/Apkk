package g3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class F1 extends G2.a {
    public static final Parcelable.Creator<F1> CREATOR = new C1409v(4);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f9059S;

    public F1(ArrayList arrayList) {
        this.f9059S = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.j(parcel, 1, this.f9059S);
        AbstractC0359z.m(parcel, l6);
    }
}
