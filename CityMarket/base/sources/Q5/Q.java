package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        float fP = 0.0f;
        float fP2 = 0.0f;
        boolean zM = true;
        boolean zM2 = false;
        IBinder iBinderR = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                iBinderR = p291s5.b.r(parcel, i10);
            } else if (c10 == 3) {
                zM2 = p291s5.b.m(parcel, i10);
            } else if (c10 == 4) {
                fP = p291s5.b.p(parcel, i10);
            } else if (c10 == 5) {
                zM = p291s5.b.m(parcel, i10);
            } else if (c10 != 6) {
                p291s5.b.w(parcel, i10);
            } else {
                fP2 = p291s5.b.p(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new G(iBinderR, zM2, fP, zM, fP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new G[i10];
    }
}
