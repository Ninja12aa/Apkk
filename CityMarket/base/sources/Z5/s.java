package Z5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        String strG = null;
        String strG2 = null;
        f fVar = null;
        g gVar = null;
        g gVar2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                strG = p291s5.b.g(parcel, i10);
            } else if (c10 == 3) {
                strG2 = p291s5.b.g(parcel, i10);
            } else if (c10 == 4) {
                fVar = (f) p291s5.b.f(parcel, i10, f.CREATOR);
            } else if (c10 == 5) {
                gVar = (g) p291s5.b.f(parcel, i10, g.CREATOR);
            } else if (c10 != 6) {
                p291s5.b.w(parcel, i10);
            } else {
                gVar2 = (g) p291s5.b.f(parcel, i10, g.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new h(strG, strG2, fVar, gVar, gVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new h[i10];
    }
}
