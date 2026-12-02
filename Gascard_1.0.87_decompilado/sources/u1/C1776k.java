package u1;

import M1.A;
import M1.AbstractC0138j;
import M1.AbstractC0152y;
import M1.C0150w;
import M1.D;
import M1.EnumC0147t;
import M1.H;
import M1.T;
import O2.K7;
import O2.U7;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import o4.C1501b;
import org.json.JSONException;
import s5.C1678f;
import t1.C1696b;
import t1.F;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.k */
/* loaded from: classes.dex */
public final class C1776k {

    /* renamed from: c */
    public static final String f13454c;

    /* renamed from: d */
    public static ScheduledThreadPoolExecutor f13455d;

    /* renamed from: e */
    public static final EnumC1775j f13456e;

    /* renamed from: f */
    public static final Object f13457f;

    /* renamed from: g */
    public static String f13458g;

    /* renamed from: h */
    public static boolean f13459h;

    /* renamed from: a */
    public final String f13460a;

    /* renamed from: b */
    public final C1767b f13461b;

    static {
        String canonicalName = C1776k.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        f13454c = canonicalName;
        f13456e = EnumC1775j.AUTO;
        f13457f = new Object();
    }

    public C1776k(String str, String str2) {
        AbstractC0138j.m();
        this.f13460a = str;
        Date date = C1696b.f12919e0;
        C1696b b6 = K7.b();
        if (b6 != null && !b6.a() && (str2 == null || str2.equals(b6.f12929a0))) {
            this.f13461b = new C1767b(b6.f12926X, t1.s.b());
        } else {
            if (str2 == null) {
                t1.s.a();
                str2 = t1.s.b();
            }
            this.f13461b = new C1767b(null, str2);
        }
        C1501b.o();
    }

