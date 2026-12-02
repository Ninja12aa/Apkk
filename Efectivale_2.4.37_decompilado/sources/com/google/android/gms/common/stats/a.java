package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z6 = false;
        String str = null;
        ArrayList arrayList = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        float f6 = 0.0f;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    u1.a.L(parcel, C);
                    break;
                case 4:
                    str = u1.a.o(parcel, C);
                    break;
                case 5:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 6:
                    arrayList = u1.a.q(parcel, C);
                    break;
                case 8:
                    j7 = u1.a.H(parcel, C);
                    break;
                case 10:
                    str3 = u1.a.o(parcel, C);
                    break;
                case 11:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 12:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 13:
                    str4 = u1.a.o(parcel, C);
                    break;
                case 14:
                    i9 = u1.a.E(parcel, C);
                    break;
                case 15:
                    f6 = u1.a.A(parcel, C);
                    break;
                case 16:
                    j8 = u1.a.H(parcel, C);
                    break;
                case 17:
                    str5 = u1.a.o(parcel, C);
                    break;
                case 18:
                    z6 = u1.a.v(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new WakeLockEvent(i6, j6, i7, str, i8, arrayList, str2, j7, i9, str3, str4, f6, j8, str5, z6);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new WakeLockEvent[i6];
    }
}
