package r2;

import J2.B;
import J2.C0094v;
import J2.C0097y;
import J2.N;
import L0.w;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import p7.C1073K;
import q2.C;
import q2.E;
import q2.z;
import s0.C1227b;

/* renamed from: r2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1194h {

    /* renamed from: c, reason: collision with root package name */
    public static ScheduledFuture f15688c;

    /* renamed from: a, reason: collision with root package name */
    public static volatile P6.c f15686a = new P6.c(3);

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f15687b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: d, reason: collision with root package name */
    public static final B2.c f15689d = new B2.c(14);

    public static final z a(C1188b c1188b, C1204r c1204r, boolean z8, w wVar) {
        if (!O2.a.b(AbstractC1194h.class)) {
            try {
                String str = c1188b.f15670a;
                C0094v k2 = C0097y.k(str, false);
                String str2 = z.f15587j;
                z v9 = C1073K.v(null, String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1)), null, null);
                v9.f15597i = true;
                Bundle bundle = v9.f15592d;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString("access_token", c1188b.f15671b);
                synchronized (C1196j.c()) {
                    O2.a.b(C1196j.class);
                }
                String str3 = C1196j.f15690c;
                String p9 = C1073K.p();
                if (p9 != null) {
                    bundle.putString("install_referrer", p9);
                }
                v9.f15592d = bundle;
                int c3 = c1204r.c(v9, q2.s.a(), k2 != null ? k2.f3626a : false, z8);
                if (c3 != 0) {
                    wVar.f4273a += c3;
                    v9.j(new R2.e(c1188b, v9, c1204r, wVar, 2));
                    return v9;
                }
            } catch (Throwable th) {
                O2.a.a(th, AbstractC1194h.class);
                return null;
            }
        }
        return null;
    }

    public static final ArrayList b(P6.c appEventCollection, w wVar) {
        if (O2.a.b(AbstractC1194h.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(appEventCollection, "appEventCollection");
            boolean f9 = q2.s.f(q2.s.a());
            ArrayList arrayList = new ArrayList();
            for (C1188b c1188b : appEventCollection.f()) {
                C1204r b9 = appEventCollection.b(c1188b);
                if (b9 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                z a2 = a(c1188b, b9, f9, wVar);
                if (a2 != null) {
                    arrayList.add(a2);
                    if (t2.c.f16196a) {
                        HashSet hashSet = t2.h.f16215a;
                        N.L(new com.google.android.material.timepicker.e(a2, 15));
                    }
                }
            }
            return arrayList;
        } catch (Throwable th) {
            O2.a.a(th, AbstractC1194h.class);
            return null;
        }
    }

    public static final void c(final int i9) {
        if (O2.a.b(AbstractC1194h.class)) {
            return;
        }
        try {
            h.e.m(i9, "reason");
            f15687b.execute(new Runnable() { // from class: r2.g
                @Override // java.lang.Runnable
                public final void run() {
                    int i10 = i9;
                    if (O2.a.b(AbstractC1194h.class)) {
                        return;
                    }
                    try {
                        h.e.m(i10, "$reason");
                        AbstractC1194h.d(i10);
                    } catch (Throwable th) {
                        O2.a.a(th, AbstractC1194h.class);
                    }
                }
            });
        } catch (Throwable th) {
            O2.a.a(th, AbstractC1194h.class);
        }
    }

    public static final void d(int i9) {
        if (O2.a.b(AbstractC1194h.class)) {
            return;
        }
        try {
            h.e.m(i9, "reason");
            f15686a.a(AbstractC1192f.o());
            try {
                w f9 = f(i9, f15686a);
                if (f9 != null) {
                    Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", f9.f4273a);
                    intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", (EnumC1199m) f9.f4274b);
                    C1227b.a(q2.s.a()).c(intent);
                }
            } catch (Exception e9) {
                Log.w("r2.h", "Caught unexpected exception while flushing app events: ", e9);
            }
        } catch (Throwable th) {
            O2.a.a(th, AbstractC1194h.class);
        }
    }

    public static final void e(C1188b c1188b, z zVar, C c3, C1204r c1204r, w wVar) {
        EnumC1199m enumC1199m;
        if (O2.a.b(AbstractC1194h.class)) {
            return;
        }
        try {
            q2.p pVar = c3.f15445c;
            EnumC1199m enumC1199m2 = EnumC1199m.f15698a;
            EnumC1199m enumC1199m3 = EnumC1199m.f15700c;
            if (pVar == null) {
                enumC1199m = enumC1199m2;
            } else if (pVar.f15555b == -1) {
                enumC1199m = enumC1199m3;
            } else {
                String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{c3.toString(), pVar.toString()}, 2));
                enumC1199m = EnumC1199m.f15699b;
            }
            synchronized (q2.s.f15566b) {
            }
            boolean z8 = pVar != null;
            synchronized (c1204r) {
                if (!O2.a.b(c1204r)) {
                    if (z8) {
                        try {
                            c1204r.f15710c.addAll(c1204r.f15711d);
                        } catch (Throwable th) {
                            O2.a.a(th, c1204r);
                        }
                    }
                    c1204r.f15711d.clear();
                    c1204r.f15712e = 0;
                }
            }
            if (enumC1199m == enumC1199m3) {
                q2.s.c().execute(new Z4.d(28, c1188b, c1204r));
            }
            if (enumC1199m == enumC1199m2 || ((EnumC1199m) wVar.f4274b) == enumC1199m3) {
                return;
            }
            wVar.f4274b = enumC1199m;
        } catch (Throwable th2) {
            O2.a.a(th2, AbstractC1194h.class);
        }
    }

    public static final w f(int i9, P6.c appEventCollection) {
        String str;
        if (!O2.a.b(AbstractC1194h.class)) {
            try {
                h.e.m(i9, "reason");
                kotlin.jvm.internal.k.f(appEventCollection, "appEventCollection");
                w wVar = new w();
                wVar.f4274b = EnumC1199m.f15698a;
                ArrayList b9 = b(appEventCollection, wVar);
                if (!b9.isEmpty()) {
                    i4.e eVar = B.f3472c;
                    E e9 = E.f15452c;
                    Integer valueOf = Integer.valueOf(wVar.f4273a);
                    switch (i9) {
                        case 1:
                            str = "EXPLICIT";
                            break;
                        case 2:
                            str = "TIMER";
                            break;
                        case 3:
                            str = "SESSION_CHANGE";
                            break;
                        case 4:
                            str = "PERSISTED_EVENTS";
                            break;
                        case 5:
                            str = "EVENT_THRESHOLD";
                            break;
                        case 6:
                            str = "EAGER_FLUSHING_EVENT";
                            break;
                        default:
                            throw null;
                    }
                    i4.e.m(e9, "r2.h", "Flushing %d events due to %s.", valueOf, str);
                    Iterator it = b9.iterator();
                    while (it.hasNext()) {
                        ((z) it.next()).c();
                    }
                    return wVar;
                }
            } catch (Throwable th) {
                O2.a.a(th, AbstractC1194h.class);
                return null;
            }
        }
        return null;
    }
}
