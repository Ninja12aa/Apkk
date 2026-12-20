package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        ArrayList arrayListK = null;
        C1018f c1018f = null;
        C1018f c1018f2 = null;
        ArrayList arrayListK2 = null;
        ArrayList arrayListK3 = null;
        int iS = 0;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        int iS2 = 0;
        float fP = 0.0f;
        float fP2 = 0.0f;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    arrayListK = p291s5.b.k(parcel, i10, LatLng.CREATOR);
                    break;
                case 3:
                    fP = p291s5.b.p(parcel, i10);
                    break;
                case 4:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 5:
                    fP2 = p291s5.b.p(parcel, i10);
                    break;
                case 6:
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case 7:
                    zM2 = p291s5.b.m(parcel, i10);
                    break;
                case '\b':
                    zM3 = p291s5.b.m(parcel, i10);
                    break;
                case '\t':
                    c1018f = (C1018f) p291s5.b.f(parcel, i10, C1018f.CREATOR);
                    break;
                case '\n':
                    c1018f2 = (C1018f) p291s5.b.f(parcel, i10, C1018f.CREATOR);
                    break;
                case 11:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case '\f':
                    arrayListK2 = p291s5.b.k(parcel, i10, C1030s.CREATOR);
                    break;
                case '\r':
                    arrayListK3 = p291s5.b.k(parcel, i10, D.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1035x(arrayListK, fP, iS, fP2, zM, zM2, zM3, c1018f, c1018f2, iS2, arrayListK2, arrayListK3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1035x[i10];
    }
}
