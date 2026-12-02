package T2;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends AbstractC1868a {
    public static final Parcelable.Creator<h> CREATOR = new F(23);

    /* renamed from: H, reason: collision with root package name */
    public final int f4254H;

    /* renamed from: L, reason: collision with root package name */
    public final int f4255L;

    /* renamed from: M, reason: collision with root package name */
    public final long f4256M;

    /* renamed from: Q, reason: collision with root package name */
    public final long f4257Q;

    public h(int i6, int i7, long j, long j6) {
        this.f4254H = i6;
        this.f4255L = i7;
        this.f4256M = j;
        this.f4257Q = j6;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f4254H == hVar.f4254H && this.f4255L == hVar.f4255L && this.f4256M == hVar.f4256M && this.f4257Q == hVar.f4257Q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f4255L), Integer.valueOf(this.f4254H), Long.valueOf(this.f4257Q), Long.valueOf(this.f4256M)});
    }

    public final String toString() {
        int i6 = this.f4254H;
        int length = String.valueOf(i6).length();
        int i7 = this.f4255L;
        int length2 = String.valueOf(i7).length();
        long j = this.f4257Q;
        int length3 = String.valueOf(j).length();
        long j6 = this.f4256M;
        StringBuilder sb = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j6).length());
        sb.append("NetworkLocationStatus: Wifi status: ");
        sb.append(i6);
        sb.append(" Cell status: ");
        sb.append(i7);
        sb.append(" elapsed time NS: ");
        sb.append(j);
        sb.append(" system time ms: ");
        sb.append(j6);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f4254H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f4255L);
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeLong(this.f4256M);
        AbstractC0332r8.k(parcel, 4, 8);
        parcel.writeLong(this.f4257Q);
        AbstractC0332r8.m(parcel, l4);
    }
}
