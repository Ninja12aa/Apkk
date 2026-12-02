package n2;

import B.AbstractC0025m0;
import O2.AbstractC0291n6;
import O3.y;
import V4.D;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import b3.o;
import com.google.android.gms.auth.TokenData;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.internal.auth.A0;
import com.google.android.gms.internal.auth.C0;
import com.google.android.gms.internal.auth.C0784a;
import com.google.android.gms.internal.auth.C0786b;
import com.google.android.gms.internal.auth.C0809p;
import com.google.android.gms.internal.auth.D0;
import com.google.android.gms.internal.auth.E0;
import com.google.android.gms.internal.auth.EnumC0790d;
import com.google.android.gms.internal.auth.F0;
import com.google.android.gms.internal.auth.M;
import com.google.android.gms.internal.auth.X;
import com.google.android.gms.internal.auth.z0;
import io.sentry.util.q;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import q2.C1567k;
import s2.h;
import s2.i;
import t2.AbstractC1711g;
import t2.C1709e;
import t2.C1710f;
import t2.InterfaceC1707c;
import v2.C1835E;
import v2.C1838H;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1479b {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f12152a = {"com.google", "com.google.work", "cn.google"};

    /* renamed from: b, reason: collision with root package name */
    public static final ComponentName f12153b = new ComponentName("com.google.android.gms", "com.google.android.gms.auth.GetToken");

    /* renamed from: c, reason: collision with root package name */
    public static final s4.f f12154c = new s4.f("Auth", "GoogleAuthUtil");

    /* JADX WARN: Type inference failed for: r2v0, types: [t2.g, com.google.android.gms.internal.auth.a] */
    public static void a(Context context, String str) {
        Context context2;
        v.f("Calling this from your main thread can lead to deadlock");
        f(context);
        Bundle bundle = new Bundle();
        g(context, bundle);
        C0809p.c(context);
        ((F0) ((E0) D0.f6557L.f6558H.a())).getClass();
        if (((Boolean) F0.f6562b.b()).booleanValue() && i(context)) {
            context2 = context;
            ?? abstractC1711g = new AbstractC1711g(context2, null, C0784a.f6585k, InterfaceC1707c.f13019V, C1710f.f13021c);
            C0786b c0786b = new C0786b();
            c0786b.f6589L = str;
            D b6 = D.b();
            b6.f4677d = new s2.d[]{AbstractC1481d.f12157c};
            b6.f4676c = new X((C0784a) abstractC1711g, c0786b);
            b6.f4675b = 1513;
            try {
                e(abstractC1711g.d(1, b6.a()), "clear token");
                return;
            } catch (C1709e e5) {
                f12154c.c("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "clear token", Log.getStackTraceString(e5));
            }
        } else {
            context2 = context;
        }
        d(context2, f12153b, new q(str, 3, bundle));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [t2.g, com.google.android.gms.internal.auth.a] */
    public static String b(Context context, Account account, String str) {
        Context context2;
        TokenData tokenData;
        Bundle bundle;
        s4.f fVar = f12154c;
        Bundle bundle2 = new Bundle();
        h(account);
        v.f("Calling this from your main thread can lead to deadlock");
        v.e(str, "Scope cannot be empty or null.");
        h(account);
        f(context);
        Bundle bundle3 = new Bundle(bundle2);
        g(context, bundle3);
        C0809p.c(context);
        ((F0) ((E0) D0.f6557L.f6558H.a())).getClass();
        if (((Boolean) F0.f6562b.b()).booleanValue() && i(context)) {
            context2 = context;
            ?? abstractC1711g = new AbstractC1711g(context2, null, C0784a.f6585k, InterfaceC1707c.f13019V, C1710f.f13021c);
            v.e(str, "Scope cannot be null!");
            D b6 = D.b();
            b6.f4677d = new s2.d[]{AbstractC1481d.f12157c};
            b6.f4676c = new C1567k((C0784a) abstractC1711g, account, str, bundle3);
            b6.f4675b = 1512;
            try {
                bundle = (Bundle) e(abstractC1711g.d(1, b6.a()), "token retrieval");
            } catch (C1709e e5) {
                fVar.c("%s failed via GoogleAuthServiceClient, falling back to previous approach:\n%s", "token retrieval", Log.getStackTraceString(e5));
            }
            if (bundle != null) {
                tokenData = c(context2, bundle);
                return tokenData.f6480L;
            }
            fVar.c("Service call returned null.", new Object[0]);
            throw new IOException("Service unavailable.");
        }
        context2 = context;
        tokenData = (TokenData) d(context2, f12153b, new y((Object) account, str, (Object) bundle3, (Object) context2));
        return tokenData.f6480L;
    }

    public static TokenData c(Context context, Bundle bundle) {
        TokenData tokenData;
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
        EnumC0790d a6 = EnumC0790d.a(string);
        s4.f fVar = f12154c;
        fVar.c("[GoogleAuthUtil] error status:" + a6 + " with method:getTokenWithDetails", new Object[0]);
        String str = fVar.f12829a;
        if (!EnumC0790d.BAD_AUTHENTICATION.equals(a6) && !EnumC0790d.CAPTCHA.equals(a6) && !EnumC0790d.NEED_PERMISSION.equals(a6) && !EnumC0790d.NEED_REMOTE_CONSENT.equals(a6) && !EnumC0790d.NEEDS_BROWSER.equals(a6) && !EnumC0790d.USER_CANCEL.equals(a6) && !EnumC0790d.DEVICE_MANAGEMENT_REQUIRED.equals(a6) && !EnumC0790d.DM_INTERNAL_ERROR.equals(a6) && !EnumC0790d.DM_SYNC_DISABLED.equals(a6) && !EnumC0790d.DM_ADMIN_BLOCKED.equals(a6) && !EnumC0790d.DM_ADMIN_PENDING_APPROVAL.equals(a6) && !EnumC0790d.DM_STALE_SYNC_REQUIRED.equals(a6) && !EnumC0790d.DM_DEACTIVATED.equals(a6) && !EnumC0790d.DM_REQUIRED.equals(a6) && !EnumC0790d.THIRD_PARTY_DEVICE_MANAGEMENT_REQUIRED.equals(a6) && !EnumC0790d.DM_SCREENLOCK_REQUIRED.equals(a6)) {
            if (!EnumC0790d.NETWORK_ERROR.equals(a6) && !EnumC0790d.SERVICE_UNAVAILABLE.equals(a6) && !EnumC0790d.INTNERNAL_ERROR.equals(a6) && !EnumC0790d.AUTH_SECURITY_ERROR.equals(a6) && !EnumC0790d.ACCOUNT_NOT_PRESENT.equals(a6)) {
                throw new Exception(string);
            }
            throw new IOException(string);
        }
        C0809p.c(context);
        ((C0) A0.f6549L.a()).getClass();
        if (((Boolean) C0.f6553a.b()).booleanValue()) {
            if (pendingIntent != null && intent != null) {
                throw new UserRecoverableAuthException(string, intent, EnumC1484g.zzb);
            }
            Object obj = s2.e.f12776c;
            if (s2.f.a(context) >= Integer.MAX_VALUE && pendingIntent == null) {
                Log.e(str, fVar.b("Recovery PendingIntent is missing on current Gms version: 2147483647 for method: getTokenWithDetails. It should always be present on or above Gms version 2147483647. This indicates a bug in Gms implementation.", new Object[0]));
            }
            if (intent == null) {
                Log.e(str, fVar.b(AbstractC0025m0.D("no recovery Intent found with status=", string, " for method=getTokenWithDetails. This shouldn't happen"), new Object[0]));
            }
            throw new UserRecoverableAuthException(string, intent);
        }
        throw new UserRecoverableAuthException(string, intent);
    }

    public static Object d(Context context, ComponentName componentName, InterfaceC1482e interfaceC1482e) {
        s2.a aVar = new s2.a();
        C1838H a6 = C1838H.a(context);
        try {
            a6.getClass();
            try {
                if (a6.b(new C1835E(componentName), aVar, "GoogleAuthUtil").b()) {
                    try {
                        return interfaceC1482e.k(aVar.a());
                    } catch (RemoteException | InterruptedException | TimeoutException e5) {
                        Log.i("GoogleAuthUtil", "Error on service connection.", e5);
                        throw new IOException("Error on service connection.", e5);
                    }
                }
                throw new IOException("Could not bind to service.");
            } finally {
                a6.c(new C1835E(componentName), aVar);
            }
        } catch (SecurityException e6) {
            Log.w("GoogleAuthUtil", "SecurityException while bind to auth service: " + e6.getMessage());
            throw new IOException("SecurityException while binding to Auth service.", e6);
        }
    }

    public static Object e(o oVar, String str) {
        s4.f fVar = f12154c;
        try {
            return AbstractC0291n6.a(oVar);
        } catch (InterruptedException e5) {
            String D4 = AbstractC0025m0.D("Interrupted while waiting for the task of ", str, " to finish.");
            fVar.c(D4, new Object[0]);
            throw new IOException(D4, e5);
        } catch (CancellationException e6) {
            String D5 = AbstractC0025m0.D("Canceled while waiting for the task of ", str, " to finish.");
            fVar.c(D5, new Object[0]);
            throw new IOException(D5, e6);
        } catch (ExecutionException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof C1709e) {
                throw ((C1709e) cause);
            }
            String D6 = AbstractC0025m0.D("Unable to get a result for ", str, " due to ExecutionException.");
            fVar.c(D6, new Object[0]);
            throw new IOException(D6, e7);
        }
    }

    public static void f(Context context) {
        try {
            i.a(context.getApplicationContext());
        } catch (GooglePlayServicesIncorrectManifestValueException | s2.g e5) {
            throw new Exception(e5.getMessage(), e5);
        } catch (h e6) {
            throw new UserRecoverableAuthException(e6.getMessage(), new Intent(e6.f12791H));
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
        if (!TextUtils.isEmpty(account.name)) {
            for (int i6 = 0; i6 < 3; i6++) {
                if (f12152a[i6].equals(account.type)) {
                    return;
                }
            }
            throw new IllegalArgumentException("Account type not supported");
        }
        throw new IllegalArgumentException("Account name cannot be empty!");
    }

    public static boolean i(Context context) {
        if (s2.e.f12777d.c(context, 17895000) == 0) {
            ((F0) ((E0) D0.f6557L.f6558H.a())).getClass();
            M k6 = ((z0) F0.f6561a.b()).k();
            String str = context.getApplicationInfo().packageName;
            Iterator it = k6.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(str)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
