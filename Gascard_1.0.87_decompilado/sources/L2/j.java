package L2;

import O2.AbstractC0332r8;
import W2.F;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends AbstractC1868a {
    public static final Parcelable.Creator<j> CREATOR = new F(9);

    /* renamed from: H, reason: collision with root package name */
    public final int f1890H;

    /* renamed from: L, reason: collision with root package name */
    public final IBinder f1891L;

    /* renamed from: M, reason: collision with root package name */
    public final IBinder f1892M;

    /* renamed from: Q, reason: collision with root package name */
    public final PendingIntent f1893Q;

    /* renamed from: X, reason: collision with root package name */
    public final String f1894X;

    public j(int i6, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f1890H = i6;
        this.f1891L = iBinder;
        this.f1892M = iBinder2;
        this.f1893Q = pendingIntent;
        this.f1894X = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f1890H);
        AbstractC0332r8.d(parcel, 2, this.f1891L);
        AbstractC0332r8.d(parcel, 3, this.f1892M);
        AbstractC0332r8.f(parcel, 4, this.f1893Q, i6);
        AbstractC0332r8.g(parcel, 6, this.f1894X);
        AbstractC0332r8.m(parcel, l4);
    }
}
