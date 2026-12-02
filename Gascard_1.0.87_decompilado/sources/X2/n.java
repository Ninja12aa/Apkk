package X2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends AbstractC1868a {
    public static final Parcelable.Creator<n> CREATOR = new W2.E(24);

    /* renamed from: H, reason: collision with root package name */
    public int f5133H;

    /* renamed from: L, reason: collision with root package name */
    public C0651d f5134L;

    /* renamed from: M, reason: collision with root package name */
    public o f5135M;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (v2.v.k(Integer.valueOf(this.f5133H), Integer.valueOf(nVar.f5133H)) && v2.v.k(this.f5134L, nVar.f5134L) && v2.v.k(this.f5135M, nVar.f5135M)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5133H), this.f5134L, this.f5135M});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f5133H;
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.f(parcel, 2, this.f5134L, i6);
        AbstractC0332r8.f(parcel, 3, this.f5135M, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
