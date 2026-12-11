package F2;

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

/* renamed from: F2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0132h extends G2.a {
    public static final Parcelable.Creator<C0132h> CREATOR = new e3.H(15);

    /* renamed from: g0, reason: collision with root package name */
    public static final Scope[] f1564g0 = new Scope[0];

    /* renamed from: h0, reason: collision with root package name */
    public static final C2.d[] f1565h0 = new C2.d[0];

    /* renamed from: S, reason: collision with root package name */
    public final int f1566S;

    /* renamed from: T, reason: collision with root package name */
    public final int f1567T;

    /* renamed from: U, reason: collision with root package name */
    public final int f1568U;

    /* renamed from: V, reason: collision with root package name */
    public String f1569V;

    /* renamed from: W, reason: collision with root package name */
    public IBinder f1570W;

    /* renamed from: X, reason: collision with root package name */
    public Scope[] f1571X;

    /* renamed from: Y, reason: collision with root package name */
    public Bundle f1572Y;

    /* renamed from: Z, reason: collision with root package name */
    public Account f1573Z;

    /* renamed from: a0, reason: collision with root package name */
    public C2.d[] f1574a0;

    /* renamed from: b0, reason: collision with root package name */
    public C2.d[] f1575b0;

    /* renamed from: c0, reason: collision with root package name */
    public final boolean f1576c0;

    /* renamed from: d0, reason: collision with root package name */
    public final int f1577d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f1578e0;

    /* renamed from: f0, reason: collision with root package name */
    public final String f1579f0;

    public C0132h(int i5, int i6, int i7, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C2.d[] dVarArr, C2.d[] dVarArr2, boolean z2, int i8, boolean z6, String str2) {
        Scope[] scopeArr2 = scopeArr == null ? f1564g0 : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        C2.d[] dVarArr3 = f1565h0;
        C2.d[] dVarArr4 = dVarArr == null ? dVarArr3 : dVarArr;
        dVarArr3 = dVarArr2 != null ? dVarArr2 : dVarArr3;
        this.f1566S = i5;
        this.f1567T = i6;
        this.f1568U = i7;
        if ("com.google.android.gms".equals(str)) {
            this.f1569V = "com.google.android.gms";
        } else {
            this.f1569V = str;
        }
        if (i5 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i9 = AbstractBinderC0125a.f1531d;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface q2 = queryLocalInterface instanceof InterfaceC0134j ? (InterfaceC0134j) queryLocalInterface : new Q(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                if (q2 != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            Q q6 = (Q) q2;
                            Parcel e6 = q6.e(q6.K(), 2);
                            Account account3 = (Account) T2.h.a(e6, Account.CREATOR);
                            e6.recycle();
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
            this.f1573Z = account2;
        } else {
            this.f1570W = iBinder;
            this.f1573Z = account;
        }
        this.f1571X = scopeArr2;
        this.f1572Y = bundle2;
        this.f1574a0 = dVarArr4;
        this.f1575b0 = dVarArr3;
        this.f1576c0 = z2;
        this.f1577d0 = i8;
        this.f1578e0 = z6;
        this.f1579f0 = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        e3.H.a(this, parcel, i5);
    }
}
