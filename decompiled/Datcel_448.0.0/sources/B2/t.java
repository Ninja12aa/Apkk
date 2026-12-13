package B2;

import J2.C0091s;
import J2.C0094v;
import J2.C0097y;
import J2.EnumC0090q;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import r2.C1200n;
import x7.C1496e;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static String f408d;

    /* renamed from: a, reason: collision with root package name */
    public static final t f405a = new t();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f406b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f407c = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f409e = new AtomicBoolean(false);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133 A[Catch: all -> 0x0107, TryCatch #3 {all -> 0x0107, blocks: (B:34:0x00b8, B:36:0x00d6, B:38:0x00dd, B:41:0x00eb, B:48:0x00fb, B:52:0x010a, B:55:0x0125, B:59:0x0133, B:67:0x0121, B:68:0x00e2, B:71:0x00f2, B:82:0x0158, B:83:0x015d, B:86:0x016d, B:88:0x0174, B:89:0x017f, B:93:0x0198, B:95:0x01a0, B:96:0x01a8, B:98:0x01b0, B:100:0x01ef, B:104:0x01c6, B:106:0x01ce, B:107:0x01d6, B:109:0x01de, B:122:0x01fc, B:123:0x0206, B:125:0x020c, B:127:0x0214, B:130:0x022c, B:131:0x0231, B:133:0x0237, B:137:0x0253, B:150:0x025b, B:156:0x0261, B:153:0x0269, B:140:0x0271, B:147:0x0277, B:143:0x027f, B:162:0x021f, B:64:0x011b), top: B:33:0x00b8, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r23v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized Bundle c(List list, long j9, boolean z8, List list2) {
        Class<t> cls;
        Bundle bundle;
        Bundle bundle2;
        long j10;
        boolean z9;
        ?? r12;
        Long l;
        ?? r02;
        long j11;
        Object b9;
        Class<t> cls2 = t.class;
        synchronized (cls2) {
            try {
                try {
                    Bundle bundle3 = null;
                    if (O2.a.b(t.class)) {
                        return null;
                    }
                    try {
                        if (list2.isEmpty()) {
                            return null;
                        }
                        if (list.size() != list2.size()) {
                            return null;
                        }
                        ArrayList arrayList = new ArrayList();
                        int size = list.size();
                        ?? r82 = 0;
                        int i9 = 0;
                        while (i9 < size) {
                            a aVar = (a) list.get(i9);
                            C1496e c1496e = (C1496e) list2.get(i9);
                            Bundle bundle4 = (Bundle) c1496e.f17658a;
                            C1200n c1200n = (C1200n) c1496e.f17659b;
                            cls = cls2;
                            try {
                                a aVar2 = new a(aVar.f310a, new BigDecimal(String.valueOf(aVar.f311b)).setScale(2, RoundingMode.HALF_UP).doubleValue(), aVar.f312c);
                                List<C1496e> list3 = z8 ? (List) f406b.get(aVar2) : (List) f407c.get(aVar2);
                                if (list3 == null || list3.isEmpty()) {
                                    bundle2 = bundle3;
                                    j10 = 0;
                                    z9 = false;
                                    Bundle bundle5 = bundle2;
                                    r12 = bundle5;
                                    l = r12;
                                    r02 = bundle5;
                                } else {
                                    Object obj = bundle3;
                                    Object obj2 = obj;
                                    ?? r23 = obj2;
                                    z9 = false;
                                    Object obj3 = obj;
                                    for (C1496e c1496e2 : list3) {
                                        long longValue = ((Number) c1496e2.f17658a).longValue();
                                        C1496e c1496e3 = (C1496e) c1496e2.f17659b;
                                        bundle = bundle3;
                                        try {
                                            Bundle bundle6 = (Bundle) c1496e3.f17658a;
                                            C1200n c1200n2 = (C1200n) c1496e3.f17659b;
                                            long abs = Math.abs(j9 - longValue);
                                            List list4 = q.f394a;
                                            C0094v b10 = C0097y.b(q2.s.b());
                                            if ((b10 != null ? b10.f3647x : bundle) != null) {
                                                Long l8 = b10.f3647x;
                                                if (l8 != null && l8.longValue() == 0) {
                                                }
                                                j11 = b10.f3647x.longValue();
                                                if (abs <= j11) {
                                                    if (r23 != 0 && longValue >= r23.longValue()) {
                                                    }
                                                    t tVar = f405a;
                                                    boolean z10 = !z8;
                                                    if (!O2.a.b(t.class)) {
                                                        try {
                                                            obj3 = tVar.b(bundle4, c1200n, bundle6, c1200n2, z10, false);
                                                        } catch (Throwable th) {
                                                            O2.a.a(th, t.class);
                                                        }
                                                        b9 = f405a.b(bundle4, c1200n, bundle6, c1200n2, z10, true);
                                                        if (b9 != null) {
                                                            obj2 = b9;
                                                        }
                                                        if (obj3 == null) {
                                                            r23 = Long.valueOf(longValue);
                                                            arrayList.add(new C1496e(aVar2, Long.valueOf(longValue)));
                                                            z9 = true;
                                                        }
                                                    }
                                                    obj3 = bundle;
                                                    b9 = f405a.b(bundle4, c1200n, bundle6, c1200n2, z10, true);
                                                    if (b9 != null) {
                                                    }
                                                    if (obj3 == null) {
                                                    }
                                                }
                                                bundle3 = bundle;
                                                obj3 = obj3;
                                                r23 = r23;
                                            }
                                            j11 = q.f396c;
                                            if (abs <= j11) {
                                            }
                                            bundle3 = bundle;
                                            obj3 = obj3;
                                            r23 = r23;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            O2.a.a(th, t.class);
                                            return bundle;
                                        }
                                    }
                                    bundle2 = bundle3;
                                    j10 = 0;
                                    r12 = obj2;
                                    r02 = obj3;
                                    l = r23;
                                }
                                if (r12 != null) {
                                    if (r82 == 0) {
                                        r82 = new Bundle();
                                    }
                                    r82.putString("fb_iap_test_dedup_result", "1");
                                    r82.putString("fb_iap_test_dedup_key_used", r12);
                                }
                                if (z9) {
                                    if (r82 == 0) {
                                        r82 = new Bundle();
                                    }
                                    r82.putString("fb_iap_non_deduped_event_time", String.valueOf(l != null ? l.longValue() / PipesIterator.DEFAULT_QUEUE_SIZE : j10));
                                    r82.putString("fb_iap_actual_dedup_result", "1");
                                    r82.putString("fb_iap_actual_dedup_key_used", r02);
                                }
                                if (z8 && !z9) {
                                    ConcurrentHashMap concurrentHashMap = f407c;
                                    if (concurrentHashMap.get(aVar2) == null) {
                                        concurrentHashMap.put(aVar2, new ArrayList());
                                    }
                                    List list5 = (List) concurrentHashMap.get(aVar2);
                                    if (list5 != null) {
                                        list5.add(new C1496e(Long.valueOf(j9), new C1496e(bundle4, c1200n)));
                                    }
                                } else if (!z8 && !z9) {
                                    ConcurrentHashMap concurrentHashMap2 = f406b;
                                    if (concurrentHashMap2.get(aVar2) == null) {
                                        concurrentHashMap2.put(aVar2, new ArrayList());
                                    }
                                    List list6 = (List) concurrentHashMap2.get(aVar2);
                                    if (list6 != null) {
                                        list6.add(new C1496e(Long.valueOf(j9), new C1496e(bundle4, c1200n)));
                                    }
                                }
                                i9++;
                                cls2 = cls;
                                bundle3 = bundle2;
                                r82 = r82;
                            } catch (Throwable th3) {
                                th = th3;
                                bundle = bundle3;
                                O2.a.a(th, t.class);
                                return bundle;
                            }
                        }
                        cls = cls2;
                        bundle = bundle3;
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C1496e c1496e4 = (C1496e) it.next();
                            List list7 = z8 ? (List) f406b.get(c1496e4.f17658a) : (List) f407c.get(c1496e4.f17658a);
                            if (list7 != null) {
                                Iterator it2 = list7.iterator();
                                int i10 = 0;
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    int i11 = i10 + 1;
                                    if (((Number) ((C1496e) it2.next()).f17658a).longValue() == ((Number) c1496e4.f17659b).longValue()) {
                                        list7.remove(i10);
                                        break;
                                    }
                                    i10 = i11;
                                }
                                if (z8) {
                                    if (list7.isEmpty()) {
                                        f406b.remove(c1496e4.f17658a);
                                    } else {
                                        f406b.put(c1496e4.f17658a, list7);
                                    }
                                } else if (list7.isEmpty()) {
                                    f407c.remove(c1496e4.f17658a);
                                } else {
                                    f407c.put(c1496e4.f17658a, list7);
                                }
                            }
                        }
                        return r82;
                    } catch (Throwable th4) {
                        th = th4;
                        cls = cls2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public static final void d() {
        if (O2.a.b(t.class)) {
            return;
        }
        try {
            if (f409e.get()) {
                int a2 = f405a.a();
                int d4 = B.j.d(a2);
                if (d4 == 1) {
                    e.b(2);
                    return;
                }
                if (d4 != 2) {
                    if (d4 == 3 && C0091s.b(EnumC0090q.IapLoggingLib5To7)) {
                        h.b(q2.s.a(), a2);
                        return;
                    }
                    return;
                }
                if (C0091s.b(EnumC0090q.IapLoggingLib2)) {
                    h.b(q2.s.a(), a2);
                } else {
                    e.b(3);
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, t.class);
        }
    }

    public final int a() {
        String string;
        if (O2.a.b(this)) {
            return 0;
        }
        try {
            Context a2 = q2.s.a();
            ApplicationInfo applicationInfo = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128);
            kotlin.jvm.internal.k.e(applicationInfo, "context.packageManager.g…TA_DATA\n                )");
            string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
        } catch (Exception unused) {
        } catch (Throwable th) {
            O2.a.a(th, this);
            return 0;
        }
        if (string == null) {
            return 1;
        }
        List O5 = P7.h.O(string, new String[]{"."}, 3, 2);
        if (string.length() != 0) {
            String concat = "GPBL.".concat(string);
            if (!O2.a.b(t.class)) {
                try {
                    f408d = concat;
                } catch (Throwable th2) {
                    O2.a.a(th2, t.class);
                }
            }
            Integer z8 = P7.o.z((String) O5.get(0));
            if (z8 != null) {
                int intValue = z8.intValue();
                if (intValue == 1) {
                    return 2;
                }
                return intValue < 5 ? 3 : 4;
            }
        }
        return 4;
    }

    public final String b(Bundle bundle, C1200n c1200n, Bundle bundle2, C1200n c1200n2, boolean z8, boolean z9) {
        if (!O2.a.b(this)) {
            try {
                List<C1496e> c3 = z9 ? q.c(z8) : q.b(z8);
                if (c3 != null) {
                    for (C1496e c1496e : c3) {
                        Map map = C1200n.f15702b;
                        Object s5 = u2.i.s((String) c1496e.f17658a, bundle, c1200n);
                        String str = s5 instanceof String ? (String) s5 : null;
                        if (str != null && str.length() != 0) {
                            for (String str2 : (List) c1496e.f17659b) {
                                Map map2 = C1200n.f15702b;
                                Object s9 = u2.i.s(str2, bundle2, c1200n2);
                                String str3 = s9 instanceof String ? (String) s9 : null;
                                if (str3 != null && str3.length() != 0 && str3.equals(str)) {
                                    return z8 ? (String) c1496e.f17658a : str2;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
