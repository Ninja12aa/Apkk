package D2;

import J2.B;
import J2.C0076c;
import J2.C0091s;
import J2.EnumC0090q;
import J2.N;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;
import q2.E;
import q2.I;
import r2.AbstractC1189c;
import r2.C1206t;
import x7.C1496e;
import y7.s;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f1401a = s.C(new C1496e(f.f1398a, "MOBILE_APP_INSTALL"), new C1496e(f.f1399b, "CUSTOM_APP_EVENTS"));

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final JSONObject a(f fVar, C0076c c0076c, String str, boolean z8, Context context) {
        String G8;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", f1401a.get(fVar));
        if (!AbstractC1189c.f15674c) {
            Log.w("c", "initStore should have been called before calling setUserID");
            AbstractC1189c.a();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = AbstractC1189c.f15672a;
        reentrantReadWriteLock.readLock().lock();
        try {
            String str2 = AbstractC1189c.f15673b;
            reentrantReadWriteLock.readLock().unlock();
            if (str2 != null) {
                jSONObject.put("app_user_id", str2);
            }
            EnumC0090q enumC0090q = EnumC0090q.ServiceUpdateCompliance;
            if (!C0091s.b(enumC0090q)) {
                jSONObject.put("anon_id", str);
            }
            jSONObject.put("application_tracking_enabled", !z8);
            q2.s sVar = q2.s.f15565a;
            jSONObject.put("advertiser_id_collection_enabled", I.b());
            String str3 = null;
            if (c0076c != null) {
                if (C0091s.b(enumC0090q)) {
                    if (Build.VERSION.SDK_INT < 31 || !N.B(context)) {
                        jSONObject.put("anon_id", str);
                    } else if (!c0076c.f3549e) {
                        jSONObject.put("anon_id", str);
                    }
                }
                if (c0076c.f3547c != null) {
                    if (!C0091s.b(enumC0090q)) {
                        jSONObject.put("attribution", c0076c.f3547c);
                    } else if (Build.VERSION.SDK_INT < 31 || !N.B(context)) {
                        jSONObject.put("attribution", c0076c.f3547c);
                    } else if (!c0076c.f3549e) {
                        jSONObject.put("attribution", c0076c.f3547c);
                    }
                }
                if (c0076c.a() != null) {
                    jSONObject.put("advertiser_id", c0076c.a());
                    jSONObject.put("advertiser_tracking_enabled", !c0076c.f3549e);
                }
                if (!c0076c.f3549e) {
                    C1206t c1206t = C1206t.f15715a;
                    if (!O2.a.b(C1206t.class)) {
                        try {
                            boolean z9 = C1206t.f15717c.get();
                            C1206t c1206t2 = C1206t.f15715a;
                            if (!z9) {
                                c1206t2.b();
                            }
                            HashMap hashMap = new HashMap();
                            hashMap.putAll(C1206t.f15718d);
                            hashMap.putAll(c1206t2.a());
                            G8 = N.G(hashMap);
                        } catch (Throwable th) {
                            O2.a.a(th, C1206t.class);
                        }
                        if (G8.length() != 0) {
                            jSONObject.put("ud", G8);
                        }
                    }
                    G8 = null;
                    if (G8.length() != 0) {
                    }
                }
                String str4 = c0076c.f3548d;
                if (str4 != null) {
                    jSONObject.put("installer_package", str4);
                }
            }
            i a2 = i.f1403b.a();
            if (a2 != null && !O2.a.b(a2)) {
                try {
                    str3 = a2.a().getString("campaign_ids", null);
                } catch (Throwable th2) {
                    O2.a.a(th2, a2);
                }
            }
            if (str3 != null) {
                jSONObject.put("campaign_ids", str3);
            }
            try {
                N.M(jSONObject, context);
            } catch (Exception e9) {
                i4.e eVar = B.f3472c;
                i4.e.m(E.f15452c, "AppEvents", "Fetching extended device info parameters failed: '%s'", e9.toString());
            }
            JSONObject o8 = N.o();
            if (o8 != null) {
                Iterator<String> keys = o8.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject.put(next, o8.get(next));
                }
            }
            jSONObject.put("application_package_name", context.getPackageName());
            return jSONObject;
        } catch (Throwable th3) {
            AbstractC1189c.f15672a.readLock().unlock();
            throw th3;
        }
    }
}
