package u1;

import M1.A;
import M1.D;
import M1.H;
import U1.C0617g;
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
import n4.C1488c;
import o4.C1501b;
import t1.C1693A;
import t1.F;
import u.RunnableC1758s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1773h {

    /* renamed from: c, reason: collision with root package name */
    public static ScheduledFuture f13452c;

    /* renamed from: a, reason: collision with root package name */
    public static volatile C1488c f13450a = new C1488c();

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f13451b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: d, reason: collision with root package name */
    public static final E1.c f13453d = new E1.c(15);

    public static final C1693A a(C1767b c1767b, C1788w c1788w, boolean z3, D3.b bVar) {
        if (!R1.a.b(AbstractC1773h.class)) {
            try {
                String str = c1767b.f13433H;
                boolean z4 = false;
                A k6 = D.k(str, false);
                String str2 = C1693A.j;
                C1693A w6 = C1501b.w(null, String.format("%s/activities", Arrays.copyOf(new Object[]{str}, 1)), null, null);
                w6.f12884i = true;
                Bundle bundle = w6.f12879d;
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putString("access_token", c1767b.f13434L);
                synchronized (C1776k.c()) {
                    R1.a.b(C1776k.class);
                }
                String str3 = C1776k.f13454c;
                String m6 = C1501b.m();
                if (m6 != null) {
                    bundle.putString("install_referrer", m6);
                }
                w6.f12879d = bundle;
                if (k6 != null) {
                    z4 = k6.f1965a;
                }
                int c6 = c1788w.c(w6, t1.s.a(), z4, z3);
                if (c6 != 0) {
                    bVar.f747a += c6;
                    w6.j(new C0617g(c1767b, w6, c1788w, bVar, 2));
                    return w6;
                }
            } catch (Throwable th) {
                R1.a.a(th, AbstractC1773h.class);
                return null;
            }
        }
        return null;
    }

    public static final ArrayList b(C1488c c1488c, D3.b bVar) {
        if (R1.a.b(AbstractC1773h.class)) {
            return null;
        }
        try {
            G5.i.f("appEventCollection", c1488c);
            boolean f2 = t1.s.f(t1.s.a());
            ArrayList arrayList = new ArrayList();
            for (C1767b c1767b : c1488c.e()) {
                C1788w b6 = c1488c.b(c1767b);
                if (b6 != null) {
                    C1693A a6 = a(c1767b, b6, f2, bVar);
                    if (a6 != null) {
                        arrayList.add(a6);
                        if (w1.f.f13924a) {
                            HashSet hashSet = w1.q.f13939a;
                            try {
                                t1.s.c().execute(new RunnableC1772g(3, a6));
                            } catch (Exception unused) {
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
            }
            return arrayList;
        } catch (Throwable th) {
            R1.a.a(th, AbstractC1773h.class);
            return null;
        }
    }

    public static final void c(EnumC1780o enumC1780o) {
        if (R1.a.b(AbstractC1773h.class)) {
            return;
        }
        try {
            G5.i.f("reason", enumC1780o);
            f13451b.execute(new RunnableC1772g(0, enumC1780o));
        } catch (Throwable th) {
            R1.a.a(th, AbstractC1773h.class);
        }
    }

    public static final void d(EnumC1780o enumC1780o) {
        if (!R1.a.b(AbstractC1773h.class)) {
            try {
                G5.i.f("reason", enumC1780o);
                f13450a.a(AbstractC1771f.a());
                try {
                    D3.b f2 = f(enumC1780o, f13450a);
                    if (f2 != null) {
                        Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                        intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", f2.f747a);
                        intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", (EnumC1781p) f2.f748b);
                        G0.c.a(t1.s.a()).c(intent);
                    }
                } catch (Exception e5) {
                    Log.w("u1.h", "Caught unexpected exception while flushing app events: ", e5);
                }
            } catch (Throwable th) {
                R1.a.a(th, AbstractC1773h.class);
            }
        }
    }

    public static final void e(C1767b c1767b, C1693A c1693a, t1.D d6, C1788w c1788w, D3.b bVar) {
        EnumC1781p enumC1781p;
        boolean z3;
        if (!R1.a.b(AbstractC1773h.class)) {
            try {
                t1.r rVar = d6.f12895c;
                EnumC1781p enumC1781p2 = EnumC1781p.SUCCESS;
                if (rVar != null) {
                    if (rVar.f12988L == -1) {
                        enumC1781p = EnumC1781p.NO_CONNECTIVITY;
                    } else {
                        String.format("Failed:\n  Response: %s\n  Error %s", Arrays.copyOf(new Object[]{d6.toString(), rVar.toString()}, 2));
                        enumC1781p = EnumC1781p.SERVER_ERROR;
                    }
                } else {
                    enumC1781p = enumC1781p2;
                }
                t1.s.h(F.APP_EVENTS);
                if (rVar != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                synchronized (c1788w) {
                    if (!R1.a.b(c1788w)) {
                        if (z3) {
                            try {
                                c1788w.f13470c.addAll(c1788w.f13471d);
                            } catch (Throwable th) {
                                R1.a.a(th, c1788w);
                            }
                        }
                        c1788w.f13471d.clear();
                        c1788w.f13472e = 0;
                    }
                }
                EnumC1781p enumC1781p3 = EnumC1781p.NO_CONNECTIVITY;
                if (enumC1781p == enumC1781p3) {
                    t1.s.c().execute(new RunnableC1758s(c1767b, 4, c1788w));
                }
                if (enumC1781p != enumC1781p2 && ((EnumC1781p) bVar.f748b) != enumC1781p3) {
                    G5.i.f("<set-?>", enumC1781p);
                    bVar.f748b = enumC1781p;
                }
            } catch (Throwable th2) {
                R1.a.a(th2, AbstractC1773h.class);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, D3.b] */
    public static final D3.b f(EnumC1780o enumC1780o, C1488c c1488c) {
        if (!R1.a.b(AbstractC1773h.class)) {
            try {
                G5.i.f("reason", enumC1780o);
                G5.i.f("appEventCollection", c1488c);
                ?? obj = new Object();
                obj.f748b = EnumC1781p.SUCCESS;
                ArrayList b6 = b(c1488c, obj);
                if (!b6.isEmpty()) {
                    C1501b c1501b = H.f1999d;
                    C1501b.t(F.APP_EVENTS, "u1.h", "Flushing %d events due to %s.", Integer.valueOf(obj.f747a), enumC1780o.toString());
                    Iterator it = b6.iterator();
                    while (it.hasNext()) {
                        ((C1693A) it.next()).c();
                    }
                    return obj;
                }
            } catch (Throwable th) {
                R1.a.a(th, AbstractC1773h.class);
                return null;
            }
        }
        return null;
    }
}
