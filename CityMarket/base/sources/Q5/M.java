package Q5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class M implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        double dO = 0.0d;
        C c10 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c11 = (char) i10;
            if (c11 == 2) {
                c10 = (C) p291s5.b.f(parcel, i10, C.CREATOR);
            } else if (c11 != 3) {
                p291s5.b.w(parcel, i10);
            } else {
                dO = p291s5.b.o(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new D(c10, dO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new D[i10];
    }
}
