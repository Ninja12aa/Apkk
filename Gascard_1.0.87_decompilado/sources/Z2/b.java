package Z2;

import O2.AbstractC0332r8;
import X2.u;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import t2.InterfaceC1718n;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends AbstractC1868a implements InterfaceC1718n {
    public static final Parcelable.Creator<b> CREATOR = new u(14);

    /* renamed from: H, reason: collision with root package name */
    public final int f5337H;

    /* renamed from: L, reason: collision with root package name */
    public final int f5338L;

    /* renamed from: M, reason: collision with root package name */
    public final Intent f5339M;

    public b(int i6, int i7, Intent intent) {
        this.f5337H = i6;
        this.f5338L = i7;
        this.f5339M = intent;
    }

    @Override // t2.InterfaceC1718n
    public final Status a() {
        if (this.f5338L == 0) {
            return Status.f6531X;
        }
        return Status.f6535b0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f5337H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f5338L);
        AbstractC0332r8.f(parcel, 3, this.f5339M, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
