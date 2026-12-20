package X5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        C1264d c1264d = null;
        C1274n c1274n = null;
        ArrayList<Integer> arrayListE = null;
        C1272l c1272l = null;
        C1275o c1275o = null;
        String strG = null;
        byte[] bArrB = null;
        Bundle bundleA = null;
        boolean zM = true;
        boolean zM2 = false;
        boolean zM3 = false;
        boolean zM4 = false;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 1:
                    zM2 = p291s5.b.m(parcel, i10);
                    break;
                case 2:
                    zM3 = p291s5.b.m(parcel, i10);
                    break;
                case 3:
                    c1264d = (C1264d) p291s5.b.f(parcel, i10, C1264d.CREATOR);
                    break;
                case 4:
                    zM4 = p291s5.b.m(parcel, i10);
                    break;
                case 5:
                    c1274n = (C1274n) p291s5.b.f(parcel, i10, C1274n.CREATOR);
                    break;
                case 6:
                    arrayListE = p291s5.b.e(parcel, i10);
                    break;
                case 7:
                    c1272l = (C1272l) p291s5.b.f(parcel, i10, C1272l.CREATOR);
                    break;
                case '\b':
                    c1275o = (C1275o) p291s5.b.f(parcel, i10, C1275o.CREATOR);
                    break;
                case '\t':
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case '\n':
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 11:
                    bundleA = p291s5.b.a(parcel, i10);
                    break;
                case '\f':
                    bArrB = p291s5.b.b(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1270j(zM2, zM3, c1264d, zM4, c1274n, arrayListE, c1272l, c1275o, zM, strG, bArrB, bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1270j[i10];
    }
}
