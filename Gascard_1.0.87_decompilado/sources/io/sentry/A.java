package io.sentry;

import O2.K7;
import O2.O7;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1696b;
import t1.C1699e;
import t1.C1704j;
import u.RunnableC1758s;
import u1.AbstractC1773h;
import u1.C1776k;
import u1.EnumC1780o;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class A implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8465a;

    public /* synthetic */ A(int i6) {
        this.f8465a = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0101 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        C1696b c1696b;
        String string;
        t1.G g6;
        C1776k c1776k;
        String string2;
        switch (this.f8465a) {
            case 0:
                return InetAddress.getLocalHost();
            case 1:
                return new ArrayList();
            case 2:
                return io.sentry.android.core.internal.util.f.f9266c.a();
            case 3:
                Context context = t1.s.f13003h;
                if (context != null) {
                    return context.getCacheDir();
                }
                G5.i.i("applicationContext");
                throw null;
            default:
                F3.f fVar = C1704j.f12976f;
                C1699e d6 = C1699e.f12940f.d();
                SharedPreferences sharedPreferences = d6.f12943b.f3153a;
                if (sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") && (string2 = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string2);
                        Date date = C1696b.f12919e0;
                        c1696b = K7.a(jSONObject);
                    } catch (JSONException unused) {
                    }
                    if (c1696b != null) {
                        d6.c(c1696b, false);
                    }
                    C1704j f2 = fVar.f();
                    string = ((O3.A) f2.f12979b).f3153a.getString("com.facebook.ProfileManager.CachedProfile", null);
                    if (string != null) {
                        try {
                            g6 = new t1.G(new JSONObject(string));
                        } catch (JSONException unused2) {
                        }
                        if (g6 != null) {
                            f2.a(g6, false);
                        }
                        Date date2 = C1696b.f12919e0;
                        if (K7.c() && ((t1.G) fVar.f().f12980c) == null) {
                            O7.a();
                        }
                        Context a6 = t1.s.a();
                        String str = t1.s.f12999d;
                        String str2 = C1776k.f13454c;
                        if (t1.J.c()) {
                            C1776k c1776k2 = new C1776k(a6, str);
                            ScheduledThreadPoolExecutor b6 = C1776k.b();
                            if (b6 != null) {
                                b6.execute(new RunnableC1758s(a6, 5, c1776k2));
                            } else {
                                throw new IllegalStateException("Required value was null.");
                            }
                        }
                        if (!R1.a.b(t1.J.class)) {
                            try {
                                Context a7 = t1.s.a();
                                ApplicationInfo applicationInfo = a7.getPackageManager().getApplicationInfo(a7.getPackageName(), RecognitionOptions.ITF);
                                G5.i.e("ctx.packageManager.getAp…ageManager.GET_META_DATA)", applicationInfo);
                                Bundle bundle = applicationInfo.metaData;
                                if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                                    C1776k c1776k3 = new C1776k(a7, (String) null);
                                    Bundle bundle2 = new Bundle();
                                    if (!M1.T.u()) {
                                        bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                        Log.w("t1.J", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                    }
                                    if (t1.J.c()) {
                                        c1776k3.d("fb_auto_applink", bundle2);
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException unused3) {
                            } catch (Throwable th) {
                                R1.a.a(th, t1.J.class);
                            }
                        }
                        Context applicationContext = t1.s.a().getApplicationContext();
                        G5.i.e("getApplicationContext().applicationContext", applicationContext);
                        c1776k = new C1776k(applicationContext, (String) null);
                        if (!R1.a.b(c1776k)) {
                            try {
                                AbstractC1773h.c(EnumC1780o.EXPLICIT);
                            } catch (Throwable th2) {
                                R1.a.a(th2, c1776k);
                            }
                        }
                        return null;
                    }
                    g6 = null;
                    if (g6 != null) {
                    }
                    Date date22 = C1696b.f12919e0;
                    if (K7.c()) {
                        O7.a();
                    }
                    Context a62 = t1.s.a();
                    String str3 = t1.s.f12999d;
                    String str22 = C1776k.f13454c;
                    if (t1.J.c()) {
                    }
                    if (!R1.a.b(t1.J.class)) {
                    }
                    Context applicationContext2 = t1.s.a().getApplicationContext();
                    G5.i.e("getApplicationContext().applicationContext", applicationContext2);
                    c1776k = new C1776k(applicationContext2, (String) null);
                    if (!R1.a.b(c1776k)) {
                    }
                    return null;
                }
                c1696b = null;
                if (c1696b != null) {
                }
                C1704j f22 = fVar.f();
                string = ((O3.A) f22.f12979b).f3153a.getString("com.facebook.ProfileManager.CachedProfile", null);
                if (string != null) {
                }
                g6 = null;
                if (g6 != null) {
                }
                Date date222 = C1696b.f12919e0;
                if (K7.c()) {
                }
                Context a622 = t1.s.a();
                String str32 = t1.s.f12999d;
                String str222 = C1776k.f13454c;
                if (t1.J.c()) {
                }
                if (!R1.a.b(t1.J.class)) {
                }
                Context applicationContext22 = t1.s.a().getApplicationContext();
                G5.i.e("getApplicationContext().applicationContext", applicationContext22);
                c1776k = new C1776k(applicationContext22, (String) null);
                if (!R1.a.b(c1776k)) {
                }
                return null;
        }
    }
}
