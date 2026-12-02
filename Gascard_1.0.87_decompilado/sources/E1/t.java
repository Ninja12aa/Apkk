package E1;

import M1.A;
import M1.C0150w;
import M1.D;
import M1.EnumC0147t;
import O2.AbstractC0233h8;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.google.android.libraries.barhopper.RecognitionOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import s5.C1678f;
import u1.C1783r;
import u1.EnumC1784s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t {

    /* renamed from: d, reason: collision with root package name */
    public static String f885d;

    /* renamed from: a, reason: collision with root package name */
    public static final t f882a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f883b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f884c = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicBoolean f886e = new AtomicBoolean(false);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012c A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:33:0x00cf, B:35:0x00d6, B:38:0x00e4, B:45:0x00f4, B:49:0x0103, B:52:0x011e, B:56:0x012c, B:64:0x011a, B:65:0x00db, B:68:0x00eb, B:80:0x014f, B:81:0x0154, B:84:0x0164, B:86:0x016b, B:87:0x0173, B:90:0x018c, B:92:0x0194, B:93:0x019c, B:95:0x01a4, B:97:0x01e3, B:101:0x01ba, B:103:0x01c2, B:104:0x01ca, B:106:0x01d2, B:116:0x01e9, B:117:0x01ef, B:119:0x01f5, B:121:0x01fd, B:124:0x0215, B:125:0x021a, B:127:0x0220, B:131:0x023c, B:144:0x0244, B:150:0x024a, B:147:0x0252, B:134:0x025a, B:141:0x0260, B:137:0x0268, B:156:0x0208, B:61:0x0114), top: B:32:0x00cf, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r21v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized Bundle c(List list, long j, boolean z3, List list2) {
        Bundle bundle;
        List list3;
        List<C1678f> list4;
        Bundle bundle2;
        ?? r22;
        Long l4;
        boolean z4;
        ?? r02;
        Object obj;
        long j6;
        Object b6;
        synchronized (t.class) {
            Bundle bundle3 = null;
            bundle3 = null;
            if (R1.a.b(t.class)) {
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
                ?? r7 = 0;
                int i6 = 0;
                while (i6 < size) {
                    a aVar = (a) list.get(i6);
                    C1678f c1678f = (C1678f) list2.get(i6);
                    Bundle bundle4 = (Bundle) c1678f.f12839H;
                    C1783r c1783r = (C1783r) c1678f.f12840L;
                    int i7 = i6;
                    a aVar2 = new a(aVar.f787a, new BigDecimal(String.valueOf(aVar.f788b)).setScale(2, RoundingMode.HALF_UP).doubleValue(), aVar.f789c);
                    if (z3) {
                        list4 = (List) f883b.get(aVar2);
                    } else {
                        list4 = (List) f884c.get(aVar2);
                    }
                    long j7 = 0;
                    if (list4 == null || list4.isEmpty()) {
                        bundle2 = bundle3;
                        Bundle bundle5 = bundle2;
                        r22 = bundle5;
                        l4 = r22;
                        z4 = false;
                        r02 = bundle5;
                    } else {
                        Object obj2 = bundle3;
                        Object obj3 = obj2;
                        ?? r21 = obj3;
                        z4 = false;
                        Object obj4 = obj2;
                        Bundle bundle6 = bundle3;
                        for (C1678f c1678f2 : list4) {
                            long longValue = ((Number) c1678f2.f12839H).longValue();
                            C1678f c1678f3 = (C1678f) c1678f2.f12840L;
                            Bundle bundle7 = (Bundle) c1678f3.f12839H;
                            C1783r c1783r2 = (C1783r) c1678f3.f12840L;
                            long abs = Math.abs(j - longValue);
                            List list5 = p.f870a;
                            A b7 = D.b(t1.s.b());
                            if (b7 != null) {
                                bundle = bundle6;
                                try {
                                    obj = b7.f1987x;
                                } catch (Throwable th) {
                                    th = th;
                                    R1.a.a(th, t.class);
                                    return bundle;
                                }
                            } else {
                                bundle = bundle6;
                                obj = bundle6;
                            }
                            if (obj != null) {
                                Long l6 = b7.f1987x;
                                if (l6 != null && l6.longValue() == 0) {
                                }
                                j6 = b7.f1987x.longValue();
                                if (abs <= j6) {
                                    if (r21 != 0 && longValue >= r21.longValue()) {
                                    }
                                    t tVar = f882a;
                                    boolean z6 = !z3;
                                    if (!R1.a.b(t.class)) {
                                        try {
                                            obj4 = tVar.b(bundle4, c1783r, bundle7, c1783r2, z6, false);
                                        } catch (Throwable th2) {
                                            R1.a.a(th2, t.class);
                                        }
                                        b6 = f882a.b(bundle4, c1783r, bundle7, c1783r2, z6, true);
                                        if (b6 != null) {
                                            obj3 = b6;
                                        }
                                        if (obj4 == null) {
                                            r21 = Long.valueOf(longValue);
                                            arrayList.add(new C1678f(aVar2, Long.valueOf(longValue)));
                                            z4 = true;
                                        }
                                    }
                                    obj4 = bundle;
                                    b6 = f882a.b(bundle4, c1783r, bundle7, c1783r2, z6, true);
                                    if (b6 != null) {
                                    }
                                    if (obj4 == null) {
                                    }
                                }
                                bundle6 = bundle;
                                obj4 = obj4;
                                r21 = r21;
                            }
                            j6 = p.f872c;
                            if (abs <= j6) {
                            }
                            bundle6 = bundle;
                            obj4 = obj4;
                            r21 = r21;
                        }
                        bundle2 = bundle6;
                        r22 = obj3;
                        r02 = obj4;
                        l4 = r21;
                    }
                    if (r22 != null) {
                        if (r7 == 0) {
                            r7 = new Bundle();
                        }
                        r7.putString("fb_iap_test_dedup_result", "1");
                        r7.putString("fb_iap_test_dedup_key_used", r22);
                    }
                    if (z4) {
                        if (r7 == 0) {
                            r7 = new Bundle();
                        }
                        if (l4 != null) {
                            j7 = l4.longValue() / 1000;
                        }
                        r7.putString("fb_iap_non_deduped_event_time", String.valueOf(j7));
                        r7.putString("fb_iap_actual_dedup_result", "1");
                        r7.putString("fb_iap_actual_dedup_key_used", r02);
                    }
                    if (z3 && !z4) {
                        ConcurrentHashMap concurrentHashMap = f884c;
                        if (concurrentHashMap.get(aVar2) == null) {
                            concurrentHashMap.put(aVar2, new ArrayList());
                        }
                        List list6 = (List) concurrentHashMap.get(aVar2);
                        if (list6 != null) {
                            list6.add(new C1678f(Long.valueOf(j), new C1678f(bundle4, c1783r)));
                        }
                    } else if (!z3 && !z4) {
                        ConcurrentHashMap concurrentHashMap2 = f883b;
                        if (concurrentHashMap2.get(aVar2) == null) {
                            concurrentHashMap2.put(aVar2, new ArrayList());
                        }
                        List list7 = (List) concurrentHashMap2.get(aVar2);
                        if (list7 != null) {
                            list7.add(new C1678f(Long.valueOf(j), new C1678f(bundle4, c1783r)));
                        }
                    }
                    i6 = i7 + 1;
                    bundle3 = bundle2;
                    r7 = r7;
                }
                bundle = bundle3;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1678f c1678f4 = (C1678f) it.next();
                    if (z3) {
                        list3 = (List) f883b.get(c1678f4.f12839H);
                    } else {
                        list3 = (List) f884c.get(c1678f4.f12839H);
                    }
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        int i8 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            int i9 = i8 + 1;
                            if (((Number) ((C1678f) it2.next()).f12839H).longValue() == ((Number) c1678f4.f12840L).longValue()) {
                                list3.remove(i8);
                                break;
                            }
                            i8 = i9;
                        }
                        if (z3) {
                            if (list3.isEmpty()) {
                                f883b.remove(c1678f4.f12839H);
                            } else {
                                f883b.put(c1678f4.f12839H, list3);
                            }
                        } else if (list3.isEmpty()) {
                            f884c.remove(c1678f4.f12839H);
                        } else {
                            f884c.put(c1678f4.f12839H, list3);
                        }
                    }
                }
                return r7;
            } catch (Throwable th3) {
                th = th3;
                bundle = bundle3;
            }
        }
    }

    public static final void d() {
        if (!R1.a.b(t.class)) {
            try {
                if (f886e.get()) {
                    v a6 = f882a.a();
                    int i6 = s.f881a[a6.ordinal()];
                    if (i6 != 2) {
                        if (i6 != 3) {
                            if (i6 == 4 && C0150w.b(EnumC0147t.IapLoggingLib5To7)) {
                                g.b(t1.s.a(), a6);
                                return;
                            }
                            return;
                        }
                        if (C0150w.b(EnumC0147t.IapLoggingLib2)) {
                            g.b(t1.s.a(), a6);
                            return;
                        } else {
                            e.b(v.V2_V4);
                            return;
                        }
                    }
                    e.b(v.V1);
                }
            } catch (Throwable th) {
                R1.a.a(th, t.class);
            }
        }
    }

    public final v a() {
        try {
            if (R1.a.b(this)) {
                return null;
            }
            try {
                Context a6 = t1.s.a();
                ApplicationInfo applicationInfo = a6.getPackageManager().getApplicationInfo(a6.getPackageName(), RecognitionOptions.ITF);
                G5.i.e("context.packageManager.g…TA_DATA\n                )", applicationInfo);
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string == null) {
                    return v.NONE;
                }
                List q6 = O5.h.q(string, new String[]{"."}, 3, 2);
                if (string.length() == 0) {
                    return v.V5_V7;
                }
                String concat = "GPBL.".concat(string);
                if (!R1.a.b(t.class)) {
                    try {
                        f885d = concat;
                    } catch (Throwable th) {
                        R1.a.a(th, t.class);
                    }
                }
                Integer b6 = O5.o.b((String) q6.get(0));
                if (b6 != null) {
                    int intValue = b6.intValue();
                    if (intValue == 1) {
                        return v.V1;
                    }
                    if (intValue < 5) {
                        return v.V2_V4;
                    }
                    return v.V5_V7;
                }
                return v.V5_V7;
            } catch (Exception unused) {
                return v.V5_V7;
            }
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return null;
        }
    }

    public final String b(Bundle bundle, C1783r c1783r, Bundle bundle2, C1783r c1783r2, boolean z3, boolean z4) {
        List<C1678f> b6;
        String str;
        String str2;
        if (!R1.a.b(this)) {
            try {
                if (z4) {
                    b6 = p.c(z3);
                } else {
                    b6 = p.b(z3);
                }
                if (b6 != null) {
                    for (C1678f c1678f : b6) {
                        Map map = C1783r.f13464b;
                        Object c6 = AbstractC0233h8.c(EnumC1784s.IAPParameters, (String) c1678f.f12839H, bundle, c1783r);
                        if (c6 instanceof String) {
                            str = (String) c6;
                        } else {
                            str = null;
                        }
                        if (str != null && str.length() != 0) {
                            for (String str3 : (List) c1678f.f12840L) {
                                Map map2 = C1783r.f13464b;
                                Object c7 = AbstractC0233h8.c(EnumC1784s.IAPParameters, str3, bundle2, c1783r2);
                                if (c7 instanceof String) {
                                    str2 = (String) c7;
                                } else {
                                    str2 = null;
                                }
                                if (str2 != null && str2.length() != 0 && str2.equals(str)) {
                                    if (z3) {
                                        return (String) c1678f.f12839H;
                                    }
                                    return str3;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
