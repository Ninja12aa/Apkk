package Y2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class i8 extends G2.a {
    public static final Parcelable.Creator<i8> CREATOR = new C0430h1(8);

    /* renamed from: S, reason: collision with root package name */
    public final String f4751S;

    /* renamed from: T, reason: collision with root package name */
    public final ArrayList f4752T;

    public i8(String str, ArrayList arrayList) {
        this.f4751S = str;
        this.f4752T = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f4751S);
        AbstractC0359z.j(parcel, 2, this.f4752T);
        AbstractC0359z.m(parcel, l6);
    }
}
