package X4;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class A extends AbstractC0304d {
    public static final Parcelable.Creator<A> CREATOR = new I(5);

    /* renamed from: a, reason: collision with root package name */
    public final String f7477a;

    public A(String str) {
        com.google.android.gms.common.internal.D.d(str);
        this.f7477a = str;
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return "playgames.google.com";
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return "playgames.google.com";
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return new A(this.f7477a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7477a, false);
        p8.a.S(R8, parcel);
    }
}
