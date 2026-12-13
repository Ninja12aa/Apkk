package q2;

import J2.N;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.Date;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import o4.AbstractC1032b;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import r2.AbstractC1194h;
import r2.C1196j;

/* loaded from: classes.dex */
public final /* synthetic */ class q implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15563a;

    public /* synthetic */ q(int i9) {
        this.f15563a = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        C1156a c1156a;
        String string;
        F f9;
        C1196j c1196j;
        String string2;
        switch (this.f15563a) {
            case 0:
                Context context = s.f15572h;
                if (context != null) {
                    return context.getCacheDir();
                }
                kotlin.jvm.internal.k.k("applicationContext");
                throw null;
            default:
                C1159d n2 = C1159d.f15497f.n();
                SharedPreferences sharedPreferences = n2.f15500b.f3838a;
                if (sharedPreferences.contains("com.facebook.AccessTokenManager.CachedAccessToken") && (string2 = sharedPreferences.getString("com.facebook.AccessTokenManager.CachedAccessToken", null)) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(string2);
                        Date date = C1156a.f15477y;
                        c1156a = E2.e.i(jSONObject);
                    } catch (JSONException unused) {
                    }
                    if (c1156a != null) {
                        n2.c(c1156a, false);
                    }
                    C1073K c1073k = C1164i.f15544f;
                    C1164i q4 = c1073k.q();
                    string = ((J5.D) q4.f15547b).f3838a.getString("com.facebook.ProfileManager.CachedProfile", null);
                    if (string != null) {
                        try {
                            f9 = new F(new JSONObject(string));
                        } catch (JSONException unused2) {
                        }
                        if (f9 != null) {
                            q4.a(f9, false);
                        }
                        Date date2 = C1156a.f15477y;
                        if (E2.e.r() && ((F) c1073k.q().f15548c) == null) {
                            AbstractC1032b.s();
                        }
                        Context a2 = s.a();
                        String str = s.f15568d;
                        String str2 = C1196j.f15690c;
                        if (I.c()) {
                            C1196j c1196j2 = new C1196j(a2, str);
                            ScheduledThreadPoolExecutor b9 = C1196j.b();
                            if (b9 == null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            b9.execute(new Z4.d(29, a2, c1196j2));
                        }
                        if (!O2.a.b(I.class)) {
                            try {
                                Context a4 = s.a();
                                ApplicationInfo applicationInfo = a4.getPackageManager().getApplicationInfo(a4.getPackageName(), 128);
                                kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                                Bundle bundle = applicationInfo.metaData;
                                if (bundle != null && bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                                    C1196j c1196j3 = new C1196j(a4, (String) null);
                                    Bundle bundle2 = new Bundle();
                                    if (!N.y()) {
                                        bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                        Log.w("q2.I", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
                                    }
                                    if (I.c()) {
                                        c1196j3.d("fb_auto_applink", bundle2);
                                    }
                                }
                            } catch (PackageManager.NameNotFoundException unused3) {
                            } catch (Throwable th) {
                                O2.a.a(th, I.class);
                            }
                        }
                        Context applicationContext = s.a().getApplicationContext();
                        kotlin.jvm.internal.k.e(applicationContext, "getApplicationContext().applicationContext");
                        c1196j = new C1196j(applicationContext, (String) null);
                        if (!O2.a.b(c1196j)) {
                            try {
                                AbstractC1194h.c(1);
                            } catch (Throwable th2) {
                                O2.a.a(th2, c1196j);
                            }
                        }
                        return null;
                    }
                    f9 = null;
                    if (f9 != null) {
                    }
                    Date date22 = C1156a.f15477y;
                    if (E2.e.r()) {
                        AbstractC1032b.s();
                    }
                    Context a22 = s.a();
                    String str3 = s.f15568d;
                    String str22 = C1196j.f15690c;
                    if (I.c()) {
                    }
                    if (!O2.a.b(I.class)) {
                    }
                    Context applicationContext2 = s.a().getApplicationContext();
                    kotlin.jvm.internal.k.e(applicationContext2, "getApplicationContext().applicationContext");
                    c1196j = new C1196j(applicationContext2, (String) null);
                    if (!O2.a.b(c1196j)) {
                    }
                    return null;
                }
                c1156a = null;
                if (c1156a != null) {
                }
                C1073K c1073k2 = C1164i.f15544f;
                C1164i q42 = c1073k2.q();
                string = ((J5.D) q42.f15547b).f3838a.getString("com.facebook.ProfileManager.CachedProfile", null);
                if (string != null) {
                }
                f9 = null;
                if (f9 != null) {
                }
                Date date222 = C1156a.f15477y;
                if (E2.e.r()) {
                }
                Context a222 = s.a();
                String str32 = s.f15568d;
                String str222 = C1196j.f15690c;
                if (I.c()) {
                }
                if (!O2.a.b(I.class)) {
                }
                Context applicationContext22 = s.a().getApplicationContext();
                kotlin.jvm.internal.k.e(applicationContext22, "getApplicationContext().applicationContext");
                c1196j = new C1196j(applicationContext22, (String) null);
                if (!O2.a.b(c1196j)) {
                }
                return null;
        }
    }
}
