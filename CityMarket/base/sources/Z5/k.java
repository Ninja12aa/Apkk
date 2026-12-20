package Z5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.wallet.wobs.CommonWalletObject;
import com.huawei.hms.api.ConnectionResult;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayListK = arrayList;
        ArrayList arrayListK2 = arrayList2;
        ArrayList arrayListK3 = arrayList3;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        int iS = 0;
        boolean zM = false;
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        String strG4 = null;
        String strG5 = null;
        String strG6 = null;
        String strG7 = null;
        String strG8 = null;
        f fVar = null;
        String strG9 = null;
        String strG10 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 3:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
                case 5:
                    strG4 = p291s5.b.g(parcel, i10);
                    break;
                case 6:
                    strG5 = p291s5.b.g(parcel, i10);
                    break;
                case 7:
                    strG6 = p291s5.b.g(parcel, i10);
                    break;
                case '\b':
                    strG7 = p291s5.b.g(parcel, i10);
                    break;
                case '\t':
                    strG8 = p291s5.b.g(parcel, i10);
                    break;
                case '\n':
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 11:
                    arrayListK = p291s5.b.k(parcel, i10, h.CREATOR);
                    break;
                case '\f':
                    fVar = (f) p291s5.b.f(parcel, i10, f.CREATOR);
                    break;
                case '\r':
                    arrayListK2 = p291s5.b.k(parcel, i10, LatLng.CREATOR);
                    break;
                case 14:
                    strG9 = p291s5.b.g(parcel, i10);
                    break;
                case 15:
                    strG10 = p291s5.b.g(parcel, i10);
                    break;
                case 16:
                    arrayListK3 = p291s5.b.k(parcel, i10, b.CREATOR);
                    break;
                case 17:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 18:
                    arrayList4 = p291s5.b.k(parcel, i10, g.CREATOR);
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    arrayList5 = p291s5.b.k(parcel, i10, e.CREATOR);
                    break;
                case 20:
                    arrayList6 = p291s5.b.k(parcel, i10, g.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new CommonWalletObject(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, iS, arrayListK, fVar, arrayListK2, strG9, strG10, arrayListK3, zM, arrayList4, arrayList5, arrayList6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new CommonWalletObject[i10];
    }
}
