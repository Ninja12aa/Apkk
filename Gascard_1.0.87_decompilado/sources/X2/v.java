package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v extends AbstractC1868a {
    public static final Parcelable.Creator<v> CREATOR = new u(1);

    /* renamed from: H, reason: collision with root package name */
    public byte[] f5148H;

    /* renamed from: L, reason: collision with root package name */
    public long f5149L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (Arrays.equals(this.f5148H, vVar.f5148H) && v2.v.k(Long.valueOf(this.f5149L), Long.valueOf(vVar.f5149L))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5148H)), Long.valueOf(this.f5149L)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.b(parcel, 1, this.f5148H);
        long j = this.f5149L;
        AbstractC0332r8.k(parcel, 2, 8);
        parcel.writeLong(j);
        AbstractC0332r8.m(parcel, l4);
    }
}
