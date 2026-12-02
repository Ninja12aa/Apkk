package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F extends AbstractC1868a {
    public static final Parcelable.Creator<F> CREATOR = new u(11);

    /* renamed from: H, reason: collision with root package name */
    public k[] f5044H;

    /* renamed from: L, reason: collision with root package name */
    public int f5045L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof F) {
            F f2 = (F) obj;
            if (Arrays.equals(this.f5044H, f2.f5044H) && v2.v.k(Integer.valueOf(this.f5045L), Integer.valueOf(f2.f5045L))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5044H)), Integer.valueOf(this.f5045L)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.i(parcel, 1, this.f5044H, i6);
        int i7 = this.f5045L;
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.m(parcel, l4);
    }
}
