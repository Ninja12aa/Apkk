package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class Z extends AbstractC1390a {
    public static final Parcelable.Creator<Z> CREATOR = new Y(6);

    /* renamed from: a, reason: collision with root package name */
    public final long f3706a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3707b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3708c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f3709d;

    public Z(long j9, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.f3706a = j9;
        com.google.android.gms.common.internal.D.g(bArr);
        this.f3707b = bArr;
        com.google.android.gms.common.internal.D.g(bArr2);
        this.f3708c = bArr2;
        com.google.android.gms.common.internal.D.g(bArr3);
        this.f3709d = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z8 = (Z) obj;
        return this.f3706a == z8.f3706a && Arrays.equals(this.f3707b, z8.f3707b) && Arrays.equals(this.f3708c, z8.f3708c) && Arrays.equals(this.f3709d, z8.f3709d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f3706a), this.f3707b, this.f3708c, this.f3709d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 8);
        parcel.writeLong(this.f3706a);
        p8.a.F(parcel, 2, this.f3707b, false);
        p8.a.F(parcel, 3, this.f3708c, false);
        p8.a.F(parcel, 4, this.f3709d, false);
        p8.a.S(R8, parcel);
    }
}
