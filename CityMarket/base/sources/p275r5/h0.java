package p275r5;

import android.os.Parcel;
import android.os.Parcelable;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        r rVar = null;
        int[] iArrD = null;
        int[] iArrD2 = null;
        boolean zM = false;
        boolean zM2 = false;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    rVar = (r) b.f(parcel, i10, r.CREATOR);
                    break;
                case 2:
                    zM = b.m(parcel, i10);
                    break;
                case 3:
                    zM2 = b.m(parcel, i10);
                    break;
                case 4:
                    iArrD = b.d(parcel, i10);
                    break;
                case 5:
                    iS = b.s(parcel, i10);
                    break;
                case 6:
                    iArrD2 = b.d(parcel, i10);
                    break;
                default:
                    b.w(parcel, i10);
                    break;
            }
        }
        b.l(parcel, iX);
        return new C3237f(rVar, zM, zM2, iArrD, iS, iArrD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3237f[i10];
    }
}
