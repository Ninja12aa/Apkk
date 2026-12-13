package K3;

import J3.Y;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class d extends AbstractC1390a {
    public static final Parcelable.Creator<d> CREATOR = new Y(14);

    /* renamed from: a, reason: collision with root package name */
    public final int f4076a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f4077b;

    /* renamed from: c, reason: collision with root package name */
    public final f f4078c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f4079d;

    public d(int i9, byte[] bArr, String str, ArrayList arrayList) {
        this.f4076a = i9;
        this.f4077b = bArr;
        try {
            this.f4078c = f.a(str);
            this.f4079d = arrayList;
        } catch (e e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!Arrays.equals(this.f4077b, dVar.f4077b) || !this.f4078c.equals(dVar.f4078c)) {
            return false;
        }
        ArrayList arrayList = this.f4079d;
        ArrayList arrayList2 = dVar.f4079d;
        if (arrayList == null && arrayList2 == null) {
            return true;
        }
        return arrayList != null && arrayList2 != null && arrayList.containsAll(arrayList2) && arrayList2.containsAll(arrayList);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f4077b)), this.f4078c, this.f4079d});
    }

    public final String toString() {
        ArrayList arrayList = this.f4079d;
        String obj = arrayList == null ? "null" : arrayList.toString();
        byte[] bArr = this.f4077b;
        StringBuilder l = h.e.l("{keyHandle: ", bArr == null ? null : Base64.encodeToString(bArr, 0), ", version: ");
        l.append(this.f4078c);
        l.append(", transports: ");
        l.append(obj);
        l.append("}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f4076a);
        p8.a.F(parcel, 2, this.f4077b, false);
        p8.a.L(parcel, 3, this.f4078c.f4082a, false);
        p8.a.O(parcel, 4, this.f4079d, false);
        p8.a.S(R8, parcel);
    }
}