    public static final /* synthetic */ String a() {
        if (R1.a.b(C1776k.class)) {
            return null;
        }
        try {
            return f13458g;
        } catch (Throwable th) {
            R1.a.a(th, C1776k.class);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor b() {
        if (R1.a.b(C1776k.class)) {
            return null;
        }
        try {
            return f13455d;
        } catch (Throwable th) {
            R1.a.a(th, C1776k.class);
            return null;
        }
    }

    public static final /* synthetic */ Object c() {
        if (R1.a.b(C1776k.class)) {
            return null;
        }
        try {
            return f13457f;
        } catch (Throwable th) {
            R1.a.a(th, C1776k.class);
            return null;
        }
    }

    public static /* synthetic */ void f(C1776k c1776k, String str, Double d6, Bundle bundle, boolean z3, UUID uuid) {
        if (R1.a.b(C1776k.class)) {
            return;
        }
        try {
            c1776k.e(str, d6, bundle, z3, uuid, null);
        } catch (Throwable th) {
            R1.a.a(th, C1776k.class);
        }
    }

    public final void d(String str, Bundle bundle) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            try {
                f(this, str, null, bundle, false, G1.d.b());
            } catch (Throwable th) {
                th = th;
                R1.a.a(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0092 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #4 {all -> 0x0037, blocks: (B:5:0x000f, B:12:0x001a, B:14:0x0020, B:17:0x002a, B:19:0x0030, B:22:0x003a, B:24:0x0049, B:26:0x0063, B:29:0x00a4, B:31:0x00b0, B:33:0x00b6, B:36:0x00bf, B:37:0x00c4, B:38:0x00c8, B:40:0x00ce, B:99:0x00d6, B:45:0x00de, B:48:0x00e5, B:55:0x00ed, B:56:0x011b, B:59:0x0129, B:61:0x0138, B:67:0x0159, B:69:0x0167, B:71:0x016f, B:72:0x0177, B:75:0x018c, B:84:0x019a, B:80:0x01ac, B:93:0x0151, B:101:0x00c2, B:103:0x006a, B:105:0x0074, B:107:0x007a, B:110:0x0083, B:111:0x0088, B:112:0x008c, B:114:0x0092, B:117:0x009a, B:125:0x0086, B:127:0x004f, B:129:0x0057, B:131:0x005d, B:87:0x0144, B:90:0x0149), top: B:4:0x000f, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #4 {all -> 0x0037, blocks: (B:5:0x000f, B:12:0x001a, B:14:0x0020, B:17:0x002a, B:19:0x0030, B:22:0x003a, B:24:0x0049, B:26:0x0063, B:29:0x00a4, B:31:0x00b0, B:33:0x00b6, B:36:0x00bf, B:37:0x00c4, B:38:0x00c8, B:40:0x00ce, B:99:0x00d6, B:45:0x00de, B:48:0x00e5, B:55:0x00ed, B:56:0x011b, B:59:0x0129, B:61:0x0138, B:67:0x0159, B:69:0x0167, B:71:0x016f, B:72:0x0177, B:75:0x018c, B:84:0x019a, B:80:0x01ac, B:93:0x0151, B:101:0x00c2, B:103:0x006a, B:105:0x0074, B:107:0x007a, B:110:0x0083, B:111:0x0088, B:112:0x008c, B:114:0x0092, B:117:0x009a, B:125:0x0086, B:127:0x004f, B:129:0x0057, B:131:0x005d, B:87:0x0144, B:90:0x0149), top: B:4:0x000f, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129 A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #4 {all -> 0x0037, blocks: (B:5:0x000f, B:12:0x001a, B:14:0x0020, B:17:0x002a, B:19:0x0030, B:22:0x003a, B:24:0x0049, B:26:0x0063, B:29:0x00a4, B:31:0x00b0, B:33:0x00b6, B:36:0x00bf, B:37:0x00c4, B:38:0x00c8, B:40:0x00ce, B:99:0x00d6, B:45:0x00de, B:48:0x00e5, B:55:0x00ed, B:56:0x011b, B:59:0x0129, B:61:0x0138, B:67:0x0159, B:69:0x0167, B:71:0x016f, B:72:0x0177, B:75:0x018c, B:84:0x019a, B:80:0x01ac, B:93:0x0151, B:101:0x00c2, B:103:0x006a, B:105:0x0074, B:107:0x007a, B:110:0x0083, B:111:0x0088, B:112:0x008c, B:114:0x0092, B:117:0x009a, B:125:0x0086, B:127:0x004f, B:129:0x0057, B:131:0x005d, B:87:0x0144, B:90:0x0149), top: B:4:0x000f, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0138 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #4 {all -> 0x0037, blocks: (B:5:0x000f, B:12:0x001a, B:14:0x0020, B:17:0x002a, B:19:0x0030, B:22:0x003a, B:24:0x0049, B:26:0x0063, B:29:0x00a4, B:31:0x00b0, B:33:0x00b6, B:36:0x00bf, B:37:0x00c4, B:38:0x00c8, B:40:0x00ce, B:99:0x00d6, B:45:0x00de, B:48:0x00e5, B:55:0x00ed, B:56:0x011b, B:59:0x0129, B:61:0x0138, B:67:0x0159, B:69:0x0167, B:71:0x016f, B:72:0x0177, B:75:0x018c, B:84:0x019a, B:80:0x01ac, B:93:0x0151, B:101:0x00c2, B:103:0x006a, B:105:0x0074, B:107:0x007a, B:110:0x0083, B:111:0x0088, B:112:0x008c, B:114:0x0092, B:117:0x009a, B:125:0x0086, B:127:0x004f, B:129:0x0057, B:131:0x005d, B:87:0x0144, B:90:0x0149), top: B:4:0x000f, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0159 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #4 {all -> 0x0037, blocks: (B:5:0x000f, B:12:0x001a, B:14:0x0020, B:17:0x002a, B:19:0x0030, B:22:0x003a, B:24:0x0049, B:26:0x0063, B:29:0x00a4, B:31:0x00b0, B:33:0x00b6, B:36:0x00bf, B:37:0x00c4, B:38:0x00c8, B:40:0x00ce, B:99:0x00d6, B:45:0x00de, B:48:0x00e5, B:55:0x00ed, B:56:0x011b, B:59:0x0129, B:61:0x0138, B:67:0x0159, B:69:0x0167, B:71:0x016f, B:72:0x0177, B:75:0x018c, B:84:0x019a, B:80:0x01ac, B:93:0x0151, B:101:0x00c2, B:103:0x006a, B:105:0x0074, B:107:0x007a, B:110:0x0083, B:111:0x0088, B:112:0x008c, B:114:0x0092, B:117:0x009a, B:125:0x0086, B:127:0x004f, B:129:0x0057, B:131:0x005d, B:87:0x0144, B:90:0x0149), top: B:4:0x000f, inners: #0, #6 }] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.Currency] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.Currency] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(String str, Double d6, Bundle bundle, boolean z3, UUID uuid, C1783r c1783r) {
        C1783r c1783r2;
        Bundle bundle2;
        boolean contains;
        List list;
        List list2;
        Iterator it;
        Double d7;
        List list3;
        List<String> list4;
        String string;
        if (!R1.a.b(this) && str != null) {
            try {
                if (str.length() != 0) {
                    boolean z4 = false;
                    if (!z3) {
                        if (G1.k.c()) {
                            if (!str.equals("fb_mobile_purchase")) {
                                if (!str.equals("Subscribe")) {
                                    if (str.equals("StartTrial")) {
                                    }
                                }
                            }
                            Log.w(f13454c, "You are logging purchase events while auto-logging of in-app purchase is enabled in the SDK. Make sure you don't log duplicate events");
                            if ((C0150w.b(EnumC0147t.AndroidManualImplicitPurchaseDedupe) && str.equals("fb_mobile_purchase")) || (C0150w.b(EnumC0147t.AndroidManualImplicitSubsDedupe) && (str.equals("Subscribe") || str.equals("StartTrial")))) {
                                List list5 = E1.p.f870a;
                                ?? r22 = 0;
                                if (d6 != null) {
                                    d7 = d6;
                                } else {
                                    A b6 = D.b(t1.s.b());
                                    if (b6 != null) {
                                        list = b6.f1984u;
                                    } else {
                                        list = null;
                                    }
                                    if (list != null && !b6.f1984u.isEmpty()) {
                                        list2 = b6.f1984u;
                                        it = list2.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                String str2 = (String) it.next();
                                                if (bundle != null) {
                                                    try {
                                                        d7 = Double.valueOf(bundle.getDouble(str2));
                                                        break;
                                                    } catch (Exception unused) {
                                                        continue;
                                                    }
                                                }
                                            } else {
                                                d7 = null;
                                                break;
                                            }
                                        }
                                    }
                                    list2 = E1.p.f871b;
                                    it = list2.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                        }
                                    }
                                }
                                List list6 = E1.p.f870a;
                                A b7 = D.b(t1.s.b());
                                if (b7 != null) {
                                    list3 = b7.f1983t;
                                } else {
                                    list3 = null;
                                }
                                if (list3 != null && !b7.f1983t.isEmpty()) {
                                    list4 = b7.f1983t;
                                    for (String str3 : list4) {
                                        if (bundle != null) {
                                            try {
                                                string = bundle.getString(str3);
                                            } catch (Exception unused2) {
                                                continue;
                                            }
                                        } else {
                                            string = r22;
                                        }
                                        if (string != null && string.length() != 0) {
                                            r22 = Currency.getInstance(string);
                                            break;
                                        }
                                    }
                                    if (d7 != null && r22 != 0) {
                                        C1678f a6 = E1.p.a(E1.t.c(U7.a(new E1.a(str, d7.doubleValue(), r22)), System.currentTimeMillis(), false, U7.a(new C1678f(bundle, c1783r))), bundle, c1783r);
                                        bundle2 = (Bundle) a6.f12839H;
                                        c1783r2 = (C1783r) a6.f12840L;
                                        if (AbstractC0152y.b("app_events_killswitch", t1.s.b(), false)) {
                                            C1501b c1501b = H.f1999d;
                                            C1501b.t(F.APP_EVENTS, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                                            return;
                                        }
                                        F1.b bVar = F1.b.f946a;
                                        if (!R1.a.b(F1.b.class)) {
                                            try {
                                            } catch (Throwable th) {
                                                R1.a.a(th, F1.b.class);
                                            }
                                            if (F1.b.f947b) {
                                                contains = F1.b.f948c.contains(str);
                                                if (contains) {
                                                    C1678f e5 = C1501b.e(bundle2, c1783r2, z3);
                                                    Bundle bundle3 = (Bundle) e5.f12839H;
                                                    C1783r c1783r3 = (C1783r) e5.f12840L;
                                                    try {
                                                        if (!F1.f.f957a.c(bundle3)) {
                                                            F1.h.b(str, bundle3);
                                                        }
                                                        F1.a.a(bundle3);
                                                        F1.d.e(str, bundle3);
                                                        F1.i.b(bundle3);
                                                        F1.f.b(bundle3);
                                                        String str4 = this.f13460a;
                                                        if (G1.d.f1063k == 0) {
                                                            z4 = true;
                                                        }
                                                        C1501b.a(new C1770e(str4, str, d6, bundle3, z3, z4, uuid, c1783r3), this.f13461b);
                                                        return;
                                                    } catch (JSONException e6) {
                                                        C1501b c1501b2 = H.f1999d;
                                                        C1501b.t(F.APP_EVENTS, "AppEvents", "JSON encoding for app event failed: '%s'", e6.toString());
                                                        return;
                                                    } catch (t1.n e7) {
                                                        C1501b c1501b3 = H.f1999d;
                                                        C1501b.t(F.APP_EVENTS, "AppEvents", "Invalid app event: %s", e7.toString());
                                                        return;
                                                    }
                                                }
                                                return;
                                            }
                                        }
                                        contains = false;
                                        if (contains) {
                                        }
                                    }
                                }
                                list4 = E1.p.f870a;
                                while (r7.hasNext()) {
                                }
                                if (d7 != null) {
                                    C1678f a62 = E1.p.a(E1.t.c(U7.a(new E1.a(str, d7.doubleValue(), r22)), System.currentTimeMillis(), false, U7.a(new C1678f(bundle, c1783r))), bundle, c1783r);
                                    bundle2 = (Bundle) a62.f12839H;
                                    c1783r2 = (C1783r) a62.f12840L;
                                    if (AbstractC0152y.b("app_events_killswitch", t1.s.b(), false)) {
                                    }
                                }
                            }
                        }
                    }
                    c1783r2 = c1783r;
                    bundle2 = bundle;
                    if (AbstractC0152y.b("app_events_killswitch", t1.s.b(), false)) {
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    public final void g(String str, Bundle bundle) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            try {
                f(this, str, null, bundle, true, G1.d.b());
            } catch (Throwable th) {
                th = th;
                R1.a.a(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public C1776k(Context context, String str) {
        this(T.l(context), str);
    }
}
