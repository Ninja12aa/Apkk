package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new f();

    /* renamed from: b, reason: collision with root package name */
    final int f7478b;

    /* renamed from: e, reason: collision with root package name */
    private final Account f7479e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7480f;

    /* renamed from: g, reason: collision with root package name */
    private final GoogleSignInAccount f7481g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zat(int i6, Account account, int i7, GoogleSignInAccount googleSignInAccount) {
        this.f7478b = i6;
        this.f7479e = account;
        this.f7480f = i7;
        this.f7481g = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7478b);
        u1.b.t(parcel, 2, this.f7479e, i6, false);
        u1.b.m(parcel, 3, this.f7480f);
        u1.b.t(parcel, 4, this.f7481g, i6, false);
        u1.b.b(parcel, a7);
    }

    public zat(Account account, int i6, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i6, googleSignInAccount);
    }
}
