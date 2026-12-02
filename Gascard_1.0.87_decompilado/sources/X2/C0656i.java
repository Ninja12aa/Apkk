package X2;

import O2.AbstractC0332r8;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: X2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0656i extends AbstractC1868a {
    public static final Parcelable.Creator<C0656i> CREATOR = new W2.E(18);

    /* renamed from: H, reason: collision with root package name */
    public j f5117H;

    /* renamed from: L, reason: collision with root package name */
    public Bitmap f5118L;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0656i) {
            C0656i c0656i = (C0656i) obj;
            if (v2.v.k(this.f5117H, c0656i.f5117H) && v2.v.k(this.f5118L, c0656i.f5118L)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5117H, this.f5118L});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f5117H, i6);
        AbstractC0332r8.f(parcel, 2, this.f5118L, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
