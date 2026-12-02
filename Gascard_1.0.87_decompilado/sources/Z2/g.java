package Z2;

import O2.AbstractC0332r8;
import X2.u;
import android.os.Parcel;
import android.os.Parcelable;
import v2.s;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends AbstractC1868a {
    public static final Parcelable.Creator<g> CREATOR = new u(17);

    /* renamed from: H, reason: collision with root package name */
    public final int f5344H;

    /* renamed from: L, reason: collision with root package name */
    public final s2.b f5345L;

    /* renamed from: M, reason: collision with root package name */
    public final s f5346M;

    public g(int i6, s2.b bVar, s sVar) {
        this.f5344H = i6;
        this.f5345L = bVar;
        this.f5346M = sVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f5344H);
        AbstractC0332r8.f(parcel, 2, this.f5345L, i6);
        AbstractC0332r8.f(parcel, 3, this.f5346M, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
