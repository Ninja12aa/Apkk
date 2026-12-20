package N5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class v extends p291s5.a {
    public static final Parcelable.Creator<v> CREATOR = new w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5053d;

    public v(int i10, int i11, long j10, long j11) {
        this.f5050a = i10;
        this.f5051b = i11;
        this.f5052c = j10;
        this.f5053d = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f5050a == vVar.f5050a && this.f5051b == vVar.f5051b && this.f5052c == vVar.f5052c && this.f5053d == vVar.f5053d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5051b), Integer.valueOf(this.f5050a), Long.valueOf(this.f5053d), Long.valueOf(this.f5052c)});
    }

    public final String toString() {
        int i10 = this.f5050a;
        int length = String.valueOf(i10).length();
        int i11 = this.f5051b;
        int length2 = String.valueOf(i11).length();
        long j10 = this.f5053d;
        int length3 = String.valueOf(j10).length();
        long j11 = this.f5052c;
        StringBuilder sb2 = new StringBuilder(length + 50 + length2 + 18 + length3 + 17 + String.valueOf(j11).length());
        sb2.append("NetworkLocationStatus: Wifi status: ");
        sb2.append(i10);
        sb2.append(" Cell status: ");
        sb2.append(i11);
        sb2.append(" elapsed time NS: ");
        sb2.append(j10);
        sb2.append(" system time ms: ");
        sb2.append(j11);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f5050a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f5051b);
        p291s5.c.o(parcel, 3, 8);
        parcel.writeLong(this.f5052c);
        p291s5.c.o(parcel, 4, 8);
        parcel.writeLong(this.f5053d);
        p291s5.c.q(iP, parcel);
    }
}
