package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t extends AbstractC1868a {
    public static final Parcelable.Creator<t> CREATOR = new u(0);

    /* renamed from: H, reason: collision with root package name */
    public boolean f5145H;

    /* renamed from: L, reason: collision with root package name */
    public byte[] f5146L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (v2.v.k(Boolean.valueOf(this.f5145H), Boolean.valueOf(tVar.f5145H)) && Arrays.equals(this.f5146L, tVar.f5146L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f5145H), Integer.valueOf(Arrays.hashCode(this.f5146L))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        boolean z3 = this.f5145H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0332r8.b(parcel, 2, this.f5146L);
        AbstractC0332r8.m(parcel, l4);
    }
}
