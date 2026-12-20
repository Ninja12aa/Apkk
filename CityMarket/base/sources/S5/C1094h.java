package S5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: S5.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1094h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        long jT = 0;
        long jT2 = 0;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                jT = p291s5.b.t(parcel, i10);
            } else if (c10 == 2) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 != 3) {
                p291s5.b.w(parcel, i10);
            } else {
                jT2 = p291s5.b.t(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1086g(jT, iS, jT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1086g[i10];
    }
}
