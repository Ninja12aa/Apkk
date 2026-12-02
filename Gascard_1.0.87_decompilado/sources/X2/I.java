package X2;

import O2.AbstractC0332r8;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I extends AbstractC1868a {
    public static final Parcelable.Creator<I> CREATOR = new W2.E(11);

    /* renamed from: H, reason: collision with root package name */
    public w[] f5048H;

    /* renamed from: L, reason: collision with root package name */
    public Bitmap f5049L;

    /* renamed from: M, reason: collision with root package name */
    public Bitmap f5050M;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I) {
            I i6 = (I) obj;
            if (Arrays.equals(this.f5048H, i6.f5048H) && v2.v.k(this.f5049L, i6.f5049L) && v2.v.k(this.f5050M, i6.f5050M)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f5048H)), this.f5049L, this.f5050M});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.i(parcel, 1, this.f5048H, i6);
        AbstractC0332r8.f(parcel, 2, this.f5049L, i6);
        AbstractC0332r8.f(parcel, 3, this.f5050M, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
