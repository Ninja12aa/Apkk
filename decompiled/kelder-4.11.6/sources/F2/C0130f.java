package F2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: F2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0130f extends G2.a {
    public static final Parcelable.Creator<C0130f> CREATOR = new e3.H(6);

    /* renamed from: S, reason: collision with root package name */
    public final int f1556S;

    /* renamed from: T, reason: collision with root package name */
    public final String f1557T;

    public C0130f(int i5, String str) {
        this.f1556S = i5;
        this.f1557T = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0130f)) {
            return false;
        }
        C0130f c0130f = (C0130f) obj;
        return c0130f.f1556S == this.f1556S && C.l(c0130f.f1557T, this.f1557T);
    }

    public final int hashCode() {
        return this.f1556S;
    }

    public final String toString() {
        int i5 = this.f1556S;
        int length = String.valueOf(i5).length();
        String str = this.f1557T;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb.append(i5);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f1556S);
        AbstractC0359z.h(parcel, 2, this.f1557T);
        AbstractC0359z.m(parcel, l6);
    }
}
