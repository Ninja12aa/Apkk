package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y extends AbstractC1868a {
    public static final Parcelable.Creator<y> CREATOR = new F(28);

    /* renamed from: H, reason: collision with root package name */
    public final int f4919H;

    /* renamed from: L, reason: collision with root package name */
    public final int f4920L;

    /* renamed from: M, reason: collision with root package name */
    public final byte[] f4921M;

    public y(byte[] bArr, int i6, int i7) {
        this.f4919H = i6;
        this.f4920L = i7;
        this.f4921M = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f4919H);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f4920L);
        AbstractC0332r8.b(parcel, 4, this.f4921M);
        AbstractC0332r8.m(parcel, l4);
    }
}
