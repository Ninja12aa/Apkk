package O5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        int iS = 0;
        int iS2 = 0;
        CameraPosition cameraPosition = null;
        Float fQ = null;
        Float fQ2 = null;
        LatLngBounds latLngBounds = null;
        Integer numValueOf = null;
        String strG = null;
        byte bN = -1;
        byte bN2 = -1;
        byte bN3 = -1;
        byte bN4 = -1;
        byte bN5 = -1;
        byte bN6 = -1;
        byte bN7 = -1;
        byte bN8 = -1;
        byte bN9 = -1;
        byte bN10 = -1;
        byte bN11 = -1;
        byte bN12 = -1;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    bN = p291s5.b.n(parcel, i10);
                    break;
                case 3:
                    bN2 = p291s5.b.n(parcel, i10);
                    break;
                case 4:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) p291s5.b.f(parcel, i10, CameraPosition.CREATOR);
                    break;
                case 6:
                    bN3 = p291s5.b.n(parcel, i10);
                    break;
                case 7:
                    bN4 = p291s5.b.n(parcel, i10);
                    break;
                case '\b':
                    bN5 = p291s5.b.n(parcel, i10);
                    break;
                case '\t':
                    bN6 = p291s5.b.n(parcel, i10);
                    break;
                case '\n':
                    bN7 = p291s5.b.n(parcel, i10);
                    break;
                case 11:
                    bN8 = p291s5.b.n(parcel, i10);
                    break;
                case '\f':
                    bN9 = p291s5.b.n(parcel, i10);
                    break;
                case '\r':
                case Build.API_LEVELS.API_22 /* 22 */:
                default:
                    p291s5.b.w(parcel, i10);
                    break;
                case 14:
                    bN10 = p291s5.b.n(parcel, i10);
                    break;
                case 15:
                    bN11 = p291s5.b.n(parcel, i10);
                    break;
                case 16:
                    fQ = p291s5.b.q(parcel, i10);
                    break;
                case 17:
                    fQ2 = p291s5.b.q(parcel, i10);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) p291s5.b.f(parcel, i10, LatLngBounds.CREATOR);
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    bN12 = p291s5.b.n(parcel, i10);
                    break;
                case 20:
                    int iV = p291s5.b.v(parcel, i10);
                    if (iV != 0) {
                        p291s5.b.z(parcel, iV, 4);
                        numValueOf = Integer.valueOf(parcel.readInt());
                    } else {
                        numValueOf = null;
                    }
                    break;
                case 21:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case Build.API_LEVELS.API_23 /* 23 */:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new GoogleMapOptions(bN, bN2, iS, cameraPosition, bN3, bN4, bN5, bN6, bN7, bN8, bN9, bN10, bN11, fQ, fQ2, latLngBounds, bN12, numValueOf, strG, iS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleMapOptions[i10];
    }
}
