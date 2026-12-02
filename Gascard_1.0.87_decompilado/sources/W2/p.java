package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class p extends AbstractC1868a {
    public static final Parcelable.Creator<p> CREATOR = new E(8);

    /* renamed from: H, reason: collision with root package name */
    public final int f4884H;

    /* renamed from: L, reason: collision with root package name */
    public final Float f4885L;

    public p(int i6, Float f2) {
        boolean z3 = true;
        if (i6 != 1 && (f2 == null || f2.floatValue() < 0.0f)) {
            z3 = false;
        }
        v2.v.a("Invalid PatternItem: type=" + i6 + " length=" + f2, z3);
        this.f4884H = i6;
        this.f4885L = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f4884H == pVar.f4884H && v2.v.k(this.f4885L, pVar.f4885L)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4884H), this.f4885L});
    }

    public String toString() {
        return "[PatternItem: type=" + this.f4884H + " length=" + this.f4885L + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f4884H);
        AbstractC0332r8.c(parcel, 3, this.f4885L);
        AbstractC0332r8.m(parcel, l4);
    }
}
