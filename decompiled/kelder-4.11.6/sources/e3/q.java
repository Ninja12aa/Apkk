package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public class q extends G2.a {
    public static final Parcelable.Creator<q> CREATOR = new b3.j(19);

    /* renamed from: S, reason: collision with root package name */
    public final int f8696S;

    /* renamed from: T, reason: collision with root package name */
    public final Float f8697T;

    public q(int i5, Float f6) {
        boolean z2 = true;
        if (i5 != 1 && (f6 == null || f6.floatValue() < 0.0f)) {
            z2 = false;
        }
        F2.C.b(z2, "Invalid PatternItem: type=" + i5 + " length=" + f6);
        this.f8696S = i5;
        this.f8697T = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f8696S == qVar.f8696S && F2.C.l(this.f8697T, qVar.f8697T);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8696S), this.f8697T});
    }

    public String toString() {
        return "[PatternItem: type=" + this.f8696S + " length=" + this.f8697T + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f8696S);
        AbstractC0359z.d(parcel, 3, this.f8697T);
        AbstractC0359z.m(parcel, l6);
    }
}
