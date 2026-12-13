package X4;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class D extends AbstractC0304d {
    public static final Parcelable.Creator<D> CREATOR = new I(7);

    /* renamed from: a, reason: collision with root package name */
    public final String f7485a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7486b;

    public D(String str, String str2) {
        com.google.android.gms.common.internal.D.d(str);
        this.f7485a = str;
        com.google.android.gms.common.internal.D.d(str2);
        this.f7486b = str2;
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return "twitter.com";
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return "twitter.com";
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return new D(this.f7485a, this.f7486b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7485a, false);
        p8.a.L(parcel, 2, this.f7486b, false);
        p8.a.S(R8, parcel);
    }
}
