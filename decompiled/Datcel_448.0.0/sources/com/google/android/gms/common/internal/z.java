package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class z extends AbstractC1390a {
    public static final Parcelable.Creator<z> CREATOR = new X4.I(22);

    /* renamed from: a, reason: collision with root package name */
    public final int f10211a;

    /* renamed from: b, reason: collision with root package name */
    public final Account f10212b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10213c;

    /* renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f10214d;

    public z(int i9, Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this.f10211a = i9;
        this.f10212b = account;
        this.f10213c = i10;
        this.f10214d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f10211a);
        p8.a.K(parcel, 2, this.f10212b, i9, false);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f10213c);
        p8.a.K(parcel, 4, this.f10214d, i9, false);
        p8.a.S(R8, parcel);
    }
}
