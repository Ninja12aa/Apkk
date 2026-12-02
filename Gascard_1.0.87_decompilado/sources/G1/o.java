package G1;

import M1.H;
import android.content.Context;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Locale;
import o4.C1501b;
import t1.F;
import t1.J;
import t1.s;
import u1.AbstractC1773h;
import u1.C1776k;
import u1.EnumC1775j;
import u1.EnumC1780o;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f1085a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f1086b = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    public static final void b(Context context, String str, String str2) {
        if (!R1.a.b(o.class)) {
            try {
                G5.i.f("context", context);
                Bundle bundle = new Bundle();
                bundle.putString("fb_mobile_launch_source", "Unclassified");
                C1776k c1776k = new C1776k(str, str2);
                s sVar = s.f12996a;
                if (J.c()) {
                    c1776k.d("fb_mobile_activate_app", bundle);
                }
                String str3 = C1776k.f13454c;
                if (C1501b.l() != EnumC1775j.EXPLICIT_ONLY && !R1.a.b(c1776k)) {
                    try {
                        AbstractC1773h.c(EnumC1780o.EXPLICIT);
                    } catch (Throwable th) {
                        R1.a.a(th, c1776k);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, o.class);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0010, B:7:0x0018, B:8:0x001c, B:11:0x0026, B:12:0x002e, B:14:0x0034, B:17:0x003b, B:20:0x004a, B:21:0x004e, B:37:0x007c, B:38:0x007f, B:40:0x0099, B:42:0x00a1, B:44:0x00ae, B:45:0x00b2, B:47:0x00d1, B:55:0x00e6, B:50:0x00d8, B:26:0x0069, B:28:0x006f), top: B:4:0x0010, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ae A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0010, B:7:0x0018, B:8:0x001c, B:11:0x0026, B:12:0x002e, B:14:0x0034, B:17:0x003b, B:20:0x004a, B:21:0x004e, B:37:0x007c, B:38:0x007f, B:40:0x0099, B:42:0x00a1, B:44:0x00ae, B:45:0x00b2, B:47:0x00d1, B:55:0x00e6, B:50:0x00d8, B:26:0x0069, B:28:0x006f), top: B:4:0x0010, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, n nVar, String str2) {
        long j;
        p pVar;
        Long l4;
        Long l6;
        if (!R1.a.b(o.class) && nVar != null) {
            try {
                Long l7 = (Long) nVar.f1082d;
                long j6 = 0;
                if (l7 == null) {
                    l7 = 0L;
                }
                long longValue = l7.longValue();
                o oVar = f1085a;
                if (longValue < 0) {
                    oVar.c();
                    longValue = 0;
                }
                Long l8 = (Long) nVar.f1080b;
                if (l8 != null && (l6 = (Long) nVar.f1081c) != null) {
                    j = l6.longValue() - l8.longValue();
                    if (j < 0) {
                        oVar.c();
                        j = 0;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("fb_mobile_app_interruptions", nVar.f1079a);
                    Locale locale = Locale.ROOT;
                    int i6 = 0;
                    if (!R1.a.b(o.class)) {
                        int i7 = 0;
                        while (true) {
                            try {
                                long[] jArr = f1086b;
                                if (i7 >= 19 || jArr[i7] >= longValue) {
                                    break;
                                } else {
                                    i7++;
                                }
                            } catch (Throwable th) {
                                R1.a.a(th, o.class);
                            }
                        }
                        i6 = i7;
                    }
                    bundle.putString("fb_mobile_time_between_sessions", String.format(locale, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i6)}, 1)));
                    pVar = (p) nVar.f1084f;
                    if (pVar != null || (r0 = pVar.toString()) == null) {
                        String str3 = "Unclassified";
                    }
                    bundle.putString("fb_mobile_launch_source", str3);
                    l4 = (Long) nVar.f1081c;
                    if (l4 != null) {
                        j6 = l4.longValue();
                    }
                    bundle.putLong("_logTime", j6 / 1000);
                    C1776k c1776k = new C1776k(str, str2);
                    double d6 = j / 1000;
                    s sVar = s.f12996a;
                    if (!J.c() && !R1.a.b(c1776k)) {
                        try {
                            C1776k.f(c1776k, "fb_mobile_deactivate_app", Double.valueOf(d6), bundle, false, d.b());
                            return;
                        } catch (Throwable th2) {
                            R1.a.a(th2, c1776k);
                            return;
                        }
                    }
                }
                j = 0;
                if (j < 0) {
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("fb_mobile_app_interruptions", nVar.f1079a);
                Locale locale2 = Locale.ROOT;
                int i62 = 0;
                if (!R1.a.b(o.class)) {
                }
                bundle2.putString("fb_mobile_time_between_sessions", String.format(locale2, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i62)}, 1)));
                pVar = (p) nVar.f1084f;
                if (pVar != null) {
                }
                String str32 = "Unclassified";
                bundle2.putString("fb_mobile_launch_source", str32);
                l4 = (Long) nVar.f1081c;
                if (l4 != null) {
                }
                bundle2.putLong("_logTime", j6 / 1000);
                C1776k c1776k2 = new C1776k(str, str2);
                double d62 = j / 1000;
                s sVar2 = s.f12996a;
                if (!J.c()) {
                }
            } catch (Throwable th3) {
                R1.a.a(th3, o.class);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i a() {
        i iVar;
        i iVar2 = null;
        if (!R1.a.b(i.class)) {
            try {
                iVar = i.f1069c;
            } catch (Throwable th) {
                R1.a.a(th, i.class);
            }
            if (iVar != null) {
                synchronized (this) {
                    if (!s.f13009o.get()) {
                        return null;
                    }
                    if (!R1.a.b(i.class)) {
                        try {
                            iVar2 = i.f1069c;
                        } catch (Throwable th2) {
                            R1.a.a(th2, i.class);
                        }
                    }
                    if (iVar2 == null) {
                        iVar2 = new i();
                        if (!R1.a.b(i.class)) {
                            try {
                                i.f1069c = iVar2;
                            } catch (Throwable th3) {
                                R1.a.a(th3, i.class);
                            }
                        }
                    }
                    return iVar2;
                }
            }
            return iVar;
        }
        iVar = null;
        if (iVar != null) {
        }
    }

    public void c() {
        if (R1.a.b(this)) {
            return;
        }
        try {
            C1501b c1501b = H.f1999d;
            C1501b.s(F.APP_EVENTS, "G1.o", "Clock skew detected");
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
