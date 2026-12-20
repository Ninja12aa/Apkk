package Q5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        B b10 = null;
        int iS = 0;
        int iS2 = 0;
        boolean zM = false;
        float fP = 0.0f;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                fP = p291s5.b.p(parcel, i10);
            } else if (c10 == 3) {
                iS = p291s5.b.s(parcel, i10);
            } else if (c10 == 4) {
                iS2 = p291s5.b.s(parcel, i10);
            } else if (c10 == 5) {
                zM = p291s5.b.m(parcel, i10);
            } else if (c10 != 6) {
                p291s5.b.w(parcel, i10);
            } else {
                b10 = (B) p291s5.b.f(parcel, i10, B.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C(fP, iS, iS2, zM, b10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C[i10];
    }
}
