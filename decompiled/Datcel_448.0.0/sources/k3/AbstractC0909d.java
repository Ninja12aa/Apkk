package k3;

import B2.v;
import E0.l;
import J5.B;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import b5.m;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.internal.AbstractC0577l;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.M;
import com.google.android.gms.common.internal.P;
import com.google.android.gms.internal.auth.zzbw;
import com.google.android.gms.internal.auth.zzby;
import com.google.android.gms.internal.auth.zzdc;
import com.google.android.gms.internal.auth.zzg;
import com.google.android.gms.internal.auth.zzh;
import com.google.android.gms.internal.auth.zzht;
import com.google.android.gms.internal.auth.zzhw;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import u3.C1287f;
import u3.ServiceConnectionC1282a;
import u3.h;
import u3.i;
import x3.C1439a;

/* renamed from: k3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0909d {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f13679a = {"com.google", "com.google.work", "cn.google"};

    /* renamed from: b, reason: collision with root package name */
    public static final ComponentName f13680b = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");

    /* renamed from: c, reason: collision with root package name */
    public static final C1439a f13681c = new C1439a("Auth", "GoogleAuthUtil");

    public static void a(Context context, String str) {
        D.f("Calling this from your main thread can lead to deadlock");
        f(context);
        Bundle bundle = new Bundle();
        g(context, bundle);
        zzdc.zzd(context);
        if (zzhw.zze() && i(context)) {
            zzg zza = zzh.zza(context);
            zzbw zzbwVar = new zzbw();
            zzbwVar.zza(str);
            try {
                e(zza.zza(zzbwVar), "clear token");
                return;
            } catch (j e9) {
                f13681c.f("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "clear token", Log.getStackTraceString(e9));
            }
        }
        d(context, f13680b, new m(25, str, bundle));
    }

    public static String b(Context context, Account account, String str) {
        TokenData tokenData;
        Bundle bundle;
        C1439a c1439a = f13681c;
        Bundle bundle2 = new Bundle();
        h(account);
        D.f("Calling this from your main thread can lead to deadlock");
        D.e(str, "Scope cannot be empty or null.");
        h(account);
        f(context);
        Bundle bundle3 = new Bundle(bundle2);
        g(context, bundle3);
        zzdc.zzd(context);
        if (zzhw.zze() && i(context)) {
            try {
                bundle = (Bundle) e(zzh.zza(context).zzc(account, str, bundle3), "token retrieval");
            } catch (j e9) {
                c1439a.f("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "token retrieval", Log.getStackTraceString(e9));
            }
            if (bundle != null) {
                tokenData = c(context, bundle);
                return tokenData.f9909b;
            }
            c1439a.f("Service call returned null.", new Object[0]);
            throw new IOException("Service unavailable.");
        }
        tokenData = (TokenData) d(context, f13680b, new B((Object) account, str, (Object) bundle3, (Object) context, 29));
        return tokenData.f9909b;
    }

    public static TokenData c(Context context, Bundle bundle) {
        TokenData tokenData;
        int i9;
        ClassLoader classLoader = TokenData.class.getClassLoader();
        if (classLoader != null) {
            bundle.setClassLoader(classLoader);
        }
        Bundle bundle2 = bundle.getBundle("tokenDetails");
        if (bundle2 == null) {
            tokenData = null;
        } else {
            if (classLoader != null) {
                bundle2.setClassLoader(classLoader);
            }
            tokenData = (TokenData) bundle2.getParcelable("TokenData");
        }
        if (tokenData != null) {
            return tokenData;
        }
        String string = bundle.getString("Error");
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("userRecoveryPendingIntent");
        zzby zza = zzby.zza(string);
        C1439a c1439a = f13681c;
        c1439a.f("[GoogleAuthUtil] error status:" + zza + " with method:getTokenWithDetails", new Object[0]);
        if (!zzby.BAD_AUTHENTICATION.equals(zza) && !zzby.CAPTCHA.equals(zza) && !zzby.NEED_PERMISSION.equals(zza) && !zzby.NEED_REMOTE_CONSENT.equals(zza) && !zzby.NEEDS_BROWSER.equals(zza) && !zzby.USER_CANCEL.equals(zza) && !zzby.DEVICE_MANAGEMENT_REQUIRED.equals(zza) && !zzby.DM_INTERNAL_ERROR.equals(zza) && !zzby.DM_SYNC_DISABLED.equals(zza) && !zzby.DM_ADMIN_BLOCKED.equals(zza) && !zzby.DM_ADMIN_PENDING_APPROVAL.equals(zza) && !zzby.DM_STALE_SYNC_REQUIRED.equals(zza) && !zzby.DM_DEACTIVATED.equals(zza) && !zzby.DM_REQUIRED.equals(zza) && !zzby.THIRD_PARTY_DEVICE_MANAGEMENT_REQUIRED.equals(zza) && !zzby.DM_SCREENLOCK_REQUIRED.equals(zza)) {
            if (zzby.NETWORK_ERROR.equals(zza) || zzby.SERVICE_UNAVAILABLE.equals(zza) || zzby.INTNERNAL_ERROR.equals(zza) || zzby.AUTH_SECURITY_ERROR.equals(zza) || zzby.ACCOUNT_NOT_PRESENT.equals(zza)) {
                throw new IOException(string);
            }
            throw new l(string);
        }
        zzdc.zzd(context);
        if (!zzht.zzc()) {
            throw new UserRecoverableAuthException(string, intent, 1);
        }
        if (pendingIntent != null && intent != null) {
            throw new UserRecoverableAuthException(string, intent, 2);
        }
        Object obj = C1287f.f16541c;
        AtomicBoolean atomicBoolean = u3.j.f16546a;
        try {
            i9 = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            i9 = 0;
        }
        if (i9 >= Integer.MAX_VALUE && pendingIntent == null) {
            c1439a.c("Recovery PendingIntent is missing on current Gms version: 2147483647 for method: getTokenWithDetails. It should always be present on or above Gms version 2147483647. This indicates a bug in Gms implementation.", new Object[0]);
        }
        if (intent == null) {
            c1439a.c(v.k("no recovery Intent found with status=", string, " for method=getTokenWithDetails. This shouldn't happen"), new Object[0]);
        }
        throw new UserRecoverableAuthException(string, intent, 1);
    }

    public static Object d(Context context, ComponentName componentName, InterfaceC0912g interfaceC0912g) {
        ServiceConnectionC1282a serviceConnectionC1282a = new ServiceConnectionC1282a();
        P a2 = AbstractC0577l.a(context);
        try {
            a2.getClass();
            try {
                if (!a2.b(new M(componentName), serviceConnectionC1282a, "GoogleAuthUtil", null).h()) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    return interfaceC0912g.n(serviceConnectionC1282a.a());
                } catch (RemoteException | InterruptedException | TimeoutException e9) {
                    Log.i("GoogleAuthUtil", "Error on service connection.", e9);
                    throw new IOException("Error on service connection.", e9);
                }
            } finally {
                a2.c(new M(componentName), serviceConnectionC1282a);
            }
        } catch (SecurityException e10) {
            Log.w("GoogleAuthUtil", "SecurityException while bind to auth service: " + e10.getMessage());
            throw new IOException("SecurityException while binding to Auth service.", e10);
        }
    }

    public static Object e(Task task, String str) {
        C1439a c1439a = f13681c;
        try {
            return Tasks.await(task);
        } catch (InterruptedException e9) {
            String k2 = v.k("Interrupted while waiting for the task of ", str, " to finish.");
            c1439a.f(k2, new Object[0]);
            throw new IOException(k2, e9);
        } catch (CancellationException e10) {
            String k8 = v.k("Canceled while waiting for the task of ", str, " to finish.");
            c1439a.f(k8, new Object[0]);
            throw new IOException(k8, e10);
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof j) {
                throw ((j) cause);
            }
            String k9 = v.k("Unable to get a result for ", str, " due to ExecutionException.");
            c1439a.f(k9, new Object[0]);
            throw new IOException(k9, e11);
        }
    }

    public static void f(Context context) {
        try {
            u3.j.a(context.getApplicationContext());
        } catch (GooglePlayServicesIncorrectManifestValueException | h e9) {
            throw new l(e9.getMessage(), e9);
        } catch (i e10) {
            throw new C0910e(e10.getMessage(), new Intent(e10.f16545a), 1);
        }
    }

    public static void g(Context context, Bundle bundle) {
        String str = context.getApplicationInfo().packageName;
        bundle.putString("clientPackageName", str);
        if (TextUtils.isEmpty(bundle.getString("androidPackageName"))) {
            bundle.putString("androidPackageName", str);
        }
        bundle.putLong("service_connection_start_time_millis", SystemClock.elapsedRealtime());
    }

    public static void h(Account account) {
        if (TextUtils.isEmpty(account.name)) {
            throw new IllegalArgumentException("Account name cannot be empty!");
        }
        String[] strArr = f13679a;
        for (int i9 = 0; i9 < 3; i9++) {
            if (strArr[i9].equals(account.type)) {
                return;
            }
        }
        throw new IllegalArgumentException("Account type not supported");
    }

    public static boolean i(Context context) {
        if (C1287f.f16542d.c(context, 17895000) != 0) {
            return false;
        }
        List zzq = zzhw.zzb().zzq();
        String str = context.getApplicationInfo().packageName;
        Iterator it = zzq.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return false;
            }
        }
        return true;
    }
}
