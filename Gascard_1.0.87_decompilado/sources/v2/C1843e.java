package v2;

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
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1843e extends AbstractC1868a {
    public static final Parcelable.Creator<C1843e> CREATOR = new C1483f(23);
    public static final Scope[] h0 = new Scope[0];

    /* renamed from: i0, reason: collision with root package name */
    public static final s2.d[] f13743i0 = new s2.d[0];

    /* renamed from: H, reason: collision with root package name */
    public final int f13744H;

    /* renamed from: L, reason: collision with root package name */
    public final int f13745L;

    /* renamed from: M, reason: collision with root package name */
    public final int f13746M;

    /* renamed from: Q, reason: collision with root package name */
    public String f13747Q;

    /* renamed from: X, reason: collision with root package name */
    public IBinder f13748X;

    /* renamed from: Y, reason: collision with root package name */
    public Scope[] f13749Y;

    /* renamed from: Z, reason: collision with root package name */
    public Bundle f13750Z;

    /* renamed from: a0, reason: collision with root package name */
    public Account f13751a0;

    /* renamed from: b0, reason: collision with root package name */
    public s2.d[] f13752b0;

    /* renamed from: c0, reason: collision with root package name */
    public s2.d[] f13753c0;

    /* renamed from: d0, reason: collision with root package name */
    public final boolean f13754d0;

    /* renamed from: e0, reason: collision with root package name */
    public final int f13755e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f13756f0;

    /* renamed from: g0, reason: collision with root package name */
    public final String f13757g0;

    public C1843e(int i6, int i7, int i8, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, s2.d[] dVarArr, s2.d[] dVarArr2, boolean z3, int i9, boolean z4, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        s2.d[] dVarArr3;
        IInterface aVar;
        if (scopeArr == null) {
            scopeArr2 = h0;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        s2.d[] dVarArr4 = f13743i0;
        if (dVarArr == null) {
            dVarArr3 = dVarArr4;
        } else {
            dVarArr3 = dVarArr;
        }
        dVarArr4 = dVarArr2 != null ? dVarArr2 : dVarArr4;
        this.f13744H = i6;
        this.f13745L = i7;
        this.f13746M = i8;
        if ("com.google.android.gms".equals(str)) {
            this.f13747Q = "com.google.android.gms";
        } else {
            this.f13747Q = str;
        }
        if (i6 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i10 = AbstractBinderC1839a.f13734f;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof InterfaceC1845g) {
                    aVar = (InterfaceC1845g) queryLocalInterface;
                } else {
                    aVar = new H2.a(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                }
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    try {
                        I i11 = (I) aVar;
                        Parcel k6 = i11.k(i11.o(), 2);
                        Account account3 = (Account) K2.h.a(k6, Account.CREATOR);
                        k6.recycle();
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
            this.f13751a0 = account2;
        } else {
            this.f13748X = iBinder;
            this.f13751a0 = account;
        }
        this.f13749Y = scopeArr2;
        this.f13750Z = bundle2;
        this.f13752b0 = dVarArr3;
        this.f13753c0 = dVarArr4;
        this.f13754d0 = z3;
        this.f13755e0 = i9;
        this.f13756f0 = z4;
        this.f13757g0 = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        C1483f.a(this, parcel, i6);
    }
}
