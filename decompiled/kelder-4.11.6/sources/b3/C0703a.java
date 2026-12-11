package b3;

import F2.C;
import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import java.util.Arrays;

/* renamed from: b3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0703a extends G2.a {
    public static final Parcelable.Creator<C0703a> CREATOR = new j(2);

    /* renamed from: S, reason: collision with root package name */
    public final long f6340S;

    /* renamed from: T, reason: collision with root package name */
    public final int f6341T;

    /* renamed from: U, reason: collision with root package name */
    public final int f6342U;

    /* renamed from: V, reason: collision with root package name */
    public final long f6343V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f6344W;

    /* renamed from: X, reason: collision with root package name */
    public final int f6345X;

    /* renamed from: Y, reason: collision with root package name */
    public final WorkSource f6346Y;

    /* renamed from: Z, reason: collision with root package name */
    public final U2.m f6347Z;

    public C0703a(long j, int i5, int i6, long j6, boolean z2, int i7, WorkSource workSource, U2.m mVar) {
        this.f6340S = j;
        this.f6341T = i5;
        this.f6342U = i6;
        this.f6343V = j6;
        this.f6344W = z2;
        this.f6345X = i7;
        this.f6346Y = workSource;
        this.f6347Z = mVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0703a)) {
            return false;
        }
        C0703a c0703a = (C0703a) obj;
        return this.f6340S == c0703a.f6340S && this.f6341T == c0703a.f6341T && this.f6342U == c0703a.f6342U && this.f6343V == c0703a.f6343V && this.f6344W == c0703a.f6344W && this.f6345X == c0703a.f6345X && C.l(this.f6346Y, c0703a.f6346Y) && C.l(this.f6347Z, c0703a.f6347Z);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f6340S), Integer.valueOf(this.f6341T), Integer.valueOf(this.f6342U), Long.valueOf(this.f6343V)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("CurrentLocationRequest[");
        sb.append(m.b(this.f6342U));
        long j = this.f6340S;
        if (j != Long.MAX_VALUE) {
            sb.append(", maxAge=");
            U2.r.a(j, sb);
        }
        long j6 = this.f6343V;
        if (j6 != Long.MAX_VALUE) {
            sb.append(", duration=");
            sb.append(j6);
            sb.append("ms");
        }
        int i5 = this.f6341T;
        if (i5 != 0) {
            sb.append(", ");
            sb.append(m.c(i5));
        }
        if (this.f6344W) {
            sb.append(", bypass");
        }
        int i6 = this.f6345X;
        if (i6 != 0) {
            sb.append(", ");
            if (i6 == 0) {
                str = "THROTTLE_BACKGROUND";
            } else if (i6 == 1) {
                str = "THROTTLE_ALWAYS";
            } else {
                if (i6 != 2) {
                    throw new IllegalArgumentException();
                }
                str = "THROTTLE_NEVER";
            }
            sb.append(str);
        }
        WorkSource workSource = this.f6346Y;
        if (!L2.f.b(workSource)) {
            sb.append(", workSource=");
            sb.append(workSource);
        }
        U2.m mVar = this.f6347Z;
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
        parcel.writeLong(this.f6340S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f6341T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f6342U);
        AbstractC0359z.k(parcel, 4, 8);
        parcel.writeLong(this.f6343V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f6344W ? 1 : 0);
        AbstractC0359z.g(parcel, 6, this.f6346Y, i5);
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeInt(this.f6345X);
        AbstractC0359z.g(parcel, 9, this.f6347Z, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
