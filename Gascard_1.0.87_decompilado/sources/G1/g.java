package G1;

import M1.C0131c;
import M1.C0150w;
import M1.EnumC0147t;
import M1.H;
import M1.T;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import o4.C1501b;
import org.json.JSONObject;
import s5.C1678f;
import t1.F;
import t1.J;
import t5.s;
import u1.AbstractC1768c;
import u1.C1790y;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f1066a = s.b(new C1678f(f.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL"), new C1678f(f.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS"));

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JSONObject a(f fVar, C0131c c0131c, String str, boolean z3, Context context) {
        String C6;
        G5.i.f("activityType", fVar);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f1066a.get(fVar));
        if (!AbstractC1768c.f13437c) {
            Log.w("c", "initStore should have been called before calling setUserID");
            AbstractC1768c.a();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = AbstractC1768c.f13435a;
        reentrantReadWriteLock.readLock().lock();
        try {
            String str2 = AbstractC1768c.f13436b;
            reentrantReadWriteLock.readLock().unlock();
            if (str2 != null) {
                jSONObject.put("app_user_id", str2);
            }
            EnumC0147t enumC0147t = EnumC0147t.ServiceUpdateCompliance;
            if (!C0150w.b(enumC0147t)) {
                jSONObject.put("anon_id", str);
            }
            jSONObject.put("application_tracking_enabled", !z3);
            t1.s sVar = t1.s.f12996a;
            jSONObject.put("advertiser_id_collection_enabled", J.b());
            String str3 = null;
            if (c0131c != null) {
                if (C0150w.b(enumC0147t)) {
                    if (Build.VERSION.SDK_INT >= 31 && T.x(context)) {
                        if (!c0131c.f2055e) {
                            jSONObject.put("anon_id", str);
                        }
                    } else {
                        jSONObject.put("anon_id", str);
                    }
                }
                if (c0131c.f2053c != null) {
                    if (C0150w.b(enumC0147t)) {
                        if (Build.VERSION.SDK_INT >= 31 && T.x(context)) {
                            if (!c0131c.f2055e) {
                                jSONObject.put("attribution", c0131c.f2053c);
                            }
                        } else {
                            jSONObject.put("attribution", c0131c.f2053c);
                        }
                    } else {
                        jSONObject.put("attribution", c0131c.f2053c);
                    }
                }
                if (c0131c.a() != null) {
                    jSONObject.put("advertiser_id", c0131c.a());
                    jSONObject.put("advertiser_tracking_enabled", !c0131c.f2055e);
                }
                if (!c0131c.f2055e) {
                    C1790y c1790y = C1790y.f13475a;
                    if (!R1.a.b(C1790y.class)) {
                        try {
                            if (!C1790y.f13477c.get()) {
                                c1790y.b();
                            }
                            HashMap hashMap = new HashMap();
                            hashMap.putAll(C1790y.f13478d);
                            hashMap.putAll(c1790y.a());
                            C6 = T.C(hashMap);
                        } catch (Throwable th) {
                            R1.a.a(th, C1790y.class);
                        }
                        if (C6.length() != 0) {
                            jSONObject.put("ud", C6);
                        }
                    }
                    C6 = null;
                    if (C6.length() != 0) {
                    }
                }
                String str4 = c0131c.f2054d;
                if (str4 != null) {
                    jSONObject.put("installer_package", str4);
                }
            }
            i a6 = i.f1068b.a();
            if (a6 != null && !R1.a.b(a6)) {
                try {
                    str3 = a6.a().getString("campaign_ids", null);
                } catch (Throwable th2) {
                    R1.a.a(th2, a6);
                }
            }
            if (str3 != null) {
                jSONObject.put("campaign_ids", str3);
            }
            try {
                T.I(jSONObject, context);
            } catch (Exception e5) {
                C1501b c1501b = H.f1999d;
                C1501b.t(F.APP_EVENTS, "AppEvents", "Fetching extended device info parameters failed: '%s'", e5.toString());
            }
            JSONObject o6 = T.o();
            if (o6 != null) {
                Iterator<String> keys = o6.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, o6.get(next));
                }
            }
            jSONObject.put("application_package_name", context.getPackageName());
            return jSONObject;
        } catch (Throwable th3) {
            AbstractC1768c.f13435a.readLock().unlock();
            throw th3;
        }
    }
}
