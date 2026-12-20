package M5;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String[] strArrH = null;
        int[] iArrD = null;
        RemoteViews remoteViews = null;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                strArrH = p291s5.b.h(parcel, i10);
            } else if (c10 == 2) {
                iArrD = p291s5.b.d(parcel, i10);
            } else if (c10 == 3) {
                remoteViews = (RemoteViews) p291s5.b.f(parcel, i10, RemoteViews.CREATOR);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                bArrB = p291s5.b.b(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new n(strArrH, iArrD, remoteViews, bArrB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new n[i10];
    }
}
