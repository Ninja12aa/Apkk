package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@KeepForSdk
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new t();

    /* renamed from: r, reason: collision with root package name */
    static final Scope[] f7405r = new Scope[0];

    /* renamed from: s, reason: collision with root package name */
    static final Feature[] f7406s = new Feature[0];

    /* renamed from: b, reason: collision with root package name */
    final int f7407b;

    /* renamed from: e, reason: collision with root package name */
    final int f7408e;

    /* renamed from: f, reason: collision with root package name */
    final int f7409f;

    /* renamed from: g, reason: collision with root package name */
    String f7410g;

    /* renamed from: h, reason: collision with root package name */
    IBinder f7411h;

    /* renamed from: i, reason: collision with root package name */
    Scope[] f7412i;

    /* renamed from: j, reason: collision with root package name */
    Bundle f7413j;

    /* renamed from: k, reason: collision with root package name */
    Account f7414k;

    /* renamed from: l, reason: collision with root package name */
    Feature[] f7415l;

    /* renamed from: m, reason: collision with root package name */
    Feature[] f7416m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f7417n;

    /* renamed from: o, reason: collision with root package name */
    final int f7418o;

    /* renamed from: p, reason: collision with root package name */
    boolean f7419p;

    /* renamed from: q, reason: collision with root package name */
    private final String f7420q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GetServiceRequest(int i6, int i7, int i8, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z6, int i9, boolean z7, String str2) {
        Account account2;
        scopeArr = scopeArr == null ? f7405r : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        featureArr = featureArr == null ? f7406s : featureArr;
        featureArr2 = featureArr2 == null ? f7406s : featureArr2;
        this.f7407b = i6;
        this.f7408e = i7;
        this.f7409f = i8;
        if ("com.google.android.gms".equals(str)) {
            this.f7410g = "com.google.android.gms";
        } else {
            this.f7410g = str;
        }
        if (i6 < 2) {
            if (iBinder != null) {
                account2 = a.E0(IAccountAccessor.a.D0(iBinder));
            } else {
                account2 = null;
            }
            this.f7414k = account2;
        } else {
            this.f7411h = iBinder;
            this.f7414k = account;
        }
        this.f7412i = scopeArr;
        this.f7413j = bundle;
        this.f7415l = featureArr;
        this.f7416m = featureArr2;
        this.f7417n = z6;
        this.f7418o = i9;
        this.f7419p = z7;
        this.f7420q = str2;
    }

    public final String t0() {
        return this.f7420q;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        t.a(this, parcel, i6);
    }
}
