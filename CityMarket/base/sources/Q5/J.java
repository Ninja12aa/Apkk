package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        float fP = 0.0f;
        float fP2 = 0.0f;
        LatLng latLng = null;
        float fP3 = 0.0f;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                latLng = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
            } else if (c10 == 3) {
                fP = p291s5.b.p(parcel, i10);
            } else if (c10 == 4) {
                fP3 = p291s5.b.p(parcel, i10);
            } else if (c10 != 5) {
                p291s5.b.w(parcel, i10);
            } else {
                fP2 = p291s5.b.p(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new CameraPosition(latLng, fP, fP3, fP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new CameraPosition[i10];
    }
}
