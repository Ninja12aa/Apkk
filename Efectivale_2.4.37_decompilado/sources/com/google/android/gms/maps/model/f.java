package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        LatLng latLng = null;
        String str = null;
        String str2 = null;
        IBinder iBinder = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        float f11 = 0.5f;
        float f12 = 1.0f;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    latLng = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
                    break;
                case 3:
                    str = u1.a.o(parcel, C);
                    break;
                case 4:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 5:
                    iBinder = u1.a.D(parcel, C);
                    break;
                case 6:
                    f6 = u1.a.A(parcel, C);
                    break;
                case 7:
                    f7 = u1.a.A(parcel, C);
                    break;
                case 8:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 9:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 10:
                    z8 = u1.a.v(parcel, C);
                    break;
                case 11:
                    f8 = u1.a.A(parcel, C);
                    break;
                case 12:
                    f11 = u1.a.A(parcel, C);
                    break;
                case 13:
                    f9 = u1.a.A(parcel, C);
                    break;
                case 14:
                    f12 = u1.a.A(parcel, C);
                    break;
                case 15:
                    f10 = u1.a.A(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new MarkerOptions(latLng, str, str2, iBinder, f6, f7, z6, z7, z8, f8, f11, f9, f12, f10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new MarkerOptions[i6];
    }
}
