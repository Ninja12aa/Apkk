package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S8 extends AbstractC1868a {
    public static final Parcelable.Creator<S8> CREATOR = new C0154a(20);

    /* renamed from: H, reason: collision with root package name */
    public final int f2628H;

    /* renamed from: L, reason: collision with root package name */
    public final String f2629L;

    /* renamed from: M, reason: collision with root package name */
    public final String f2630M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f2631Q;

    public S8(int i6, String str, String str2, String str3) {
        this.f2628H = i6;
        this.f2629L = str;
        this.f2630M = str2;
        this.f2631Q = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f2628H);
        AbstractC0332r8.g(parcel, 2, this.f2629L);
        AbstractC0332r8.g(parcel, 3, this.f2630M);
        AbstractC0332r8.g(parcel, 4, this.f2631Q);
        AbstractC0332r8.m(parcel, l4);
    }
}
