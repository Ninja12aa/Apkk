package Q5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        C1031t.b bVar = null;
        int iS = 0;
        int iS2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 3) {
                iS2 = p291s5.b.s(parcel, i10);
            } else if (c10 != 4) {
                p291s5.b.w(parcel, i10);
            } else {
                bVar = (C1031t.b) p291s5.b.f(parcel, i10, C1031t.b.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1031t(iS, iS2, bVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1031t[i10];
    }
}
