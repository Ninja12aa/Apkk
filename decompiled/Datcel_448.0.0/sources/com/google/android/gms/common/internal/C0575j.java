package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.common.zzc;
import u3.C1285d;
import v3.AbstractC1390a;

/* renamed from: com.google.android.gms.common.internal.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0575j extends AbstractC1390a {

    /* renamed from: A, reason: collision with root package name */
    public final String f10163A;

    /* renamed from: a, reason: collision with root package name */
    public final int f10164a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10165b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10166c;

    /* renamed from: d, reason: collision with root package name */
    public String f10167d;

    /* renamed from: e, reason: collision with root package name */
    public IBinder f10168e;

    /* renamed from: f, reason: collision with root package name */
    public Scope[] f10169f;

    /* renamed from: t, reason: collision with root package name */
    public Bundle f10170t;

    /* renamed from: u, reason: collision with root package name */
    public Account f10171u;

    /* renamed from: v, reason: collision with root package name */
    public C1285d[] f10172v;

    /* renamed from: w, reason: collision with root package name */
    public C1285d[] f10173w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f10174x;

    /* renamed from: y, reason: collision with root package name */
    public final int f10175y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f10176z;
    public static final Parcelable.Creator<C0575j> CREATOR = new X4.I(27);

    /* renamed from: B, reason: collision with root package name */
    public static final Scope[] f10161B = new Scope[0];

    /* renamed from: C, reason: collision with root package name */
    public static final C1285d[] f10162C = new C1285d[0];

    public C0575j(int i9, int i10, int i11, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C1285d[] c1285dArr, C1285d[] c1285dArr2, boolean z8, int i12, boolean z9, String str2) {
        Scope[] scopeArr2 = scopeArr == null ? f10161B : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        C1285d[] c1285dArr3 = f10162C;
        C1285d[] c1285dArr4 = c1285dArr == null ? c1285dArr3 : c1285dArr;
        c1285dArr3 = c1285dArr2 != null ? c1285dArr2 : c1285dArr3;
        this.f10164a = i9;
        this.f10165b = i10;
        this.f10166c = i11;
        if ("com.google.android.gms".equals(str)) {
            this.f10167d = "com.google.android.gms";
        } else {
            this.f10167d = str;
        }
        if (i9 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i13 = AbstractBinderC0566a.f10144a;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                InterfaceC0578m s5 = queryLocalInterface instanceof InterfaceC0578m ? (InterfaceC0578m) queryLocalInterface : new S(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
                if (s5 != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            S s9 = (S) s5;
                            Parcel zzB = s9.zzB(2, s9.zza());
                            Account account3 = (Account) zzc.zzb(zzB, Account.CREATOR);
                            zzB.recycle();
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                            account2 = account3;
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.f10171u = account2;
        } else {
            this.f10168e = iBinder;
            this.f10171u = account;
        }
        this.f10169f = scopeArr2;
        this.f10170t = bundle2;
        this.f10172v = c1285dArr4;
        this.f10173w = c1285dArr3;
        this.f10174x = z8;
        this.f10175y = i12;
        this.f10176z = z9;
        this.f10163A = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        X4.I.a(this, parcel, i9);
    }
}
