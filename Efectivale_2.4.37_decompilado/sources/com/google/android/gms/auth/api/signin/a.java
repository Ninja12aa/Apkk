package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Uri uri = null;
        String str5 = null;
        String str6 = null;
        ArrayList arrayList = null;
        String str7 = null;
        String str8 = null;
        long j6 = 0;
        int i6 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    str = u1.a.o(parcel, C);
                    break;
                case 3:
                    str2 = u1.a.o(parcel, C);
                    break;
                case 4:
                    str3 = u1.a.o(parcel, C);
                    break;
                case 5:
                    str4 = u1.a.o(parcel, C);
                    break;
                case 6:
                    uri = (Uri) u1.a.n(parcel, C, Uri.CREATOR);
                    break;
                case 7:
                    str5 = u1.a.o(parcel, C);
                    break;
                case 8:
                    j6 = u1.a.H(parcel, C);
                    break;
                case 9:
                    str6 = u1.a.o(parcel, C);
                    break;
                case 10:
                    arrayList = u1.a.s(parcel, C, Scope.CREATOR);
                    break;
                case 11:
                    str7 = u1.a.o(parcel, C);
                    break;
                case 12:
                    str8 = u1.a.o(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new GoogleSignInAccount(i6, str, str2, str3, str4, uri, str5, j6, str6, arrayList, str7, str8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new GoogleSignInAccount[i6];
    }
}
