package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class W extends AbstractC1390a {
    public static final Parcelable.Creator<W> CREATOR = new H3.b(27);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f3701a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f3702b;

    public W(byte[] bArr, byte[] bArr2) {
        this.f3701a = bArr;
        this.f3702b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof W)) {
            return false;
        }
        W w9 = (W) obj;
        return Arrays.equals(this.f3701a, w9.f3701a) && Arrays.equals(this.f3702b, w9.f3702b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3701a, this.f3702b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.F(parcel, 1, this.f3701a, false);
        p8.a.F(parcel, 2, this.f3702b, false);
        p8.a.S(R8, parcel);
    }
}
