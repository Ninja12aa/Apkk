package e3;

import B.AbstractC0020i;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.Arrays;

/* renamed from: e3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1310e extends G2.a {
    public static final Parcelable.Creator<C1310e> CREATOR = new b3.j(11);

    /* renamed from: S, reason: collision with root package name */
    public final int f8642S;

    /* renamed from: T, reason: collision with root package name */
    public final C1308c f8643T;

    /* renamed from: U, reason: collision with root package name */
    public final Float f8644U;

    public C1310e(int i5, C1308c c1308c, Float f6) {
        boolean z2 = f6 != null && f6.floatValue() > 0.0f;
        if (i5 == 3) {
            r0 = c1308c != null && z2;
            i5 = 3;
        }
        F2.C.b(r0, "Invalid Cap: type=" + i5 + " bitmapDescriptor=" + c1308c + " bitmapRefWidth=" + f6);
        this.f8642S = i5;
        this.f8643T = c1308c;
        this.f8644U = f6;
    }

    public final C1310e a() {
        int i5 = this.f8642S;
        if (i5 == 0) {
            return new C1309d(0);
        }
        if (i5 == 1) {
            return new C1309d(2);
        }
        if (i5 == 2) {
            return new C1309d(1);
        }
        if (i5 != 3) {
            Log.w("e", "Unknown Cap type: " + i5);
            return this;
        }
        C1308c c1308c = this.f8643T;
        F2.C.k(c1308c != null, "bitmapDescriptor must not be null");
        Float f6 = this.f8644U;
        F2.C.k(f6 != null, "bitmapRefWidth must not be null");
        return new C1313h(c1308c, f6.floatValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1310e)) {
            return false;
        }
        C1310e c1310e = (C1310e) obj;
        return this.f8642S == c1310e.f8642S && F2.C.l(this.f8643T, c1310e.f8643T) && F2.C.l(this.f8644U, c1310e.f8644U);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8642S), this.f8643T, this.f8644U});
    }

    public String toString() {
        return AbstractC0020i.k(new StringBuilder("[Cap: type="), this.f8642S, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f8642S);
        C1308c c1308c = this.f8643T;
        AbstractC0359z.e(parcel, 3, c1308c == null ? null : c1308c.f8640a.asBinder());
        AbstractC0359z.d(parcel, 4, this.f8644U);
        AbstractC0359z.m(parcel, l6);
    }
}
