package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends AbstractC1868a {
    public static final Parcelable.Creator<m> CREATOR = new E(6);

    /* renamed from: H, reason: collision with root package name */
    public final String f4865H;

    public m(String str) {
        v2.v.h("json must not be null", str);
        this.f4865H = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 2, this.f4865H);
        AbstractC0332r8.m(parcel, l4);
    }
}
