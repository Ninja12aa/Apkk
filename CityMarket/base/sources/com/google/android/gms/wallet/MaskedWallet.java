package com.google.android.gms.wallet;

import X5.C1265e;
import X5.C1266f;
import X5.C1267g;
import X5.N;
import X5.q;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class MaskedWallet extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f19477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f19479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f19480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C1266f[] f19481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C1267g[] f19482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final UserAddress f19483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final UserAddress f19484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1265e[] f19485k;

    private MaskedWallet() {
    }

    public MaskedWallet(String str, String str2, String[] strArr, String str3, q qVar, q qVar2, C1266f[] c1266fArr, C1267g[] c1267gArr, UserAddress userAddress, UserAddress userAddress2, C1265e[] c1265eArr) {
        this.f19475a = str;
        this.f19476b = str2;
        this.f19477c = strArr;
        this.f19478d = str3;
        this.f19479e = qVar;
        this.f19480f = qVar2;
        this.f19481g = c1266fArr;
        this.f19482h = c1267gArr;
        this.f19483i = userAddress;
        this.f19484j = userAddress2;
        this.f19485k = c1265eArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 2, this.f19475a);
        c.j(parcel, 3, this.f19476b);
        c.k(parcel, 4, this.f19477c);
        c.j(parcel, 5, this.f19478d);
        c.i(parcel, 6, this.f19479e, i10);
        c.i(parcel, 7, this.f19480f, i10);
        c.m(parcel, 8, this.f19481g, i10);
        c.m(parcel, 9, this.f19482h, i10);
        c.i(parcel, 10, this.f19483i, i10);
        c.i(parcel, 11, this.f19484j, i10);
        c.m(parcel, 12, this.f19485k, i10);
        c.q(iP, parcel);
    }
}
