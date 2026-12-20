package M5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        byte[] bArrB = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                p291s5.b.w(parcel, i10);
            } else {
                bArrB = p291s5.b.b(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new h(bArrB);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new h[i10];
    }
}
