package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        ArrayList arrayList = new ArrayList();
        float fP = 0.0f;
        ArrayList arrayListK = null;
        int iS = 0;
        int iS2 = 0;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        int iS3 = 0;
        float fP2 = 0.0f;
        ArrayList arrayListK2 = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    arrayListK2 = p291s5.b.k(parcel, i10, LatLng.CREATOR);
                    break;
                case 3:
                    ClassLoader classLoader = d0.class.getClassLoader();
                    int iV = p291s5.b.v(parcel, i10);
                    int iDataPosition = parcel.dataPosition();
                    if (iV != 0) {
                        parcel.readList(arrayList, classLoader);
                        parcel.setDataPosition(iDataPosition + iV);
                    }
                    break;
                case 4:
                    fP = p291s5.b.p(parcel, i10);
                    break;
                case 5:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 6:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case 7:
                    fP2 = p291s5.b.p(parcel, i10);
                    break;
                case '\b':
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case '\t':
                    zM2 = p291s5.b.m(parcel, i10);
                    break;
                case '\n':
                    zM3 = p291s5.b.m(parcel, i10);
                    break;
                case 11:
                    iS3 = p291s5.b.s(parcel, i10);
                    break;
                case '\f':
                    arrayListK = p291s5.b.k(parcel, i10, C1030s.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1033v(arrayListK2, arrayList, fP, iS, iS2, fP2, zM, zM2, zM3, iS3, arrayListK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1033v[i10];
    }
}
