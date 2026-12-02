package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class W8 extends AbstractC1868a {
    public static final Parcelable.Creator<W8> CREATOR = new C0154a(24);

    /* renamed from: H, reason: collision with root package name */
    public final String f2680H;

    /* renamed from: L, reason: collision with root package name */
    public final String f2681L;

    public W8(String str, String str2) {
        this.f2680H = str;
        this.f2681L = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 1, this.f2680H);
        AbstractC0332r8.g(parcel, 2, this.f2681L);
        AbstractC0332r8.m(parcel, l4);
    }
}
