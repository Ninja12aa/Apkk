package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        long jT = 0;
        long jT2 = 0;
        String strG = null;
        C1223z c1223z = null;
        String strG2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 3) {
                c1223z = (C1223z) p291s5.b.f(parcel, i10, C1223z.CREATOR);
            } else if (c10 == 4) {
                strG2 = p291s5.b.g(parcel, i10);
            } else if (c10 == 5) {
                jT = p291s5.b.t(parcel, i10);
            } else if (c10 != 6) {
                p291s5.b.w(parcel, i10);
            } else {
                jT2 = p291s5.b.t(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C(strG, c1223z, strG2, jT, jT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C[i10];
    }
}
