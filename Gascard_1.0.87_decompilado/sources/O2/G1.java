package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G1 extends AbstractC1868a {
    public static final Parcelable.Creator<G1> CREATOR = new C0154a(9);

    /* renamed from: H, reason: collision with root package name */
    public int f2390H;

    /* renamed from: L, reason: collision with root package name */
    public String[] f2391L;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f2390H;
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.h(parcel, 3, this.f2391L);
        AbstractC0332r8.m(parcel, l4);
    }
}
