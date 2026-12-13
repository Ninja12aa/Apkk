package J3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class T extends AbstractC1390a {
    public static final Parcelable.Creator<T> CREATOR = new H3.b(7);

    /* renamed from: a, reason: collision with root package name */
    public final byte[][] f3698a;

    public T(byte[][] bArr) {
        com.google.android.gms.common.internal.D.b(bArr != null);
        com.google.android.gms.common.internal.D.b(1 == ((bArr.length & 1) ^ 1));
        int i9 = 0;
        while (i9 < bArr.length) {
            com.google.android.gms.common.internal.D.b(i9 == 0 || bArr[i9] != null);
            int i10 = i9 + 1;
            com.google.android.gms.common.internal.D.b(bArr[i10] != null);
            int length = bArr[i10].length;
            com.google.android.gms.common.internal.D.b(length == 32 || length == 64);
            i9 += 2;
        }
        this.f3698a = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof T) {
            return Arrays.deepEquals(this.f3698a, ((T) obj).f3698a);
        }
        return false;
    }

    public final int hashCode() {
        int i9 = 0;
        for (byte[] bArr : this.f3698a) {
            i9 ^= Arrays.hashCode(new Object[]{bArr});
        }
        return i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        byte[][] bArr = this.f3698a;
        if (bArr != null) {
            int R9 = p8.a.R(1, parcel);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            p8.a.S(R9, parcel);
        }
        p8.a.S(R8, parcel);
    }
}
