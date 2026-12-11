package i3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import g3.C1409v;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e extends G2.a {
    public static final Parcelable.Creator<e> CREATOR = new C1409v(8);

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f10003S;

    /* renamed from: T, reason: collision with root package name */
    public final String f10004T;

    public e(String str, ArrayList arrayList) {
        this.f10003S = arrayList;
        this.f10004T = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        ArrayList arrayList = this.f10003S;
        if (arrayList != null) {
            int l7 = AbstractC0359z.l(parcel, 1);
            parcel.writeStringList(arrayList);
            AbstractC0359z.m(parcel, l7);
        }
        AbstractC0359z.h(parcel, 2, this.f10004T);
        AbstractC0359z.m(parcel, l6);
    }
}
