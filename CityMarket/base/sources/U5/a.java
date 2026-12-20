package U5;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import p227o5.C3125b;
import p275r5.AbstractC3234c;
import p275r5.AbstractC3239h;
import p275r5.C3236e;
import p275r5.C3247p;
import p275r5.InterfaceC3242k;
import p275r5.L;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class a extends AbstractC3239h<g> implements T5.f {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final boolean f8317G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final C3236e f8318H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Bundle f8319I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final Integer f8320J;

    public a(@NonNull Context context, @NonNull Looper looper, boolean z10, @NonNull C3236e c3236e, @NonNull Bundle bundle, @NonNull p5.h.b bVar, @NonNull p5.h.c cVar) {
        super(context, looper, 44, c3236e, bVar, cVar);
        this.f8317G = true;
        this.f8318H = c3236e;
        this.f8319I = bundle;
        this.f8320J = c3236e.f35560h;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String A() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // T5.f
    public final void c() {
        j(new AbstractC3234c.d(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // T5.f
    public final void e() {
        try {
            g gVar = (g) y();
            Integer num = this.f8320J;
            C3247p.h(num);
            int iIntValue = num.intValue();
            Parcel parcelL = gVar.l();
            parcelL.writeInt(iIntValue);
            gVar.M3(7, parcelL);
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // T5.f
    public final void f(d dVar) {
        GoogleSignInAccount googleSignInAccountV;
        try {
            Account account = this.f8318H.f35553a;
            if (account == null) {
                account = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
            }
            if (HuaweiApiClientImpl.DEFAULT_ACCOUNT.equals(account.name)) {
                Context context = this.f35527h;
                ReentrantLock reentrantLock = p195m5.a.f33382c;
                C3247p.h(context);
                ReentrantLock reentrantLock2 = p195m5.a.f33382c;
                reentrantLock2.lock();
                try {
                    if (p195m5.a.f33383d == null) {
                        p195m5.a.f33383d = new p195m5.a(context.getApplicationContext());
                    }
                    p195m5.a aVar = p195m5.a.f33383d;
                    reentrantLock2.unlock();
                    String strA = aVar.a("defaultGoogleSignInAccount");
                    if (!TextUtils.isEmpty(strA)) {
                        StringBuilder sb2 = new StringBuilder(20 + String.valueOf(strA).length());
                        sb2.append("googleSignInAccount:");
                        sb2.append(strA);
                        String strA2 = aVar.a(sb2.toString());
                        if (strA2 != null) {
                            try {
                                googleSignInAccountV = GoogleSignInAccount.v(strA2);
                            } catch (JSONException unused) {
                                googleSignInAccountV = null;
                            }
                        }
                    }
                    googleSignInAccountV = null;
                } catch (Throwable th) {
                    reentrantLock2.unlock();
                    throw th;
                }
            } else {
                googleSignInAccountV = null;
            }
            Integer num = this.f8320J;
            C3247p.h(num);
            L l9 = new L(account, num.intValue(), googleSignInAccountV);
            g gVar = (g) y();
            j jVar = new j(1, l9);
            Parcel parcelL = gVar.l();
            F5.c.b(parcelL, jVar);
            F5.c.c(parcelL, dVar);
            gVar.M3(12, parcelL);
        } catch (RemoteException e10) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                dVar.f3(new l(1, new C3125b(8, null), null));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e10);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // T5.f
    public final void i(@NonNull InterfaceC3242k interfaceC3242k, boolean z10) {
        try {
            g gVar = (g) y();
            Integer num = this.f8320J;
            C3247p.h(num);
            int iIntValue = num.intValue();
            Parcel parcelL = gVar.l();
            F5.c.c(parcelL, interfaceC3242k);
            parcelL.writeInt(iIntValue);
            parcelL.writeInt(z10 ? 1 : 0);
            gVar.M3(9, parcelL);
        } catch (RemoteException unused) {
            Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
        }
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 12451000;
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final boolean q() {
        return this.f8317G;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final /* synthetic */ IInterface s(@NonNull IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final Bundle w() {
        C3236e c3236e = this.f8318H;
        boolean zEquals = this.f35527h.getPackageName().equals(c3236e.f35557e);
        Bundle bundle = this.f8319I;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", c3236e.f35557e);
        }
        return bundle;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String z() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }
}
