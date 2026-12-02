package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        ArrayList arrayList = null;
        Cap cap = null;
        Cap cap2 = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        float f6 = 0.0f;
        float f7 = 0.0f;
        int i6 = 0;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int i7 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 2:
                    arrayList = u1.a.s(parcel, C, LatLng.CREATOR);
                    break;
                case 3:
                    f6 = u1.a.A(parcel, C);
                    break;
                case 4:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 5:
                    f7 = u1.a.A(parcel, C);
                    break;
                case 6:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 7:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 8:
                    z8 = u1.a.v(parcel, C);
                    break;
                case 9:
                    cap = (Cap) u1.a.n(parcel, C, Cap.CREATOR);
                    break;
                case 10:
                    cap2 = (Cap) u1.a.n(parcel, C, Cap.CREATOR);
                    break;
                case 11:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 12:
                    arrayList2 = u1.a.s(parcel, C, PatternItem.CREATOR);
                    break;
                case 13:
                    arrayList3 = u1.a.s(parcel, C, StyleSpan.CREATOR);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new PolylineOptions(arrayList, f6, i6, f7, z6, z7, z8, cap, cap2, i7, arrayList2, arrayList3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new PolylineOptions[i6];
    }
}
