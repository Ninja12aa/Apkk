package K3;

import J3.Y;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class g extends AbstractC1390a {
    public static final Parcelable.Creator<g> CREATOR = new Y(16);

    /* renamed from: a, reason: collision with root package name */
    public final int f4083a;

    /* renamed from: b, reason: collision with root package name */
    public final f f4084b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f4085c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4086d;

    public g(int i9, String str, String str2, byte[] bArr) {
        this.f4083a = i9;
        try {
            this.f4084b = f.a(str);
            this.f4085c = bArr;
            this.f4086d = str2;
        } catch (e e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!Arrays.equals(this.f4085c, gVar.f4085c) || this.f4084b != gVar.f4084b) {
            return false;
        }
        String str = gVar.f4086d;
        String str2 = this.f4086d;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = ((Arrays.hashCode(this.f4085c) + 31) * 31) + this.f4084b.hashCode();
        String str = this.f4086d;
        return (hashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f4083a);
        p8.a.L(parcel, 2, this.f4084b.f4082a, false);
        p8.a.F(parcel, 3, this.f4085c, false);
        p8.a.L(parcel, 4, this.f4086d, false);
        p8.a.S(R8, parcel);
    }
}
