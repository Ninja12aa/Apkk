package Q5;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        boolean zM = false;
        boolean zM2 = false;
        float fP = 0.0f;
        float fP2 = 0.0f;
        float fP3 = 0.0f;
        float fP4 = 0.0f;
        float fP5 = 0.0f;
        float fP6 = 0.0f;
        float fP7 = 0.0f;
        IBinder iBinderR = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            switch ((char) i10) {
                case 2:
                    iBinderR = p291s5.b.r(parcel, i10);
                    break;
                case 3:
                    latLng = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
                    break;
                case 4:
                    fP = p291s5.b.p(parcel, i10);
                    break;
                case 5:
                    fP2 = p291s5.b.p(parcel, i10);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) p291s5.b.f(parcel, i10, LatLngBounds.CREATOR);
                    break;
                case 7:
                    fP3 = p291s5.b.p(parcel, i10);
                    break;
                case '\b':
                    fP4 = p291s5.b.p(parcel, i10);
                    break;
                case '\t':
                    zM = p291s5.b.m(parcel, i10);
                    break;
                case '\n':
                    fP5 = p291s5.b.p(parcel, i10);
                    break;
                case 11:
                    fP6 = p291s5.b.p(parcel, i10);
                    break;
                case '\f':
                    fP7 = p291s5.b.p(parcel, i10);
                    break;
                case '\r':
                    zM2 = p291s5.b.m(parcel, i10);
                    break;
                default:
                    p291s5.b.w(parcel, i10);
                    break;
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1026n(iBinderR, latLng, fP, fP2, latLngBounds, fP3, fP4, zM, fP5, fP6, fP7, zM2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1026n[i10];
    }
}
