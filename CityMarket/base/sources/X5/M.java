package X5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class M implements Parcelable.Creator {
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
        String strG9 = null;
        String strG10 = null;
        Z5.f fVar = null;
        String strG11 = null;
        String strG12 = null;
        Z5.c cVar = null;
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
                    strG9 = p291s5.b.g(parcel, i10);
                    break;
                case 11:
                    strG10 = p291s5.b.g(parcel, i10);
                    break;
                case '\f':
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case '\r':
                    arrayListK = p291s5.b.k(parcel, i10, Z5.h.CREATOR);
                    break;
                case 14:
                    fVar = (Z5.f) p291s5.b.f(parcel, i10, Z5.f.CREATOR);
                    break;
                case 15:
                    arrayListK2 = p291s5.b.k(parcel, i10, LatLng.CREATOR);
                    break;
                case 16:
                    strG11 = p291s5.b.g(parcel, i10);
                    break;
                case 17:
                    strG12 = p291s5.b.g(parcel, i10);
                    break;
                case 18:
                    arrayListK3 = p291s5.b.k(parcel, i10, Z5.b.CREATOR);
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 20:
                    arrayList4 = p291s5.b.k(parcel, i10, Z5.g.CREATOR);
                    break;
                case 21:
                    arrayList5 = p291s5.b.k(parcel, i10, Z5.e.CREATOR);
                    break;
                case Build.API_LEVELS.API_22 /* 22 */:
                    arrayList6 = p291s5.b.k(parcel, i10, Z5.g.CREATOR);
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    cVar = (Z5.c) p291s5.b.f(parcel, i10, Z5.c.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1266f(strG, strG2, strG3, strG4, strG5, strG6, strG7, strG8, strG9, strG10, iS, arrayListK, fVar, arrayListK2, strG11, strG12, arrayListK3, zM, arrayList4, arrayList5, arrayList6, cVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1266f[i10];
    }
}
