package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        IBinder iBinder = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        boolean z6 = false;
        boolean z7 = false;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    iBinder = u1.a.D(parcel, C);
                    break;
                case 3:
                    latLng = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
                    break;
                case 4:
                    f6 = u1.a.A(parcel, C);
                    break;
                case 5:
                    f7 = u1.a.A(parcel, C);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) u1.a.n(parcel, C, LatLngBounds.CREATOR);
                    break;
                case 7:
                    f8 = u1.a.A(parcel, C);
                    break;
                case 8:
                    f9 = u1.a.A(parcel, C);
                    break;
                case 9:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 10:
                    f10 = u1.a.A(parcel, C);
                    break;
                case 11:
                    f11 = u1.a.A(parcel, C);
                    break;
                case 12:
                    f12 = u1.a.A(parcel, C);
                    break;
                case 13:
                    z7 = u1.a.v(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new GroundOverlayOptions(iBinder, latLng, f6, f7, latLngBounds, f8, f9, z6, f10, f11, f12, z7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new GroundOverlayOptions[i6];
    }
}
