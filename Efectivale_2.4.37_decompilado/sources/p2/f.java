package p2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.VisibleRegion;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        LatLng latLng3 = null;
        LatLng latLng4 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 2) {
                if (u6 != 3) {
                    if (u6 != 4) {
                        if (u6 != 5) {
                            if (u6 != 6) {
                                u1.a.L(parcel, C);
                            } else {
                                latLngBounds = (LatLngBounds) u1.a.n(parcel, C, LatLngBounds.CREATOR);
                            }
                        } else {
                            latLng4 = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
                        }
                    } else {
                        latLng3 = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
                    }
                } else {
                    latLng2 = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
                }
            } else {
                latLng = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new VisibleRegion(latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new VisibleRegion[i6];
    }
}
