package b3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class l extends G2.a {
    public static final Parcelable.Creator<l> CREATOR = new j(1);

    /* renamed from: S, reason: collision with root package name */
    public final int f6380S;

    /* renamed from: T, reason: collision with root package name */
    public final int f6381T;

    /* renamed from: U, reason: collision with root package name */
    public final long f6382U;

    /* renamed from: V, reason: collision with root package name */
    public final long f6383V;

    public l(int i5, int i6, long j, long j6) {
        this.f6380S = i5;
        this.f6381T = i6;
        this.f6382U = j;
        this.f6383V = j6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f6380S == lVar.f6380S && this.f6381T == lVar.f6381T && this.f6382U == lVar.f6382U && this.f6383V == lVar.f6383V) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6381T), Integer.valueOf(this.f6380S), Long.valueOf(this.f6383V), Long.valueOf(this.f6382U)});
    }

    public final String toString() {
        int i5 = this.f6380S;
        int length = String.valueOf(i5).length();
        int i6 = this.f6381T;
        int length2 = String.valueOf(i6).length();
        long j = this.f6383V;
        int length3 = String.valueOf(j).length();
        long j6 = this.f6382U;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j6).length());
        sb.append("NetworkLocationStatus: Wifi status: ");
        sb.append(i5);
        sb.append(" Cell status: ");
        sb.append(i6);
        sb.append(" elapsed time NS: ");
        sb.append(j);
        sb.append(" system time ms: ");
        sb.append(j6);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f6380S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f6381T);
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeLong(this.f6382U);
        AbstractC0359z.k(parcel, 4, 8);
        parcel.writeLong(this.f6383V);
        AbstractC0359z.m(parcel, l6);
    }
}
