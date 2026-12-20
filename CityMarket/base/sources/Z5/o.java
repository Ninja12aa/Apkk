package Z5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        d dVar = null;
        f fVar = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 3) {
                dVar = (d) p291s5.b.f(parcel, i10, d.CREATOR);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                fVar = (f) p291s5.b.f(parcel, i10, f.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new c(strG, dVar, fVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new c[i10];
    }
}
