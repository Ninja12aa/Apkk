package p243p5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<f> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34420d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static final class a {
    }

    static {
        new a();
        new f(-1, -1, 0, true);
        CREATOR = new u();
    }

    public f(int i10, int i11, int i12, boolean z10) {
        this.f34417a = i10;
        this.f34418b = i11;
        this.f34419c = i12;
        this.f34420d = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f34417a == fVar.f34417a && this.f34418b == fVar.f34418b && this.f34419c == fVar.f34419c && this.f34420d == fVar.f34420d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f34417a), Integer.valueOf(this.f34418b), Integer.valueOf(this.f34419c), Boolean.valueOf(this.f34420d)});
    }

    @NonNull
    public final String toString() {
        int i10 = this.f34417a;
        int length = String.valueOf(i10).length();
        int i11 = this.f34418b;
        int length2 = String.valueOf(i11).length();
        int i12 = this.f34419c;
        int length3 = String.valueOf(i12).length();
        boolean z10 = this.f34420d;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z10).length() + 1);
        sb2.append("ComplianceOptions{callerProductId=");
        sb2.append(i10);
        sb2.append(", dataOwnerProductId=");
        sb2.append(i11);
        sb2.append(", processingReason=");
        sb2.append(i12);
        sb2.append(", isUserData=");
        sb2.append(z10);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f34417a);
        c.o(parcel, 2, 4);
        parcel.writeInt(this.f34418b);
        c.o(parcel, 3, 4);
        parcel.writeInt(this.f34419c);
        c.o(parcel, 4, 4);
        parcel.writeInt(this.f34420d ? 1 : 0);
        c.q(iP, parcel);
    }
}
