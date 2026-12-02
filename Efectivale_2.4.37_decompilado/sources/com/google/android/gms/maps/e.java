package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        byte b7 = -1;
        byte b8 = -1;
        byte b9 = -1;
        byte b10 = -1;
        byte b11 = -1;
        byte b12 = -1;
        byte b13 = -1;
        byte b14 = -1;
        byte b15 = -1;
        byte b16 = -1;
        byte b17 = -1;
        byte b18 = -1;
        int i6 = 0;
        CameraPosition cameraPosition = null;
        Float f6 = null;
        Float f7 = null;
        LatLngBounds latLngBounds = null;
        Integer num = null;
        String str = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    b7 = u1.a.x(parcel, C);
                    break;
                case 3:
                    b8 = u1.a.x(parcel, C);
                    break;
                case 4:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) u1.a.n(parcel, C, CameraPosition.CREATOR);
                    break;
                case 6:
                    b9 = u1.a.x(parcel, C);
                    break;
                case 7:
                    b10 = u1.a.x(parcel, C);
                    break;
                case 8:
                    b11 = u1.a.x(parcel, C);
                    break;
                case 9:
                    b12 = u1.a.x(parcel, C);
                    break;
                case 10:
                    b13 = u1.a.x(parcel, C);
                    break;
                case 11:
                    b14 = u1.a.x(parcel, C);
                    break;
                case 12:
                    b15 = u1.a.x(parcel, C);
                    break;
                case 13:
                default:
                    u1.a.L(parcel, C);
                    break;
                case 14:
                    b16 = u1.a.x(parcel, C);
                    break;
                case 15:
                    b17 = u1.a.x(parcel, C);
                    break;
                case 16:
                    f6 = u1.a.B(parcel, C);
                    break;
                case 17:
                    f7 = u1.a.B(parcel, C);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) u1.a.n(parcel, C, LatLngBounds.CREATOR);
                    break;
                case 19:
                    b18 = u1.a.x(parcel, C);
                    break;
                case 20:
                    num = u1.a.F(parcel, C);
                    break;
                case 21:
                    str = u1.a.o(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new GoogleMapOptions(b7, b8, i6, cameraPosition, b9, b10, b11, b12, b13, b14, b15, b16, b17, f6, f7, latLngBounds, b18, num, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new GoogleMapOptions[i6];
    }
}
