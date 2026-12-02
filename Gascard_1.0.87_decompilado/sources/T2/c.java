package T2;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends AbstractC1868a {
    public static final Parcelable.Creator<c> CREATOR = new F(20);

    /* renamed from: H, reason: collision with root package name */
    public final List f4240H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f4241L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f4242M;

    public c(ArrayList arrayList, boolean z3, boolean z4) {
        this.f4240H = arrayList;
        this.f4241L = z3;
        this.f4242M = z4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.j(parcel, 1, Collections.unmodifiableList(this.f4240H));
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f4241L ? 1 : 0);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f4242M ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
