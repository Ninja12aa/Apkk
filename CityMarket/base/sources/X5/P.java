package X5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                p291s5.b.w(parcel, i10);
            } else {
                pendingIntent = (PendingIntent) p291s5.b.f(parcel, i10, PendingIntent.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1268h(pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1268h[i10];
    }
}
