package v2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends AbstractC1868a {
    public static final Parcelable.Creator<m> CREATOR = new C1483f(16);

    /* renamed from: H, reason: collision with root package name */
    public final int f13801H;

    /* renamed from: L, reason: collision with root package name */
    public List f13802L;

    public m(int i6, List list) {
        this.f13801H = i6;
        this.f13802L = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f13801H);
        AbstractC0332r8.j(parcel, 2, this.f13802L);
        AbstractC0332r8.m(parcel, l4);
    }
}
