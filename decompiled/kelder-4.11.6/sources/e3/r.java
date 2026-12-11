package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class r extends G2.a {
    public static final Parcelable.Creator<r> CREATOR = new b3.j(13);

    /* renamed from: S, reason: collision with root package name */
    public String f8698S;

    /* renamed from: T, reason: collision with root package name */
    public C1308c f8699T;

    /* renamed from: U, reason: collision with root package name */
    public int f8700U;

    /* renamed from: V, reason: collision with root package name */
    public int f8701V;

    public r(int i5) {
        this.f8701V = -16777216;
        this.f8700U = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f8700U != rVar.f8700U || !Objects.equals(this.f8698S, rVar.f8698S) || this.f8701V != rVar.f8701V) {
            return false;
        }
        C1308c c1308c = rVar.f8699T;
        C1308c c1308c2 = this.f8699T;
        if ((c1308c2 == null && c1308c != null) || (c1308c2 != null && c1308c == null)) {
            return false;
        }
        if (c1308c2 == null || c1308c == null) {
            return true;
        }
        return Objects.equals(O2.b.N(c1308c2.f8640a), O2.b.N(c1308c.f8640a));
    }

    public final int hashCode() {
        return Objects.hash(this.f8698S, this.f8699T, Integer.valueOf(this.f8700U));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f8698S);
        C1308c c1308c = this.f8699T;
        AbstractC0359z.e(parcel, 3, c1308c == null ? null : c1308c.f8640a.asBinder());
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f8700U);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f8701V);
        AbstractC0359z.m(parcel, l6);
    }

    public r(String str, int i5) {
        this.f8700U = -5041134;
        this.f8698S = str;
        this.f8701V = i5;
    }
}
