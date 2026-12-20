package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import p275r5.C3246o;
import p275r5.C3247p;

/* JADX INFO: renamed from: Q5.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class C1030s extends p291s5.a {

    @NonNull
    public static final Parcelable.Creator<C1030s> CREATOR = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Float f6281b;

    public C1030s(int i10, Float f10) {
        boolean z10 = true;
        if (i10 != 1 && (f10 == null || f10.floatValue() < 0.0f)) {
            z10 = false;
        }
        C3247p.a("Invalid PatternItem: type=" + i10 + " length=" + f10, z10);
        this.f6280a = i10;
        this.f6281b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030s)) {
            return false;
        }
        C1030s c1030s = (C1030s) obj;
        return this.f6280a == c1030s.f6280a && C3246o.a(this.f6281b, c1030s.f6281b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f6280a), this.f6281b});
    }

    @NonNull
    public String toString() {
        return "[PatternItem: type=" + this.f6280a + " length=" + this.f6281b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f6280a);
        p291s5.c.d(parcel, 3, this.f6281b);
        p291s5.c.q(iP, parcel);
    }
}
