package com.google.android.gms.wallet;

import X5.C1265e;
import X5.C1271k;
import X5.K;
import X5.q;
import X5.w;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public final class FullWallet extends a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<FullWallet> CREATOR = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f19466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f19468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f19469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f19470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final UserAddress f19471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final UserAddress f19472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1265e[] f19473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1271k f19474k;

    private FullWallet() {
    }

    public FullWallet(String str, String str2, w wVar, String str3, q qVar, q qVar2, String[] strArr, UserAddress userAddress, UserAddress userAddress2, C1265e[] c1265eArr, C1271k c1271k) {
        this.f19464a = str;
        this.f19465b = str2;
        this.f19466c = wVar;
        this.f19467d = str3;
        this.f19468e = qVar;
        this.f19469f = qVar2;
        this.f19470g = strArr;
        this.f19471h = userAddress;
        this.f19472i = userAddress2;
        this.f19473j = c1265eArr;
        this.f19474k = c1271k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.j(parcel, 2, this.f19464a);
        c.j(parcel, 3, this.f19465b);
        c.i(parcel, 4, this.f19466c, i10);
        c.j(parcel, 5, this.f19467d);
        c.i(parcel, 6, this.f19468e, i10);
        c.i(parcel, 7, this.f19469f, i10);
        c.k(parcel, 8, this.f19470g);
        c.i(parcel, 9, this.f19471h, i10);
        c.i(parcel, 10, this.f19472i, i10);
        c.m(parcel, 11, this.f19473j, i10);
        c.i(parcel, 12, this.f19474k, i10);
        c.q(iP, parcel);
    }
}
