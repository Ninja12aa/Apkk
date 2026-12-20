package U5;

import android.os.Parcel;
import android.os.Parcelable;
import p275r5.L;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        L l9 = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 != 2) {
                p291s5.b.w(parcel, i10);
            } else {
                l9 = (L) p291s5.b.f(parcel, i10, L.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new j(iS, l9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new j[i10];
    }
}
