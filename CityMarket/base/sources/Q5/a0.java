package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        LatLng latLng = null;
        String strG = null;
        String strG2 = null;
        IBinder iBinderR = null;
        IBinder iBinderR2 = null;
        String strG3 = null;
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        int iS = 0;
        int iS2 = 0;
        float fP = 0.0f;
        float fP2 = 0.0f;
        float fP3 = 0.0f;
        float fP4 = 0.0f;
        float fP5 = 0.0f;
        float fP6 = 1.0f;
        float fP7 = 0.5f;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    latLng = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
                    break;
                case 3:
                    strG = p291s5.b.g(parcel, i10);
                    break;
                case 4:
                    strG2 = p291s5.b.g(parcel, i10);
                    break;
                case 5:
                    iBinderR = p291s5.b.r(parcel, i10);
                    break;
                case 6:
                    fP = p291s5.b.p(parcel, i10);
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
                    fP3 = p291s5.b.p(parcel, i10);
                    break;
                case '\f':
                    fP7 = p291s5.b.p(parcel, i10);
                    break;
                case '\r':
                    fP4 = p291s5.b.p(parcel, i10);
                    break;
                case 14:
                    fP6 = p291s5.b.p(parcel, i10);
                    break;
                case 15:
                    fP5 = p291s5.b.p(parcel, i10);
                    break;
                case 16:
                default:
                    p291s5.b.w(parcel, i10);
                    break;
                case 17:
                    iS = p291s5.b.s(parcel, i10);
                    break;
                case 18:
                    iBinderR2 = p291s5.b.r(parcel, i10);
                    break;
                case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
                    iS2 = p291s5.b.s(parcel, i10);
                    break;
                case 20:
                    strG3 = p291s5.b.g(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new r(latLng, strG, strG2, iBinderR, fP, fP2, zM, zM2, zM3, fP3, fP7, fP4, fP6, fP5, iS, iBinderR2, iS2, strG3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new r[i10];
    }
}
