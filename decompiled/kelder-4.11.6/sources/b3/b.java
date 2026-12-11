package b3;

import F2.C;
import U2.x;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b extends G2.a {
    public static final Parcelable.Creator<b> CREATOR = new x(24);

    /* renamed from: S, reason: collision with root package name */
    public final long f6348S;

    /* renamed from: T, reason: collision with root package name */
    public final int f6349T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f6350U;

    /* renamed from: V, reason: collision with root package name */
    public final U2.m f6351V;

    public b(long j, int i5, boolean z2, U2.m mVar) {
        this.f6348S = j;
        this.f6349T = i5;
        this.f6350U = z2;
        this.f6351V = mVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f6348S == bVar.f6348S && this.f6349T == bVar.f6349T && this.f6350U == bVar.f6350U && C.l(this.f6351V, bVar.f6351V);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f6348S), Integer.valueOf(this.f6349T), Boolean.valueOf(this.f6350U)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LastLocationRequest[");
        long j = this.f6348S;
        if (j != Long.MAX_VALUE) {
            sb.append("maxAge=");
            U2.r.a(j, sb);
        }
        int i5 = this.f6349T;
        if (i5 != 0) {
            sb.append(", ");
            sb.append(m.c(i5));
        }
        if (this.f6350U) {
            sb.append(", bypass");
        }
        U2.m mVar = this.f6351V;
        if (mVar != null) {
            sb.append(", impersonation=");
            sb.append(mVar);
        }
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 8);
        parcel.writeLong(this.f6348S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f6349T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f6350U ? 1 : 0);
        AbstractC0359z.g(parcel, 5, this.f6351V, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
