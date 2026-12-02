package com.google.android.gms.auth.api.signin;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p2.C1543e;
import v2.v;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class SignInAccount extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new C1543e(2);

    /* renamed from: H, reason: collision with root package name */
    public final String f6517H;

    /* renamed from: L, reason: collision with root package name */
    public final GoogleSignInAccount f6518L;

    /* renamed from: M, reason: collision with root package name */
    public final String f6519M;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f6518L = googleSignInAccount;
        v.e(str, "8.3 and 8.4 SDKs require non-null email");
        this.f6517H = str;
        v.e(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f6519M = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 4, this.f6517H);
        AbstractC0332r8.f(parcel, 7, this.f6518L, i6);
        AbstractC0332r8.g(parcel, 8, this.f6519M);
        AbstractC0332r8.m(parcel, l4);
    }
}
