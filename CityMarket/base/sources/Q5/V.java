package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        int iS = 0;
        String strG = null;
        IBinder iBinderR = null;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 3) {
                iBinderR = p291s5.b.r(parcel, i10);
            } else if (c10 == 4) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                iS2 = p291s5.b.s(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1031t.b(strG, iBinderR, iS, iS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1031t.b[i10];
    }
}
