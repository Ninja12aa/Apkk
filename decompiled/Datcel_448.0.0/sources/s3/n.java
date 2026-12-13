package s3;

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
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.p000authapi.zbb;
import m3.AbstractC0987a;
import org.json.JSONException;
import r3.C1207a;

/* loaded from: classes.dex */
public final class n extends zbb {

    /* renamed from: a, reason: collision with root package name */
    public final RevocationBoundService f16024a;

    public n(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
        this.f16024a = revocationBoundService;
    }

    public final void d() {
        AppOpsManager appOpsManager;
        int callingUid = Binder.getCallingUid();
        RevocationBoundService revocationBoundService = this.f16024a;
        u3.k a2 = D3.d.a(revocationBoundService);
        a2.getClass();
        try {
            appOpsManager = (AppOpsManager) a2.f16552a.getSystemService("appops");
        } catch (SecurityException unused) {
        }
        if (appOpsManager == null) {
            throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
        }
        appOpsManager.checkPackage(callingUid, "com.google.android.gms");
        try {
            PackageInfo packageInfo = revocationBoundService.getPackageManager().getPackageInfo("com.google.android.gms", 64);
            u3.k e9 = u3.k.e(revocationBoundService);
            e9.getClass();
            if (packageInfo != null) {
                if (u3.k.g(packageInfo, false)) {
                    return;
                }
                if (u3.k.g(packageInfo, true)) {
                    Context context = e9.f16552a;
                    try {
                        if (!u3.j.f16548c) {
                            try {
                                PackageInfo f9 = D3.d.a(context).f(Build.VERSION.SDK_INT >= 28 ? 134217792 : 64, "com.google.android.gms");
                                u3.k.e(context);
                                if (f9 == null || u3.k.g(f9, false) || !u3.k.g(f9, true)) {
                                    u3.j.f16547b = false;
                                } else {
                                    u3.j.f16547b = true;
                                }
                                u3.j.f16548c = true;
                            } catch (PackageManager.NameNotFoundException e10) {
                                Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e10);
                                u3.j.f16548c = true;
                            }
                        }
                        if (u3.j.f16547b || !"user".equals(Build.TYPE)) {
                            return;
                        } else {
                            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                        }
                    } catch (Throwable th) {
                        u3.j.f16548c = true;
                        throw th;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            if (Log.isLoggable("UidVerifier", 3)) {
                Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            }
        }
        throw new SecurityException(U4.e.g("Calling UID ", Binder.getCallingUid(), " is not Google Play services."));
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    public final boolean zba(int i9, Parcel parcel, Parcel parcel2, int i10) {
        GoogleSignInOptions googleSignInOptions;
        String e9;
        RevocationBoundService revocationBoundService = this.f16024a;
        if (i9 != 1) {
            if (i9 != 2) {
                return false;
            }
            d();
            k.Y(revocationBoundService).Z();
            return true;
        }
        d();
        b a2 = b.a(revocationBoundService);
        GoogleSignInAccount b9 = a2.b();
        GoogleSignInOptions googleSignInOptions2 = GoogleSignInOptions.f9947x;
        if (b9 != null) {
            String e10 = a2.e("defaultGoogleSignInAccount");
            if (!TextUtils.isEmpty(e10) && (e9 = a2.e(b.f("googleSignInOptions", e10))) != null) {
                try {
                    googleSignInOptions = GoogleSignInOptions.i(e9);
                } catch (JSONException unused) {
                }
                googleSignInOptions2 = googleSignInOptions;
            }
            googleSignInOptions = null;
            googleSignInOptions2 = googleSignInOptions;
        }
        GoogleSignInOptions googleSignInOptions3 = googleSignInOptions2;
        D.g(googleSignInOptions3);
        C1207a c1207a = new C1207a(revocationBoundService, null, AbstractC0987a.f14248a, googleSignInOptions3, new com.google.android.gms.common.api.k(new Y7.b(5), Looper.getMainLooper()));
        if (b9 != null) {
            c1207a.d();
        } else {
            c1207a.signOut();
        }
        return true;
    }
}
