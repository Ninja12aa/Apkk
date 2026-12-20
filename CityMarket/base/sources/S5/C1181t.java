package S5;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: renamed from: S5.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1181t extends p291s5.a {
    public static final Parcelable.Creator<C1181t> CREATOR = new C1188u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7624d;

    public C1181t(String str, String str2, int i10, long j10) {
        this.f7621a = str;
        this.f7622b = str2;
        this.f7623c = i10;
        this.f7624d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1181t)) {
            return false;
        }
        C1181t c1181t = (C1181t) obj;
        return Objects.equals(this.f7621a, c1181t.f7621a) && Objects.equals(this.f7622b, c1181t.f7622b) && this.f7623c == c1181t.f7623c && this.f7624d == c1181t.f7624d;
    }

    public final int hashCode() {
        return Objects.hash(this.f7621a, this.f7622b, Integer.valueOf(this.f7623c), Long.valueOf(this.f7624d));
    }

    public final String toString() {
        String str = this.f7621a;
        int length = String.valueOf(str).length();
        String str2 = this.f7622b;
        int length2 = String.valueOf(str2).length();
        int i10 = this.f7623c;
        int length3 = String.valueOf(i10).length();
        long j10 = this.f7624d;
        StringBuilder sb2 = new StringBuilder(length + 54 + length2 + 9 + length3 + 6 + String.valueOf(j10).length() + 1);
        Dc.a.q(sb2, "DiagnosticSignalParcel{signalName='", str, "', signalMetadata='", str2);
        sb2.append("', count=");
        sb2.append(i10);
        sb2.append(", sum=");
        sb2.append(j10);
        sb2.append('}');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 2, this.f7621a);
        p291s5.c.j(parcel, 3, this.f7622b);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f7623c);
        p291s5.c.o(parcel, 5, 8);
        parcel.writeLong(this.f7624d);
        p291s5.c.q(iP, parcel);
    }
}
