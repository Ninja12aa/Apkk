package I2;

import X2.AbstractC0359z;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;

/* loaded from: classes.dex */
public final class b extends G2.a {
    public static final Parcelable.Creator<b> CREATOR = new H(24);

    /* renamed from: S, reason: collision with root package name */
    public final PendingIntent f2106S;

    public b(PendingIntent pendingIntent) {
        this.f2106S = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 1, this.f2106S, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
