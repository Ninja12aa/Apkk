package L2;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import t2.InterfaceC1718n;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s extends AbstractC1868a implements InterfaceC1718n {
    public static final Parcelable.Creator<s> CREATOR = new F(13);

    /* renamed from: H, reason: collision with root package name */
    public final Status f1916H;

    public s(Status status) {
        this.f1916H = status;
    }

    @Override // t2.InterfaceC1718n
    public final Status a() {
        return this.f1916H;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f1916H, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
