package q2;

import B.AbstractC0025m0;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import io.sentry.SentryBaseEvent;
import o2.AbstractC1496a;
import org.json.JSONException;
import t2.AbstractC1711g;
import t2.C1710f;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n extends H2.c {

    /* renamed from: f, reason: collision with root package name */
    public final RevocationBoundService f12441f;

    public n(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 0);
        this.f12441f = revocationBoundService;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [t2.g, p2.a] */
    /* JADX WARN: Type inference failed for: r7v2, types: [u2.a, java.lang.Object] */
    @Override // H2.c
    public final boolean o(int i6, Parcel parcel, Parcel parcel2) {
        String d6;
        RevocationBoundService revocationBoundService = this.f12441f;
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            r();
            C1567k.J(revocationBoundService).K();
            return true;
        }
        r();
        C1558b a6 = C1558b.a(revocationBoundService);
        GoogleSignInAccount b6 = a6.b();
        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.f6501d0;
        if (b6 != null) {
            String d7 = a6.d("defaultGoogleSignInAccount");
            if (!TextUtils.isEmpty(d7) && (d6 = a6.d(C1558b.f("googleSignInOptions", d7))) != null) {
                try {
                    googleSignInOptions = GoogleSignInOptions.b(d6);
                } catch (JSONException unused) {
                }
            }
            googleSignInOptions = null;
        }
        GoogleSignInOptions googleSignInOptions2 = googleSignInOptions;
        v.g(googleSignInOptions2);
        ?? abstractC1711g = new AbstractC1711g(revocationBoundService, null, AbstractC1496a.f12184a, googleSignInOptions2, new C1710f(new Object(), Looper.getMainLooper()));
        if (b6 != null) {
            abstractC1711g.f();
        } else {
            abstractC1711g.g();
        }
        return true;
    }

    public final void r() {
        AppOpsManager appOpsManager;
        int callingUid = Binder.getCallingUid();
        RevocationBoundService revocationBoundService = this.f12441f;
        E2.b a6 = E2.c.a(revocationBoundService);
        a6.getClass();
        try {
            appOpsManager = (AppOpsManager) a6.f899a.getSystemService("appops");
        } catch (SecurityException unused) {
        }
        if (appOpsManager != null) {
            appOpsManager.checkPackage(callingUid, "com.google.android.gms");
            int i6 = 64;
            try {
                PackageInfo packageInfo = revocationBoundService.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                s2.j c6 = s2.j.c(revocationBoundService);
                c6.getClass();
                if (packageInfo != null) {
                    if (!s2.j.d(packageInfo, false)) {
                        if (s2.j.d(packageInfo, true)) {
                            Context context = (Context) c6.f12787a;
                            try {
                                if (!s2.i.f12783c) {
                                    try {
                                        E2.b a7 = E2.c.a(context);
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            i6 = 134217792;
                                        }
                                        PackageInfo packageInfo2 = a7.f899a.getPackageManager().getPackageInfo("com.google.android.gms", i6);
                                        s2.j.c(context);
                                        if (packageInfo2 != null && !s2.j.d(packageInfo2, false) && s2.j.d(packageInfo2, true)) {
                                            s2.i.f12782b = true;
                                        } else {
                                            s2.i.f12782b = false;
                                        }
                                        s2.i.f12783c = true;
                                    } catch (PackageManager.NameNotFoundException e5) {
                                        Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e5);
                                        s2.i.f12783c = true;
                                    }
                                }
                                if (!s2.i.f12782b && SentryBaseEvent.JsonKeys.USER.equals(Build.TYPE)) {
                                    Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                                } else {
                                    return;
                                }
                            } catch (Throwable th) {
                                s2.i.f12783c = true;
                                throw th;
                            }
                        }
                    } else {
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
            throw new SecurityException(AbstractC0025m0.k("Calling UID ", Binder.getCallingUid(), " is not Google Play services."));
        }
        throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
    }
}
