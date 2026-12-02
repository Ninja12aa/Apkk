package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s extends AbstractC1868a {
    public static final Parcelable.Creator<s> CREATOR = new W2.E(29);

    /* renamed from: H, reason: collision with root package name */
    public int f5143H;

    /* renamed from: L, reason: collision with root package name */
    public r[] f5144L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (v2.v.k(Integer.valueOf(this.f5143H), Integer.valueOf(sVar.f5143H)) && Arrays.equals(this.f5144L, sVar.f5144L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5143H), Integer.valueOf(Arrays.hashCode(this.f5144L))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f5143H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.i(parcel, 2, this.f5144L, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
