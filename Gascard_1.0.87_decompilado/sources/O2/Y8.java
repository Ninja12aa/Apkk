package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y8 extends AbstractC1868a {
    public static final Parcelable.Creator<Y8> CREATOR = new C0154a(26);

    /* renamed from: H, reason: collision with root package name */
    public final String f2707H;

    /* renamed from: L, reason: collision with root package name */
    public final String f2708L;

    /* renamed from: M, reason: collision with root package name */
    public final int f2709M;

    public Y8(String str, int i6, String str2) {
        this.f2707H = str;
        this.f2708L = str2;
        this.f2709M = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f2707H);
        AbstractC0332r8.g(parcel, 2, this.f2708L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f2709M);
        AbstractC0332r8.m(parcel, l4);
    }
}
