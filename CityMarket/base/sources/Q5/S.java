package Q5;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class S implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        LatLng latLng3 = null;
        LatLng latLng4 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 2) {
                latLng = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
            } else if (c10 == 3) {
                latLng2 = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
            } else if (c10 == 4) {
                latLng3 = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
            } else if (c10 == 5) {
                latLng4 = (LatLng) p291s5.b.f(parcel, i10, LatLng.CREATOR);
            } else if (c10 != 6) {
                p291s5.b.w(parcel, i10);
            } else {
                latLngBounds = (LatLngBounds) p291s5.b.f(parcel, i10, LatLngBounds.CREATOR);
            }
        }
        p291s5.b.l(parcel, iX);
        return new I(latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new I[i10];
    }
}
