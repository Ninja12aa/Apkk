package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B extends AbstractC1868a {
    public static final Parcelable.Creator<B> CREATOR = new u(7);

    /* renamed from: H, reason: collision with root package name */
    public long f5040H;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof B) {
            return v2.v.k(Long.valueOf(this.f5040H), Long.valueOf(((B) obj).f5040H));
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f5040H)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        long j = this.f5040H;
        AbstractC0332r8.k(parcel, 1, 8);
        parcel.writeLong(j);
        AbstractC0332r8.m(parcel, l4);
    }
}
