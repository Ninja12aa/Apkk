package D2;

import J2.B;
import android.content.Context;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Locale;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import p7.C1073K;
import q2.E;
import q2.I;
import q2.s;
import r2.AbstractC1194h;
import r2.C1196j;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f1420a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f1421b = {300000, 900000, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    public static final void b(Context context, String str, String str2) {
        if (O2.a.b(o.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(context, "context");
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", "Unclassified");
            C1196j c1196j = new C1196j(str, str2);
            s sVar = s.f15565a;
            if (I.c()) {
                c1196j.d("fb_mobile_activate_app", bundle);
            }
            String str3 = C1196j.f15690c;
            if (C1073K.o() == 2 || O2.a.b(c1196j)) {
                return;
            }
            try {
                AbstractC1194h.c(1);
            } catch (Throwable th) {
                O2.a.a(th, c1196j);
            }
        } catch (Throwable th2) {
            O2.a.a(th2, o.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b A[Catch: all -> 0x002c, TryCatch #2 {all -> 0x002c, blocks: (B:5:0x0011, B:7:0x0019, B:8:0x001d, B:11:0x0027, B:12:0x002f, B:14:0x0035, B:17:0x003c, B:20:0x004b, B:21:0x004f, B:37:0x007e, B:38:0x0081, B:40:0x009a, B:42:0x00a2, B:44:0x00af, B:45:0x00b6, B:47:0x00d5, B:55:0x00ea, B:50:0x00dc, B:26:0x006a, B:28:0x0070), top: B:4:0x0011, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af A[Catch: all -> 0x002c, TryCatch #2 {all -> 0x002c, blocks: (B:5:0x0011, B:7:0x0019, B:8:0x001d, B:11:0x0027, B:12:0x002f, B:14:0x0035, B:17:0x003c, B:20:0x004b, B:21:0x004f, B:37:0x007e, B:38:0x0081, B:40:0x009a, B:42:0x00a2, B:44:0x00af, B:45:0x00b6, B:47:0x00d5, B:55:0x00ea, B:50:0x00dc, B:26:0x006a, B:28:0x0070), top: B:4:0x0011, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, n nVar, String str2) {
        long j9;
        p pVar;
        Long l;
        if (O2.a.b(o.class) || nVar == null) {
            return;
        }
        try {
            Long l8 = (Long) nVar.f1417d;
            if (l8 == null) {
                l8 = 0L;
            }
            long longValue = l8.longValue();
            o oVar = f1420a;
            if (longValue < 0) {
                oVar.c();
                longValue = 0;
            }
            Long l9 = (Long) nVar.f1415b;
            if (l9 != null && (l = (Long) nVar.f1416c) != null) {
                j9 = l.longValue() - l9.longValue();
                if (j9 < 0) {
                    oVar.c();
                    j9 = 0;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("fb_mobile_app_interruptions", nVar.f1414a);
                Locale locale = Locale.ROOT;
                int i9 = 0;
                if (!O2.a.b(o.class)) {
                    int i10 = 0;
                    while (true) {
                        try {
                            long[] jArr = f1421b;
                            if (i10 >= 19 || jArr[i10] >= longValue) {
                                break;
                            } else {
                                i10++;
                            }
                        } catch (Throwable th) {
                            O2.a.a(th, o.class);
                        }
                    }
                    i9 = i10;
                }
                bundle.putString("fb_mobile_time_between_sessions", String.format(locale, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i9)}, 1)));
                pVar = (p) nVar.f1419f;
                if (pVar != null || (r0 = pVar.toString()) == null) {
                    String str3 = "Unclassified";
                }
                bundle.putString("fb_mobile_launch_source", str3);
                Long l10 = (Long) nVar.f1416c;
                bundle.putLong("_logTime", (l10 == null ? l10.longValue() : 0L) / PipesIterator.DEFAULT_QUEUE_SIZE);
                C1196j c1196j = new C1196j(str, str2);
                double d4 = j9 / 1000;
                s sVar = s.f15565a;
                if (I.c() || O2.a.b(c1196j)) {
                }
                try {
                    C1196j.f(c1196j, "fb_mobile_deactivate_app", Double.valueOf(d4), bundle, false, d.b());
                    return;
                } catch (Throwable th2) {
                    O2.a.a(th2, c1196j);
                    return;
                }
            }
            j9 = 0;
            if (j9 < 0) {
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("fb_mobile_app_interruptions", nVar.f1414a);
            Locale locale2 = Locale.ROOT;
            int i92 = 0;
            if (!O2.a.b(o.class)) {
            }
            bundle2.putString("fb_mobile_time_between_sessions", String.format(locale2, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i92)}, 1)));
            pVar = (p) nVar.f1419f;
            if (pVar != null) {
            }
            String str32 = "Unclassified";
            bundle2.putString("fb_mobile_launch_source", str32);
            Long l102 = (Long) nVar.f1416c;
            bundle2.putLong("_logTime", (l102 == null ? l102.longValue() : 0L) / PipesIterator.DEFAULT_QUEUE_SIZE);
            C1196j c1196j2 = new C1196j(str, str2);
            double d42 = j9 / 1000;
            s sVar2 = s.f15565a;
            if (I.c()) {
            }
        } catch (Throwable th3) {
            O2.a.a(th3, o.class);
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
        if (!O2.a.b(i.class)) {
            try {
                iVar = i.f1404c;
            } catch (Throwable th) {
                O2.a.a(th, i.class);
            }
            if (iVar == null) {
                return iVar;
            }
            synchronized (this) {
                if (!s.f15577o.get()) {
                    return null;
                }
                if (!O2.a.b(i.class)) {
                    try {
                        iVar2 = i.f1404c;
                    } catch (Throwable th2) {
                        O2.a.a(th2, i.class);
                    }
                }
                if (iVar2 == null) {
                    iVar2 = new i();
                    if (!O2.a.b(i.class)) {
                        try {
                            i.f1404c = iVar2;
                        } catch (Throwable th3) {
                            O2.a.a(th3, i.class);
                        }
                    }
                }
                return iVar2;
            }
        }
        iVar = null;
        if (iVar == null) {
        }
    }

    public void c() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            i4.e eVar = B.f3472c;
            i4.e.l(E.f15452c, "D2.o", "Clock skew detected");
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
