package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, getServiceRequest.f7407b);
        u1.b.m(parcel, 2, getServiceRequest.f7408e);
        u1.b.m(parcel, 3, getServiceRequest.f7409f);
        u1.b.v(parcel, 4, getServiceRequest.f7410g, false);
        u1.b.l(parcel, 5, getServiceRequest.f7411h, false);
        u1.b.y(parcel, 6, getServiceRequest.f7412i, i6, false);
        u1.b.e(parcel, 7, getServiceRequest.f7413j, false);
        u1.b.t(parcel, 8, getServiceRequest.f7414k, i6, false);
        u1.b.y(parcel, 10, getServiceRequest.f7415l, i6, false);
        u1.b.y(parcel, 11, getServiceRequest.f7416m, i6, false);
        u1.b.c(parcel, 12, getServiceRequest.f7417n);
        u1.b.m(parcel, 13, getServiceRequest.f7418o);
        u1.b.c(parcel, 14, getServiceRequest.f7419p);
        u1.b.v(parcel, 15, getServiceRequest.t0(), false);
        u1.b.b(parcel, a7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        Scope[] scopeArr = GetServiceRequest.f7405r;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f7406s;
        Feature[] featureArr2 = featureArr;
        String str = null;
        IBinder iBinder = null;
        Account account = null;
        String str2 = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        boolean z6 = false;
        int i9 = 0;
        boolean z7 = false;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    i6 = u1.a.E(parcel, C);
                    break;
                case 2:
                    i7 = u1.a.E(parcel, C);
                    break;
                case 3:
                    i8 = u1.a.E(parcel, C);
                    break;
                case 4:
                    str = u1.a.o(parcel, C);
                    break;
                case 5:
                    iBinder = u1.a.D(parcel, C);
                    break;
                case 6:
                    scopeArr = (Scope[]) u1.a.r(parcel, C, Scope.CREATOR);
                    break;
                case 7:
                    bundle = u1.a.f(parcel, C);
                    break;
                case 8:
                    account = (Account) u1.a.n(parcel, C, Account.CREATOR);
                    break;
                case 9:
                default:
                    u1.a.L(parcel, C);
                    break;
                case 10:
                    featureArr = (Feature[]) u1.a.r(parcel, C, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) u1.a.r(parcel, C, Feature.CREATOR);
                    break;
                case 12:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 13:
                    i9 = u1.a.E(parcel, C);
                    break;
                case 14:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 15:
                    str2 = u1.a.o(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new GetServiceRequest(i6, i7, i8, str, iBinder, scopeArr, bundle, account, featureArr, featureArr2, z6, i9, z7, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new GetServiceRequest[i6];
    }
}
