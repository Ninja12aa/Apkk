package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = null;
        float f6 = 0.0f;
        int i6 = 0;
        int i7 = 0;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int i8 = 0;
        ArrayList arrayList3 = null;
        float f7 = 0.0f;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    arrayList3 = u1.a.s(parcel, C, LatLng.CREATOR);
                    break;
                case 3:
                    u1.a.G(parcel, C, arrayList, g.class.getClassLoader());
                    break;
                case 4:
                    f7 = u1.a.A(parcel, C);
                    break;
                case 5:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 6:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 7:
                    f6 = u1.a.A(parcel, C);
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
                    i8 = u1.a.E(parcel, C);
                    break;
                case 12:
                    arrayList2 = u1.a.s(parcel, C, PatternItem.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new PolygonOptions(arrayList3, arrayList, f7, i6, i7, f6, z6, z7, z8, i8, arrayList2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new PolygonOptions[i6];
    }
}
