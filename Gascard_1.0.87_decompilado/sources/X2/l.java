package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends AbstractC1868a {
    public static final Parcelable.Creator<l> CREATOR = new W2.E(21);

    /* renamed from: H, reason: collision with root package name */
    public byte[] f5130H;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return Arrays.equals(this.f5130H, ((l) obj).f5130H);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5130H))});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.b(parcel, 1, this.f5130H);
        AbstractC0332r8.m(parcel, l4);
    }
}
