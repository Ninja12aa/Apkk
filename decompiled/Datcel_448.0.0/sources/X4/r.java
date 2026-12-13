package X4;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class r extends AbstractC0304d {
    public static final Parcelable.Creator<r> CREATOR = new I(1);

    /* renamed from: a, reason: collision with root package name */
    public final String f7566a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7567b;

    public r(String str, String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        if (str != null && str.length() == 0) {
            throw new IllegalArgumentException("idToken cannot be empty");
        }
        if (str2 != null && str2.length() == 0) {
            throw new IllegalArgumentException("accessToken cannot be empty");
        }
        this.f7566a = str;
        this.f7567b = str2;
    }

    @Override // X4.AbstractC0304d
    public final String h() {
        return "google.com";
    }

    @Override // X4.AbstractC0304d
    public final String i() {
        return "google.com";
    }

    @Override // X4.AbstractC0304d
    public final AbstractC0304d j() {
        return new r(this.f7566a, this.f7567b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.L(parcel, 1, this.f7566a, false);
        p8.a.L(parcel, 2, this.f7567b, false);
        p8.a.S(R8, parcel);
    }
}
