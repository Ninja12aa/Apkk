package S5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        byte[] bArrB = null;
        String strG = null;
        Bundle bundleA = null;
        String strG2 = null;
        long jT = 0;
        long jT2 = 0;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    jT = p291s5.b.t(parcel, i10);
                    break;
                case 2:
                    bArrB = p291s5.b.b(parcel, i10);
                    break;
                case 3:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    bundleA = p291s5.b.a(parcel, i10);
                    break;
                case 5:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 6:
                    jT2 = p291s5.b.t(parcel, i10);
                    break;
                case 7:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new T5(jT, bArrB, strG, bundleA, iS, jT2, strG2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new T5[i10];
    }
}
