package R2;

import J2.AbstractC0082i;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import h2.C0779a;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import q2.C1156a;
import q2.C1159d;
import u.C1273a;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: c, reason: collision with root package name */
    public static final w f5827c = new w();

    /* renamed from: d, reason: collision with root package name */
    public static final Set f5828d = t2.c.A("ads_management", "create_event", "rsvp_event");

    /* renamed from: e, reason: collision with root package name */
    public static final String f5829e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile x f5830f;

    /* renamed from: a, reason: collision with root package name */
    public int f5831a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final SharedPreferences f5832b;

    static {
        String cls = x.class.toString();
        kotlin.jvm.internal.k.e(cls, "LoginManager::class.java.toString()");
        f5829e = cls;
    }

    public x() {
        AbstractC0082i.k();
        SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.loginManager", 0);
        kotlin.jvm.internal.k.e(sharedPreferences, "getApplicationContext().…ER, Context.MODE_PRIVATE)");
        this.f5832b = sharedPreferences;
        if (!q2.s.l || AbstractC0082i.c() == null) {
            return;
        }
        l5.g.b(q2.s.a(), "com.android.chrome", new C0249c());
        Context a2 = q2.s.a();
        String packageName = q2.s.a().getPackageName();
        if (packageName == null) {
            return;
        }
        Context applicationContext = a2.getApplicationContext();
        try {
            l5.g.b(applicationContext, packageName, new C1273a(applicationContext));
        } catch (SecurityException unused) {
        }
    }

    public static x a() {
        w wVar = f5827c;
        if (f5830f == null) {
            synchronized (wVar) {
                f5830f = new x();
            }
        }
        x xVar = f5830f;
        if (xVar != null) {
            return xVar;
        }
        kotlin.jvm.internal.k.k("instance");
        throw null;
    }

    public static void b(Activity activity, int i9, Map map, q2.m mVar, boolean z8, o oVar) {
        s c3 = w.f5825a.c(activity);
        if (c3 == null) {
            return;
        }
        if (oVar == null) {
            ScheduledExecutorService scheduledExecutorService = s.f5814d;
            if (O2.a.b(s.class)) {
                return;
            }
            try {
                c3.b("fb_mobile_login_complete", StringUtils.EMPTY);
                return;
            } catch (Throwable th) {
                O2.a.a(th, s.class);
                return;
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("try_login_activity", z8 ? "1" : "0");
        String str = oVar.f5780e;
        String str2 = oVar.f5788z ? "foa_mobile_login_complete" : "fb_mobile_login_complete";
        if (O2.a.b(c3)) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService2 = s.f5814d;
        try {
            Bundle b9 = w.b(str);
            if (i9 != 0) {
                b9.putString("2_result", B2.v.g(i9));
            }
            if ((mVar != null ? mVar.getMessage() : null) != null) {
                b9.putString("5_error_message", mVar.getMessage());
            }
            JSONObject jSONObject = hashMap.isEmpty() ? null : new JSONObject(hashMap);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str3 = (String) entry.getKey();
                        String str4 = (String) entry.getValue();
                        if (str3 != null) {
                            jSONObject.put(str3, str4);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                b9.putString("6_extras", jSONObject.toString());
            }
            c3.f5816b.r(str2, b9);
            if (i9 != 1 || O2.a.b(c3)) {
                return;
            }
            try {
                s.f5814d.schedule(new A6.l(21, c3, w.b(str)), 5L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                O2.a.a(th2, c3);
            }
        } catch (Throwable th3) {
            O2.a.a(th3, c3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v8, types: [q2.f] */
    /* JADX WARN: Type inference failed for: r9v3, types: [q2.f] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i9, Intent intent, L6.c cVar) {
        int i10;
        boolean z8;
        q2.m mVar;
        C1156a c1156a;
        o oVar;
        Map map;
        int i11;
        Map map2;
        ?? r9;
        z zVar;
        C1156a c1156a2;
        boolean z9;
        C1156a c1156a3;
        if (intent != null) {
            intent.setExtrasClassLoader(p.class.getClassLoader());
            p pVar = (p) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (pVar != null) {
                int i12 = pVar.f5789a;
                if (i9 != -1) {
                    if (i9 != 0) {
                        mVar = null;
                        c1156a2 = null;
                        z9 = false;
                        c1156a3 = c1156a2;
                        Map map3 = pVar.f5795t;
                        oVar = pVar.f5794f;
                        c1156a = c1156a3;
                        z8 = z9;
                        i11 = i12;
                        r9 = c1156a2;
                        map2 = map3;
                    } else {
                        z9 = true;
                        mVar = null;
                        c1156a3 = null;
                        c1156a2 = null;
                        Map map32 = pVar.f5795t;
                        oVar = pVar.f5794f;
                        c1156a = c1156a3;
                        z8 = z9;
                        i11 = i12;
                        r9 = c1156a2;
                        map2 = map32;
                    }
                } else if (i12 == 1) {
                    C1156a c1156a4 = pVar.f5790b;
                    c1156a2 = pVar.f5791c;
                    z9 = false;
                    c1156a3 = c1156a4;
                    mVar = null;
                    Map map322 = pVar.f5795t;
                    oVar = pVar.f5794f;
                    c1156a = c1156a3;
                    z8 = z9;
                    i11 = i12;
                    r9 = c1156a2;
                    map2 = map322;
                } else {
                    mVar = new q2.k(pVar.f5792d);
                    c1156a2 = null;
                    z9 = false;
                    c1156a3 = c1156a2;
                    Map map3222 = pVar.f5795t;
                    oVar = pVar.f5794f;
                    c1156a = c1156a3;
                    z8 = z9;
                    i11 = i12;
                    r9 = c1156a2;
                    map2 = map3222;
                }
                if (mVar == null && c1156a == null && !z8) {
                    mVar = new q2.m("Unexpected call to LoginManager.onActivityResult");
                }
                q2.m mVar2 = mVar;
                b(null, i11, map2, mVar2, true, oVar);
                if (c1156a != null) {
                    Date date = C1156a.f15477y;
                    C1159d.f15497f.n().c(c1156a, true);
                    AbstractC1032b.s();
                }
                if (r9 != 0) {
                    P7.i.u(r9);
                }
                if (cVar != null) {
                    if (c1156a == null || oVar == null) {
                        zVar = null;
                    } else {
                        Set set = oVar.f5777b;
                        LinkedHashSet linkedHashSet = new LinkedHashSet(y7.g.O(c1156a.f15480b));
                        if (oVar.f5781f) {
                            linkedHashSet.retainAll(set);
                        }
                        LinkedHashSet linkedHashSet2 = new LinkedHashSet(y7.g.O(set));
                        linkedHashSet2.removeAll(linkedHashSet);
                        zVar = new z(c1156a, r9, linkedHashSet, linkedHashSet2);
                    }
                    if (z8 || (zVar != null && zVar.f5837c.isEmpty())) {
                        Y6.i iVar = cVar.f4346b;
                        if (iVar != null) {
                            iVar.a(null, "CANCELLED", "User has cancelled login with facebook");
                            cVar.f4346b = null;
                            return;
                        }
                        return;
                    }
                    if (mVar2 != null) {
                        String message = mVar2.getMessage();
                        Y6.i iVar2 = cVar.f4346b;
                        if (iVar2 != null) {
                            iVar2.a(null, "FAILED", message);
                            cVar.f4346b = null;
                            return;
                        }
                        return;
                    }
                    if (c1156a == null || zVar == null) {
                        return;
                    }
                    SharedPreferences.Editor edit = this.f5832b.edit();
                    edit.putBoolean("express_login_allowed", true);
                    edit.apply();
                    C0779a c0779a = new C0779a(zVar.f5835a);
                    Y6.i iVar3 = cVar.f4346b;
                    if (iVar3 != null) {
                        iVar3.c(c0779a);
                        cVar.f4346b = null;
                        return;
                    }
                    return;
                }
                return;
            }
        } else if (i9 == 0) {
            i10 = 2;
            z8 = true;
            mVar = null;
            c1156a = null;
            oVar = null;
            map = null;
            i11 = i10;
            map2 = map;
            r9 = map;
            if (mVar == null) {
                mVar = new q2.m("Unexpected call to LoginManager.onActivityResult");
            }
            q2.m mVar22 = mVar;
            b(null, i11, map2, mVar22, true, oVar);
            if (c1156a != null) {
            }
            if (r9 != 0) {
            }
            if (cVar != null) {
            }
        }
        i10 = 3;
        mVar = null;
        c1156a = null;
        oVar = null;
        map = null;
        z8 = false;
        i11 = i10;
        map2 = map;
        r9 = map;
        if (mVar == null) {
        }
        q2.m mVar222 = mVar;
        b(null, i11, map2, mVar222, true, oVar);
        if (c1156a != null) {
        }
        if (r9 != 0) {
        }
        if (cVar != null) {
        }
    }
}
