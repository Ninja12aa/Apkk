package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class n extends G2.a {
    public static final Parcelable.Creator<n> CREATOR = new b3.j(17);

    /* renamed from: S, reason: collision with root package name */
    public final String f8676S;

    public n(String str) {
        F2.C.i(str, "json must not be null");
        this.f8676S = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f8676S);
        AbstractC0359z.m(parcel, l6);
    }
}
