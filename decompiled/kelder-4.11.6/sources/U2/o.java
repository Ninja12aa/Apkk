package U2;

import X2.AbstractC0359z;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;

/* loaded from: classes.dex */
public final class o extends G2.a {
    public static final Parcelable.Creator<o> CREATOR = new H(27);

    /* renamed from: S, reason: collision with root package name */
    public final int f3165S;

    /* renamed from: T, reason: collision with root package name */
    public final IBinder f3166T;

    /* renamed from: U, reason: collision with root package name */
    public final IBinder f3167U;

    /* renamed from: V, reason: collision with root package name */
    public final PendingIntent f3168V;

    /* renamed from: W, reason: collision with root package name */
    public final String f3169W;

    public o(int i5, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f3165S = i5;
        this.f3166T = iBinder;
        this.f3167U = iBinder2;
        this.f3168V = pendingIntent;
        this.f3169W = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f3165S);
        AbstractC0359z.e(parcel, 2, this.f3166T);
        AbstractC0359z.e(parcel, 3, this.f3167U);
        AbstractC0359z.g(parcel, 4, this.f3168V, i5);
        AbstractC0359z.h(parcel, 6, this.f3169W);
        AbstractC0359z.m(parcel, l6);
    }
}
