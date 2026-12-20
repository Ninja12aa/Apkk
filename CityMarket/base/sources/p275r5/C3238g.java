package p275r5;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Scope;
import p227o5.C3127d;
import p291s5.a;

/* JADX INFO: renamed from: r5.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class C3238g extends a {

    @NonNull
    public static final Parcelable.Creator<C3238g> CREATOR = new i0();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Scope[] f35577o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C3127d[] f35578p = new C3127d[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f35582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IBinder f35583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Scope[] f35584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bundle f35585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Account f35586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3127d[] f35587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3127d[] f35588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f35589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f35590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f35591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f35592n;

    public C3238g(int i10, int i11, int i12, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C3127d[] c3127dArr, C3127d[] c3127dArr2, boolean z10, int i13, boolean z11, String str2) {
        scopeArr = scopeArr == null ? f35577o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        C3127d[] c3127dArr3 = f35578p;
        c3127dArr = c3127dArr == null ? c3127dArr3 : c3127dArr;
        c3127dArr2 = c3127dArr2 == null ? c3127dArr3 : c3127dArr2;
        this.f35579a = i10;
        this.f35580b = i11;
        this.f35581c = i12;
        if ("com.google.android.gms".equals(str)) {
            this.f35582d = "com.google.android.gms";
        } else {
            this.f35582d = str;
        }
        if (i10 < 2) {
            Account accountZzb = null;
            if (iBinder != null) {
                int i14 = InterfaceC3242k.a.f35604e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                InterfaceC3242k p0Var = iInterfaceQueryLocalInterface instanceof InterfaceC3242k ? (InterfaceC3242k) iInterfaceQueryLocalInterface : new p0(iBinder);
                int i15 = BinderC3232a.f35510f;
                if (p0Var != null) {
                    long jClearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            accountZzb = p0Var.zzb();
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                        }
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(jClearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.f35586h = accountZzb;
        } else {
            this.f35583e = iBinder;
            this.f35586h = account;
        }
        this.f35584f = scopeArr;
        this.f35585g = bundle;
        this.f35587i = c3127dArr;
        this.f35588j = c3127dArr2;
        this.f35589k = z10;
        this.f35590l = i13;
        this.f35591m = z11;
        this.f35592n = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        i0.a(this, parcel, i10);
    }
}
