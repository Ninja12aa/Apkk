package o3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class d extends AbstractC1390a {
    public static final Parcelable.Creator<d> CREATOR = new com.google.android.material.datepicker.n(26);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14576a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f14577b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14578c;

    public d(boolean z8, byte[] bArr, String str) {
        if (z8) {
            D.g(bArr);
            D.g(str);
        }
        this.f14576a = z8;
        this.f14577b = bArr;
        this.f14578c = str;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f14576a == dVar.f14576a && Arrays.equals(this.f14577b, dVar.f14577b) && ((str = this.f14578c) == (str2 = dVar.f14578c) || (str != null && str.equals(str2)));
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14577b) + (Arrays.hashCode(new Object[]{Boolean.valueOf(this.f14576a), this.f14578c}) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f14576a ? 1 : 0);
        p8.a.F(parcel, 2, this.f14577b, false);
        p8.a.L(parcel, 3, this.f14578c, false);
        p8.a.S(R8, parcel);
    }
}
