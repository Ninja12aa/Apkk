package com.google.android.gms.auth.api.identity;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.material.datepicker.n;
import java.util.ArrayList;
import java.util.Arrays;
import p8.a;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public class AuthorizationRequest extends AbstractC1390a implements ReflectedParcelable {
    public static final Parcelable.Creator<AuthorizationRequest> CREATOR = new n(18);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f9917a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9918b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9919c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9920d;

    /* renamed from: e, reason: collision with root package name */
    public final Account f9921e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9922f;

    /* renamed from: t, reason: collision with root package name */
    public final String f9923t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f9924u;

    public AuthorizationRequest(ArrayList arrayList, String str, boolean z8, boolean z9, Account account, String str2, String str3, boolean z10) {
        boolean z11 = false;
        if (arrayList != null && !arrayList.isEmpty()) {
            z11 = true;
        }
        D.a("requestedScopes cannot be null or empty", z11);
        this.f9917a = arrayList;
        this.f9918b = str;
        this.f9919c = z8;
        this.f9920d = z9;
        this.f9921e = account;
        this.f9922f = str2;
        this.f9923t = str3;
        this.f9924u = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthorizationRequest)) {
            return false;
        }
        AuthorizationRequest authorizationRequest = (AuthorizationRequest) obj;
        ArrayList arrayList = this.f9917a;
        return arrayList.size() == authorizationRequest.f9917a.size() && arrayList.containsAll(authorizationRequest.f9917a) && this.f9919c == authorizationRequest.f9919c && this.f9924u == authorizationRequest.f9924u && this.f9920d == authorizationRequest.f9920d && D.j(this.f9918b, authorizationRequest.f9918b) && D.j(this.f9921e, authorizationRequest.f9921e) && D.j(this.f9922f, authorizationRequest.f9922f) && D.j(this.f9923t, authorizationRequest.f9923t);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.f9919c);
        Boolean valueOf2 = Boolean.valueOf(this.f9924u);
        Boolean valueOf3 = Boolean.valueOf(this.f9920d);
        return Arrays.hashCode(new Object[]{this.f9917a, this.f9918b, valueOf, valueOf2, valueOf3, this.f9921e, this.f9922f, this.f9923t});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = a.R(20293, parcel);
        a.O(parcel, 1, this.f9917a, false);
        a.L(parcel, 2, this.f9918b, false);
        a.Q(parcel, 3, 4);
        parcel.writeInt(this.f9919c ? 1 : 0);
        a.Q(parcel, 4, 4);
        parcel.writeInt(this.f9920d ? 1 : 0);
        a.K(parcel, 5, this.f9921e, i9, false);
        a.L(parcel, 6, this.f9922f, false);
        a.L(parcel, 7, this.f9923t, false);
        a.Q(parcel, 8, 4);
        parcel.writeInt(this.f9924u ? 1 : 0);
        a.S(R8, parcel);
    }
}
