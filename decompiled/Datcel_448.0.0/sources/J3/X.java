package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class X extends AbstractC1390a {
    public static final Parcelable.Creator<X> CREATOR = new H3.b(28);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3703a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3704b;

    public X(boolean z8, byte[] bArr) {
        this.f3703a = z8;
        this.f3704b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof X)) {
            return false;
        }
        X x8 = (X) obj;
        return this.f3703a == x8.f3703a && Arrays.equals(this.f3704b, x8.f3704b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3703a), this.f3704b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f3703a ? 1 : 0);
        p8.a.F(parcel, 2, this.f3704b, false);
        p8.a.S(R8, parcel);
    }
}
