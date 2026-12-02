package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r extends AbstractC1868a {
    public static final Parcelable.Creator<r> CREATOR = new W2.E(28);

    /* renamed from: H, reason: collision with root package name */
    public String f5140H;

    /* renamed from: L, reason: collision with root package name */
    public long f5141L;

    /* renamed from: M, reason: collision with root package name */
    public String f5142M;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (v2.v.k(this.f5140H, rVar.f5140H) && v2.v.k(Long.valueOf(this.f5141L), Long.valueOf(rVar.f5141L)) && v2.v.k(this.f5142M, rVar.f5142M)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5140H, Long.valueOf(this.f5141L), this.f5142M});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f5140H);
        long j = this.f5141L;
        AbstractC0332r8.k(parcel, 2, 8);
        parcel.writeLong(j);
        AbstractC0332r8.g(parcel, 3, this.f5142M);
        AbstractC0332r8.m(parcel, l4);
    }
}
