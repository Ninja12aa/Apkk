package p323u5;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            if (((char) i10) != 1) {
                b.w(parcel, i10);
            } else {
                pendingIntent = (PendingIntent) b.f(parcel, i10, PendingIntent.CREATOR);
            }
        }
        b.l(parcel, iX);
        return new c(pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
