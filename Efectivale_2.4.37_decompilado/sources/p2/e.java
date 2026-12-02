package p2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        LatLng latLng = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 2) {
                if (u6 != 3) {
                    if (u6 != 4) {
                        if (u6 != 5) {
                            u1.a.L(parcel, C);
                        } else {
                            f8 = u1.a.A(parcel, C);
                        }
                    } else {
                        f7 = u1.a.A(parcel, C);
                    }
                } else {
                    f6 = u1.a.A(parcel, C);
                }
            } else {
                latLng = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
            }
        }
        u1.a.t(parcel, M);
        return new CameraPosition(latLng, f6, f7, f8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new CameraPosition[i6];
    }
}
