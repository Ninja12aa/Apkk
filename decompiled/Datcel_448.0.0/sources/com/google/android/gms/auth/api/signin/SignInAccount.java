package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import o3.s;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public class SignInAccount extends AbstractC1390a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new s(16);

    /* renamed from: a, reason: collision with root package name */
    public final String f9960a;

    /* renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f9961b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9962c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f9961b = googleSignInAccount;
        D.e(str, "8.3 and 8.4 SDKs require non-null email");
        this.f9960a = str;
        D.e(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f9962c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.L(parcel, 4, this.f9960a, false);
        a.K(parcel, 7, this.f9961b, i9, false);
        a.L(parcel, 8, this.f9962c, false);
        a.S(R8, parcel);
    }
}
