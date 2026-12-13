package r2;

import J2.AbstractC0082i;
import J2.AbstractC0093u;
import J2.B;
import J2.C0091s;
import J2.C0094v;
import J2.C0097y;
import J2.EnumC0090q;
import J2.N;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import org.json.JSONException;
import p7.C1073K;
import q2.C1156a;
import q2.E;
import x7.C1496e;

/* renamed from: r2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1196j {

    /* renamed from: c, reason: collision with root package name */
    public static final String f15690c;

    /* renamed from: d, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f15691d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f15692e;

    /* renamed from: f, reason: collision with root package name */
    public static String f15693f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f15694g;

    /* renamed from: a, reason: collision with root package name */
    public final String f15695a;

    /* renamed from: b, reason: collision with root package name */
    public final C1188b f15696b;

    static {
        String canonicalName = C1196j.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.AppEventsLoggerImpl";
        }
        f15690c = canonicalName;
        f15692e = new Object();
    }

    public C1196j(String str, String str2) {
        AbstractC0082i.k();
        this.f15695a = str;
        Date date = C1156a.f15477y;
        C1156a o8 = E2.e.o();
        if (o8 == null || o8.a() || !(str2 == null || str2.equals(o8.f15486u))) {
            if (str2 == null) {
                q2.s.a();
                str2 = q2.s.b();
            }
            this.f15696b = new C1188b(null, str2);
        } else {
            this.f15696b = new C1188b(o8.f15483e, q2.s.b());
        }
        C1073K.r();
    }

    public static final /* synthetic */ String a() {
        if (O2.a.b(C1196j.class)) {
            return null;
        }
        try {
            return f15693f;
        } catch (Throwable th) {
            O2.a.a(th, C1196j.class);
            return null;
        }
    }

    public static final /* synthetic */ ScheduledThreadPoolExecutor b() {
        if (O2.a.b(C1196j.class)) {
            return null;
        }
        try {
            return f15691d;
        } catch (Throwable th) {
            O2.a.a(th, C1196j.class);
            return null;
        }
    }

    public static final /* synthetic */ Object c() {
        if (O2.a.b(C1196j.class)) {
            return null;
        }
        try {
            return f15692e;
        } catch (Throwable th) {
            O2.a.a(th, C1196j.class);
            return null;
        }
    }

    public static /* synthetic */ void f(C1196j c1196j, String str, Double d4, Bundle bundle, boolean z8, UUID uuid) {
        if (O2.a.b(C1196j.class)) {
            return;
        }
        try {
            c1196j.e(str, d4, bundle, z8, uuid, null);
        } catch (Throwable th) {
            O2.a.a(th, C1196j.class);
        }
    }

    public final void d(String str, Bundle bundle) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            try {
                f(this, str, null, bundle, false, D2.d.b());
            } catch (Throwable th) {
                th = th;
                O2.a.a(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x008d A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x000e, B:12:0x0019, B:14:0x001f, B:17:0x0029, B:19:0x002f, B:21:0x0035, B:23:0x0044, B:25:0x005e, B:28:0x009f, B:30:0x00ab, B:32:0x00b1, B:35:0x00ba, B:36:0x00bf, B:37:0x00c3, B:39:0x00c9, B:98:0x00d1, B:44:0x00d9, B:47:0x00e0, B:54:0x00e8, B:55:0x011a, B:58:0x012a, B:60:0x0137, B:66:0x0158, B:68:0x0166, B:70:0x016e, B:71:0x0178, B:74:0x018d, B:83:0x019c, B:79:0x01ac, B:92:0x0150, B:100:0x00bd, B:102:0x0065, B:104:0x006f, B:106:0x0075, B:109:0x007e, B:110:0x0083, B:111:0x0087, B:113:0x008d, B:116:0x0095, B:124:0x0081, B:126:0x004a, B:128:0x0052, B:130:0x0058, B:86:0x0143, B:89:0x0148), top: B:4:0x000e, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x009e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9 A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x000e, B:12:0x0019, B:14:0x001f, B:17:0x0029, B:19:0x002f, B:21:0x0035, B:23:0x0044, B:25:0x005e, B:28:0x009f, B:30:0x00ab, B:32:0x00b1, B:35:0x00ba, B:36:0x00bf, B:37:0x00c3, B:39:0x00c9, B:98:0x00d1, B:44:0x00d9, B:47:0x00e0, B:54:0x00e8, B:55:0x011a, B:58:0x012a, B:60:0x0137, B:66:0x0158, B:68:0x0166, B:70:0x016e, B:71:0x0178, B:74:0x018d, B:83:0x019c, B:79:0x01ac, B:92:0x0150, B:100:0x00bd, B:102:0x0065, B:104:0x006f, B:106:0x0075, B:109:0x007e, B:110:0x0083, B:111:0x0087, B:113:0x008d, B:116:0x0095, B:124:0x0081, B:126:0x004a, B:128:0x0052, B:130:0x0058, B:86:0x0143, B:89:0x0148), top: B:4:0x000e, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012a A[Catch: all -> 0x0115, TRY_ENTER, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x000e, B:12:0x0019, B:14:0x001f, B:17:0x0029, B:19:0x002f, B:21:0x0035, B:23:0x0044, B:25:0x005e, B:28:0x009f, B:30:0x00ab, B:32:0x00b1, B:35:0x00ba, B:36:0x00bf, B:37:0x00c3, B:39:0x00c9, B:98:0x00d1, B:44:0x00d9, B:47:0x00e0, B:54:0x00e8, B:55:0x011a, B:58:0x012a, B:60:0x0137, B:66:0x0158, B:68:0x0166, B:70:0x016e, B:71:0x0178, B:74:0x018d, B:83:0x019c, B:79:0x01ac, B:92:0x0150, B:100:0x00bd, B:102:0x0065, B:104:0x006f, B:106:0x0075, B:109:0x007e, B:110:0x0083, B:111:0x0087, B:113:0x008d, B:116:0x0095, B:124:0x0081, B:126:0x004a, B:128:0x0052, B:130:0x0058, B:86:0x0143, B:89:0x0148), top: B:4:0x000e, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0137 A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x000e, B:12:0x0019, B:14:0x001f, B:17:0x0029, B:19:0x002f, B:21:0x0035, B:23:0x0044, B:25:0x005e, B:28:0x009f, B:30:0x00ab, B:32:0x00b1, B:35:0x00ba, B:36:0x00bf, B:37:0x00c3, B:39:0x00c9, B:98:0x00d1, B:44:0x00d9, B:47:0x00e0, B:54:0x00e8, B:55:0x011a, B:58:0x012a, B:60:0x0137, B:66:0x0158, B:68:0x0166, B:70:0x016e, B:71:0x0178, B:74:0x018d, B:83:0x019c, B:79:0x01ac, B:92:0x0150, B:100:0x00bd, B:102:0x0065, B:104:0x006f, B:106:0x0075, B:109:0x007e, B:110:0x0083, B:111:0x0087, B:113:0x008d, B:116:0x0095, B:124:0x0081, B:126:0x004a, B:128:0x0052, B:130:0x0058, B:86:0x0143, B:89:0x0148), top: B:4:0x000e, inners: #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158 A[Catch: all -> 0x0115, TRY_LEAVE, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x000e, B:12:0x0019, B:14:0x001f, B:17:0x0029, B:19:0x002f, B:21:0x0035, B:23:0x0044, B:25:0x005e, B:28:0x009f, B:30:0x00ab, B:32:0x00b1, B:35:0x00ba, B:36:0x00bf, B:37:0x00c3, B:39:0x00c9, B:98:0x00d1, B:44:0x00d9, B:47:0x00e0, B:54:0x00e8, B:55:0x011a, B:58:0x012a, B:60:0x0137, B:66:0x0158, B:68:0x0166, B:70:0x016e, B:71:0x0178, B:74:0x018d, B:83:0x019c, B:79:0x01ac, B:92:0x0150, B:100:0x00bd, B:102:0x0065, B:104:0x006f, B:106:0x0075, B:109:0x007e, B:110:0x0083, B:111:0x0087, B:113:0x008d, B:116:0x0095, B:124:0x0081, B:126:0x004a, B:128:0x0052, B:130:0x0058, B:86:0x0143, B:89:0x0148), top: B:4:0x000e, inners: #5, #6 }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Currency] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.Currency] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(String str, Double d4, Bundle bundle, boolean z8, UUID uuid, C1200n c1200n) {
        C1200n c1200n2;
        boolean b9;
        boolean contains;
        List list;
        Iterator it;
        Double d7;
        List<String> list2;
        String string;
        if (O2.a.b(this) || str == null) {
            return;
        }
        try {
            if (str.length() == 0) {
                return;
            }
            if (!z8 && D2.k.c() && (str.equals("fb_mobile_purchase") || str.equals("Subscribe") || str.equals("StartTrial"))) {
                Log.w(f15690c, "You are logging purchase events while auto-logging of in-app purchase is enabled in the SDK. Make sure you don't log duplicate events");
                if ((C0091s.b(EnumC0090q.AndroidManualImplicitPurchaseDedupe) && str.equals("fb_mobile_purchase")) || (C0091s.b(EnumC0090q.AndroidManualImplicitSubsDedupe) && (str.equals("Subscribe") || str.equals("StartTrial")))) {
                    List list3 = B2.q.f394a;
                    ?? r12 = 0;
                    if (d4 != null) {
                        d7 = d4;
                    } else {
                        C0094v b10 = C0097y.b(q2.s.b());
                        if ((b10 != null ? b10.f3644u : null) != null && !b10.f3644u.isEmpty()) {
                            list = b10.f3644u;
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    d7 = null;
                                    break;
                                }
                                String str2 = (String) it.next();
                                if (bundle != null) {
                                    try {
                                        d7 = Double.valueOf(bundle.getDouble(str2));
                                        break;
                                    } catch (Exception unused) {
                                        continue;
                                    }
                                }
                            }
                        }
                        list = B2.q.f395b;
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                    }
                    List list4 = B2.q.f394a;
                    C0094v b11 = C0097y.b(q2.s.b());
                    if ((b11 != null ? b11.f3643t : null) != null && !b11.f3643t.isEmpty()) {
                        list2 = b11.f3643t;
                        for (String str3 : list2) {
                            if (bundle != null) {
                                try {
                                    string = bundle.getString(str3);
                                } catch (Exception unused2) {
                                    continue;
                                }
                            } else {
                                string = r12;
                            }
                            if (string != null && string.length() != 0) {
                                r12 = Currency.getInstance(string);
                                break;
                            }
                        }
                        if (d7 != null && r12 != 0) {
                            C1496e a2 = B2.q.a(B2.t.c(AbstractC1198l.m(new B2.a(str, d7.doubleValue(), r12)), System.currentTimeMillis(), false, AbstractC1198l.m(new C1496e(bundle, c1200n))), bundle, c1200n);
                            Bundle bundle2 = (Bundle) a2.f17658a;
                            c1200n2 = (C1200n) a2.f17659b;
                            bundle = bundle2;
                            b9 = AbstractC0093u.b("app_events_killswitch", q2.s.b(), false);
                            E e9 = E.f15452c;
                            if (b9) {
                                i4.e eVar = B.f3472c;
                                i4.e.m(e9, "AppEvents", "KillSwitch is enabled and fail to log app event: %s", str);
                                return;
                            }
                            C2.b bVar = C2.b.f1054a;
                            if (!O2.a.b(C2.b.class)) {
                                try {
                                } catch (Throwable th) {
                                    O2.a.a(th, C2.b.class);
                                }
                                if (C2.b.f1055b) {
                                    contains = C2.b.f1056c.contains(str);
                                    if (contains) {
                                        C1496e j9 = C1073K.j(bundle, c1200n2, z8);
                                        Bundle bundle3 = (Bundle) j9.f17658a;
                                        C1200n c1200n3 = (C1200n) j9.f17659b;
                                        try {
                                            if (!C2.f.f1065a.c(bundle3)) {
                                                C2.h.b(str, bundle3);
                                            }
                                            C2.a.a(bundle3);
                                            C2.d.e(str, bundle3);
                                            C2.i.b(bundle3);
                                            C2.f.b(bundle3);
                                            C1073K.g(new C1191e(this.f15695a, str, d4, bundle3, z8, D2.d.f1396k == 0, uuid, c1200n3), this.f15696b);
                                            return;
                                        } catch (JSONException e10) {
                                            i4.e eVar2 = B.f3472c;
                                            i4.e.m(e9, "AppEvents", "JSON encoding for app event failed: '%s'", e10.toString());
                                            return;
                                        } catch (q2.m e11) {
                                            i4.e eVar3 = B.f3472c;
                                            i4.e.m(e9, "AppEvents", "Invalid app event: %s", e11.toString());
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
                    list2 = B2.q.f394a;
                    while (r4.hasNext()) {
                    }
                    if (d7 != null) {
                        C1496e a22 = B2.q.a(B2.t.c(AbstractC1198l.m(new B2.a(str, d7.doubleValue(), r12)), System.currentTimeMillis(), false, AbstractC1198l.m(new C1496e(bundle, c1200n))), bundle, c1200n);
                        Bundle bundle22 = (Bundle) a22.f17658a;
                        c1200n2 = (C1200n) a22.f17659b;
                        bundle = bundle22;
                        b9 = AbstractC0093u.b("app_events_killswitch", q2.s.b(), false);
                        E e92 = E.f15452c;
                        if (b9) {
                        }
                    }
                }
            }
            c1200n2 = c1200n;
            b9 = AbstractC0093u.b("app_events_killswitch", q2.s.b(), false);
            E e922 = E.f15452c;
            if (b9) {
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    public final void g(String str, Bundle bundle) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            try {
                f(this, str, null, bundle, true, D2.d.b());
            } catch (Throwable th) {
                th = th;
                O2.a.a(th, this);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public C1196j(Context context, String str) {
        this(N.l(context), str);
    }
}
