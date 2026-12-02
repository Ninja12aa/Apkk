package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N8 extends AbstractC1868a {
    public static final Parcelable.Creator<N8> CREATOR = new C0154a(13);

    /* renamed from: H, reason: collision with root package name */
    public final int f2525H;

    /* renamed from: L, reason: collision with root package name */
    public final String[] f2526L;

    public N8(int i6, String[] strArr) {
        this.f2525H = i6;
        this.f2526L = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f2525H);
        AbstractC0332r8.h(parcel, 2, this.f2526L);
        AbstractC0332r8.m(parcel, l4);
    }
}
