package T2;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends AbstractC1868a {
    public static final Parcelable.Creator<a> CREATOR = new F(16);

    /* renamed from: H, reason: collision with root package name */
    public final long f4235H;

    /* renamed from: L, reason: collision with root package name */
    public final int f4236L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f4237M;

    /* renamed from: Q, reason: collision with root package name */
    public final L2.i f4238Q;

    public a(long j, int i6, boolean z3, L2.i iVar) {
        this.f4235H = j;
        this.f4236L = i6;
        this.f4237M = z3;
        this.f4238Q = iVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f4235H != aVar.f4235H || this.f4236L != aVar.f4236L || this.f4237M != aVar.f4237M || !v.k(this.f4238Q, aVar.f4238Q)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f4235H), Integer.valueOf(this.f4236L), Boolean.valueOf(this.f4237M)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("LastLocationRequest[");
        long j = this.f4235H;
        if (j != Long.MAX_VALUE) {
            sb.append("maxAge=");
            L2.m.a(j, sb);
        }
        int i6 = this.f4236L;
        if (i6 != 0) {
            sb.append(", ");
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        str = "GRANULARITY_FINE";
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    str = "GRANULARITY_COARSE";
                }
            } else {
                str = "GRANULARITY_PERMISSION_LEVEL";
            }
            sb.append(str);
        }
        if (this.f4237M) {
            sb.append(", bypass");
        }
        L2.i iVar = this.f4238Q;
        if (iVar != null) {
            sb.append(", impersonation=");
            sb.append(iVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 8);
        parcel.writeLong(this.f4235H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f4236L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f4237M ? 1 : 0);
        AbstractC0332r8.f(parcel, 5, this.f4238Q, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
