package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        String str = null;
        LatLng latLng = null;
        Integer num = null;
        StreetViewSource streetViewSource = null;
        byte b7 = 0;
        byte b8 = 0;
        byte b9 = 0;
        byte b10 = 0;
        byte b11 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) u1.a.n(parcel, C, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    str = u1.a.o(parcel, C);
                    break;
                case 4:
                    latLng = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
                    break;
                case 5:
                    num = u1.a.F(parcel, C);
                    break;
                case 6:
                    b7 = u1.a.x(parcel, C);
                    break;
                case 7:
                    b8 = u1.a.x(parcel, C);
                    break;
                case 8:
                    b9 = u1.a.x(parcel, C);
                    break;
                case 9:
                    b10 = u1.a.x(parcel, C);
                    break;
                case 10:
                    b11 = u1.a.x(parcel, C);
                    break;
                case 11:
                    streetViewSource = (StreetViewSource) u1.a.n(parcel, C, StreetViewSource.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new StreetViewPanoramaOptions(streetViewPanoramaCamera, str, latLng, num, b7, b8, b9, b10, b11, streetViewSource);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new StreetViewPanoramaOptions[i6];
    }
}
