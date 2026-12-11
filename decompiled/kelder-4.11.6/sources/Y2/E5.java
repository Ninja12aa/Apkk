package Y2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class E5 extends G2.a {
    public static final Parcelable.Creator<E5> CREATOR = new C0430h1(3);

    /* renamed from: S, reason: collision with root package name */
    public final String f4473S;

    public E5(String str) {
        this.f4473S = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f4473S);
        AbstractC0359z.m(parcel, l6);
    }
}
