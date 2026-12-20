package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        LatLng latLng = null;
        ArrayList arrayListK = null;
        int iS = 0;
        int iS2 = 0;
        boolean zM = false;
        boolean zM2 = false;
        float fP = 0.0f;
        float fP2 = 0.0f;
        double dO = 0.0d;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    latLng = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
                    break;
                case 3:
                    dO = p291s5.b.o(parcel, i10);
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
                    arrayListK = p291s5.b.k(parcel, i10, C1030s.CREATOR);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1020h(latLng, dO, fP, iS, iS2, fP2, zM, zM2, arrayListK);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1020h[i10];
    }
}
