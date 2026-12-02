package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y extends AbstractC1868a {
    public static final Parcelable.Creator<y> CREATOR = new u(4);

    /* renamed from: H, reason: collision with root package name */
    public z f5167H;

    /* renamed from: L, reason: collision with root package name */
    public q f5168L;

    /* renamed from: M, reason: collision with root package name */
    public n f5169M;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y) {
            y yVar = (y) obj;
            if (v2.v.k(this.f5167H, yVar.f5167H) && v2.v.k(this.f5168L, yVar.f5168L) && v2.v.k(this.f5169M, yVar.f5169M)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5167H, this.f5168L, this.f5169M});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f5167H, i6);
        AbstractC0332r8.f(parcel, 2, this.f5168L, i6);
        AbstractC0332r8.f(parcel, 3, this.f5169M, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
