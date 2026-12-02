package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends AbstractC1868a {
    public static final Parcelable.Creator<m> CREATOR = new W2.E(23);

    /* renamed from: H, reason: collision with root package name */
    public String f5131H;

    /* renamed from: L, reason: collision with root package name */
    public String f5132L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (v2.v.k(this.f5131H, mVar.f5131H) && v2.v.k(this.f5132L, mVar.f5132L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5131H, this.f5132L});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f5131H);
        AbstractC0332r8.g(parcel, 2, this.f5132L);
        AbstractC0332r8.m(parcel, l4);
    }
}
