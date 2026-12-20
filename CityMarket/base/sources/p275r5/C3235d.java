package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p291s5.a;
import p291s5.c;

/* JADX INFO: renamed from: r5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3235d extends a {

    @NonNull
    public static final Parcelable.Creator<C3235d> CREATOR = new C3253w();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35550b;

    public C3235d(int i10, String str) {
        this.f35549a = i10;
        this.f35550b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3235d)) {
            return false;
        }
        C3235d c3235d = (C3235d) obj;
        return c3235d.f35549a == this.f35549a && C3246o.a(c3235d.f35550b, this.f35550b);
    }

    public final int hashCode() {
        return this.f35549a;
    }

    @NonNull
    public final String toString() {
        int i10 = this.f35549a;
        int length = String.valueOf(i10).length();
        String str = this.f35550b;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb2.append(i10);
        sb2.append(":");
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f35549a);
        c.j(parcel, 2, this.f35550b);
        c.q(iP, parcel);
    }
}
