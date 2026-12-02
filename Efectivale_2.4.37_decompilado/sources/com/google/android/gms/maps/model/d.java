package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        LatLng latLng = null;
        ArrayList arrayList = null;
        double d6 = 0.0d;
        float f6 = 0.0f;
        float f7 = 0.0f;
        int i6 = 0;
        int i7 = 0;
        boolean z6 = false;
        boolean z7 = false;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    latLng = (LatLng) u1.a.n(parcel, C, LatLng.CREATOR);
                    break;
                case 3:
                    d6 = u1.a.y(parcel, C);
                    break;
                case 4:
                    f6 = u1.a.A(parcel, C);
                    break;
                case 5:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 6:
                    i7 = u1.a.E(parcel, C);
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
                    arrayList = u1.a.s(parcel, C, PatternItem.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new CircleOptions(latLng, d6, f6, i6, i7, f7, z6, z7, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new CircleOptions[i6];
    }
}
