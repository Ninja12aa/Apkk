package U1;

import M1.AbstractC0138j;
import O2.L7;
import O2.O7;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import r.C1628a;
import t1.C1696b;
import t1.C1699e;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E {

    /* renamed from: e, reason: collision with root package name */
    public static final D f4304e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static final Set f4305f = t5.v.c("ads_management", "create_event", "rsvp_event");

    /* renamed from: g, reason: collision with root package name */
    public static final String f4306g;

    /* renamed from: h, reason: collision with root package name */
    public static volatile E f4307h;

    /* renamed from: c, reason: collision with root package name */
    public final SharedPreferences f4310c;

    /* renamed from: a, reason: collision with root package name */
    public r f4308a = r.NATIVE_WITH_FALLBACK;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC0615e f4309b = EnumC0615e.FRIENDS;

    /* renamed from: d, reason: collision with root package name */
    public final J f4311d = J.FACEBOOK;

    /* JADX WARN: Type inference failed for: r0v0, types: [U1.D, java.lang.Object] */
    static {
        String cls = E.class.toString();
        G5.i.e("LoginManager::class.java.toString()", cls);
        f4306g = cls;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [r.c, java.lang.Object] */
    public E() {
        AbstractC0138j.m();
        SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.loginManager", 0);
        G5.i.e("getApplicationContext().…ER, Context.MODE_PRIVATE)", sharedPreferences);
        this.f4310c = sharedPreferences;
        if (t1.s.f13006l && AbstractC0138j.b() != null) {
            io.sentry.util.q.o(t1.s.a(), "com.android.chrome", new Object());
            Context a6 = t1.s.a();
            String packageName = t1.s.a().getPackageName();
            if (packageName != null) {
                Context applicationContext = a6.getApplicationContext();
                try {
                    io.sentry.util.q.o(applicationContext, packageName, new C1628a(applicationContext));
                } catch (SecurityException unused) {
                }
            }
        }
    }

    public static E a() {
        D d6 = f4304e;
        if (f4307h == null) {
            synchronized (d6) {
                f4307h = new E();
            }
        }
        E e5 = f4307h;
        if (e5 != null) {
            return e5;
        }
        G5.i.i("instance");
        throw null;
    }

    public static void b(Activity activity, t tVar, Map map, t1.n nVar, boolean z3, s sVar) {
        String str;
        String str2;
        z c6 = D.f4302a.c(activity);
        if (c6 != null) {
            String str3 = "fb_mobile_login_complete";
            if (sVar == null) {
                ScheduledExecutorService scheduledExecutorService = z.f4421d;
                if (!R1.a.b(z.class)) {
                    try {
                        c6.b("fb_mobile_login_complete", "");
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, z.class);
                        return;
                    }
                }
                return;
            }
            HashMap hashMap = new HashMap();
            if (z3) {
                str = "1";
            } else {
                str = "0";
            }
            hashMap.put("try_login_activity", str);
            String str4 = sVar.f4377X;
            if (sVar.f4385f0) {
                str3 = "foa_mobile_login_complete";
            }
            ScheduledExecutorService scheduledExecutorService2 = z.f4421d;
            if (!R1.a.b(c6)) {
                try {
                    Bundle b6 = D.b(str4);
                    if (tVar != null) {
                        b6.putString("2_result", tVar.a());
                    }
                    JSONObject jSONObject = null;
                    if (nVar != null) {
                        str2 = nVar.getMessage();
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        b6.putString("5_error_message", nVar.getMessage());
                    }
                    if (!hashMap.isEmpty()) {
                        jSONObject = new JSONObject(hashMap);
                    }
                    if (map != null) {
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        try {
                            for (Map.Entry entry : map.entrySet()) {
                                String str5 = (String) entry.getKey();
                                String str6 = (String) entry.getValue();
                                if (str5 != null) {
                                    jSONObject.put(str5, str6);
                                }
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    if (jSONObject != null) {
                        b6.putString("6_extras", jSONObject.toString());
                    }
                    c6.f4423b.J(str3, b6);
                    if (tVar == t.SUCCESS && !R1.a.b(c6)) {
                        try {
                            z.f4421d.schedule(new y(c6, 0, D.b(str4)), 5L, TimeUnit.SECONDS);
                        } catch (Throwable th2) {
                            R1.a.a(th2, c6);
                        }
                    }
                } catch (Throwable th3) {
                    R1.a.a(th3, c6);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v9, types: [t1.g] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [t1.g] */
    /* JADX WARN: Type inference failed for: r9v3 */
    public final void c(int i6, Intent intent, c1.d dVar) {
        t tVar;
        boolean z3;
        t1.n nVar;
        C1696b c1696b;
        Map map;
        s sVar;
        ?? r9;
        G g6;
        C1696b c1696b2;
        boolean z4;
        C1696b c1696b3;
        t tVar2 = t.ERROR;
        if (intent != null) {
            intent.setExtrasClassLoader(u.class.getClassLoader());
            u uVar = (u) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (uVar != null) {
                s sVar2 = uVar.f4395Y;
                tVar = uVar.f4390H;
                if (i6 != -1) {
                    if (i6 != 0) {
                        nVar = null;
                        c1696b2 = null;
                        z4 = false;
                        c1696b3 = c1696b2;
                        sVar = sVar2;
                        z3 = z4;
                        r9 = c1696b2;
                        map = uVar.f4396Z;
                        c1696b = c1696b3;
                    } else {
                        z4 = true;
                        nVar = null;
                        c1696b3 = null;
                        c1696b2 = null;
                        sVar = sVar2;
                        z3 = z4;
                        r9 = c1696b2;
                        map = uVar.f4396Z;
                        c1696b = c1696b3;
                    }
                } else if (tVar == t.SUCCESS) {
                    C1696b c1696b4 = uVar.f4391L;
                    c1696b2 = uVar.f4392M;
                    z4 = false;
                    c1696b3 = c1696b4;
                    nVar = null;
                    sVar = sVar2;
                    z3 = z4;
                    r9 = c1696b2;
                    map = uVar.f4396Z;
                    c1696b = c1696b3;
                } else {
                    nVar = new t1.n(uVar.f4393Q);
                    c1696b2 = null;
                    z4 = false;
                    c1696b3 = c1696b2;
                    sVar = sVar2;
                    z3 = z4;
                    r9 = c1696b2;
                    map = uVar.f4396Z;
                    c1696b = c1696b3;
                }
            }
            tVar = tVar2;
            nVar = null;
            c1696b = null;
            map = null;
            sVar = null;
            r9 = 0;
            z3 = false;
        } else {
            if (i6 == 0) {
                tVar = t.CANCEL;
                z3 = true;
                nVar = null;
                c1696b = null;
                map = null;
                sVar = null;
                r9 = 0;
            }
            tVar = tVar2;
            nVar = null;
            c1696b = null;
            map = null;
            sVar = null;
            r9 = 0;
            z3 = false;
        }
        if (nVar == null && c1696b == null && !z3) {
            nVar = new t1.n("Unexpected call to LoginManager.onActivityResult");
        }
        t1.n nVar2 = nVar;
        b(null, tVar, map, nVar2, true, sVar);
        if (c1696b != null) {
            Date date = C1696b.f12919e0;
            C1699e.f12940f.d().c(c1696b, true);
            O7.a();
        }
        if (r9 != 0) {
            L7.a(r9);
        }
        if (dVar != null) {
            if (c1696b != null && sVar != null) {
                Set set = sVar.f4374L;
                Set set2 = c1696b.f12923L;
                G5.i.f("<this>", set2);
                ArrayList arrayList = new ArrayList();
                for (Object obj : set2) {
                    if (obj != null) {
                        arrayList.add(obj);
                    }
                }
                Set z6 = AbstractC1729h.z(arrayList);
                if (sVar.f4378Y) {
                    z6.retainAll(set);
                }
                G5.i.f("<this>", set);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : set) {
                    if (obj2 != null) {
                        arrayList2.add(obj2);
                    }
                }
                Set z7 = AbstractC1729h.z(arrayList2);
                z7.removeAll(z6);
                g6 = new G(c1696b, r9, z6, z7);
            } else {
                g6 = null;
            }
            if (!z3 && (g6 == null || !g6.f4316c.isEmpty())) {
                if (nVar2 != null) {
                    String message = nVar2.getMessage();
                    io.flutter.plugin.common.a aVar = dVar.f6416L;
                    if (aVar != null) {
                        aVar.c("FAILED", message, null);
                        dVar.f6416L = null;
                        return;
                    }
                    return;
                }
                if (c1696b != null && g6 != null) {
                    SharedPreferences.Editor edit = this.f4310c.edit();
                    edit.putBoolean("express_login_allowed", true);
                    edit.apply();
                    P.n nVar3 = new P.n(g6.f4314a);
                    io.flutter.plugin.common.a aVar2 = dVar.f6416L;
                    if (aVar2 != null) {
                        aVar2.a(nVar3);
                        dVar.f6416L = null;
                        return;
                    }
                    return;
                }
                return;
            }
            io.flutter.plugin.common.a aVar3 = dVar.f6416L;
            if (aVar3 != null) {
                aVar3.c("CANCELLED", "User has cancelled login with facebook", null);
                dVar.f6416L = null;
            }
        }
    }
}
