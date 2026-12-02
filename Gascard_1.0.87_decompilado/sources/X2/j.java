package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends AbstractC1868a {
    public static final Parcelable.Creator<j> CREATOR = new W2.E(19);

    /* renamed from: H, reason: collision with root package name */
    public int f5119H;

    /* renamed from: L, reason: collision with root package name */
    public String f5120L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (v2.v.k(Integer.valueOf(this.f5119H), Integer.valueOf(jVar.f5119H)) && v2.v.k(this.f5120L, jVar.f5120L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5119H), this.f5120L});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f5119H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.g(parcel, 2, this.f5120L);
        AbstractC0332r8.m(parcel, l4);
    }
}
