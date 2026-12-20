package N5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.identity.ClientIdentity;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        ClientIdentity clientIdentity = null;
        int iS = 0;
        boolean zM = false;
        long jT = Long.MAX_VALUE;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                jT = p291s5.b.t(parcel, i10);
            } else if (c10 == 2) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 3) {
                zM = p291s5.b.m(parcel, i10);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                clientIdentity = (ClientIdentity) p291s5.b.f(parcel, i10, ClientIdentity.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new f(jT, iS, zM, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new f[i10];
    }
}
