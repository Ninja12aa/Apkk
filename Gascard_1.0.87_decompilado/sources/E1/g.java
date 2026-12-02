package E1;

import B0.RunnableC0042e;
import M1.C0150w;
import M1.EnumC0147t;
import android.content.Context;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f802a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f803b = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #1 {all -> 0x0041, blocks: (B:10:0x000d, B:14:0x0017, B:16:0x0021, B:17:0x0023, B:24:0x003d, B:25:0x003e, B:26:0x006c, B:28:0x0071, B:31:0x0076, B:33:0x007f, B:37:0x0095, B:39:0x0099, B:46:0x008f, B:47:0x00a8, B:55:0x0045, B:56:0x0046, B:58:0x004a, B:59:0x004c, B:66:0x0066, B:67:0x0067, B:75:0x006b, B:61:0x004d, B:72:0x005a, B:64:0x005f, B:19:0x0024, B:52:0x0031, B:22:0x0036, B:43:0x008b), top: B:9:0x000d, outer: #6, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076 A[Catch: all -> 0x0041, TRY_ENTER, TryCatch #1 {all -> 0x0041, blocks: (B:10:0x000d, B:14:0x0017, B:16:0x0021, B:17:0x0023, B:24:0x003d, B:25:0x003e, B:26:0x006c, B:28:0x0071, B:31:0x0076, B:33:0x007f, B:37:0x0095, B:39:0x0099, B:46:0x008f, B:47:0x00a8, B:55:0x0045, B:56:0x0046, B:58:0x004a, B:59:0x004c, B:66:0x0066, B:67:0x0067, B:75:0x006b, B:61:0x004d, B:72:0x005a, B:64:0x005f, B:19:0x0024, B:52:0x0031, B:22:0x0036, B:43:0x008b), top: B:9:0x000d, outer: #6, inners: #2, #4, #5 }] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void b(Context context, v vVar) {
        boolean z3;
        synchronized (g.class) {
            if (R1.a.b(g.class)) {
                return;
            }
            try {
                AtomicBoolean atomicBoolean = f803b;
                if (atomicBoolean.get()) {
                    return;
                }
                ?? obj = new Object();
                Object obj2 = null;
                if (vVar == v.V2_V4) {
                    synchronized (n.f817l) {
                        if (!R1.a.b(n.class)) {
                            try {
                                obj2 = n.f818m;
                            } catch (Throwable th) {
                                R1.a.a(th, n.class);
                            }
                        }
                        if (obj2 == null) {
                            obj2 = r.c(context);
                        }
                    }
                    obj.f11428H = obj2;
                    if (obj.f11428H != null) {
                        atomicBoolean.set(true);
                        return;
                    }
                    if (C0150w.b(EnumC0147t.AndroidIAPSubscriptionAutoLogging)) {
                        F1.f fVar = F1.f.f957a;
                        if (!R1.a.b(F1.f.class)) {
                            try {
                                z3 = F1.f.f958b;
                            } catch (Throwable th2) {
                                R1.a.a(th2, F1.f.class);
                            }
                            if (z3 || vVar == v.V2_V4) {
                                ((h) obj.f11428H).a(w.INAPP, new RunnableC0042e((Object) obj, vVar, context, 1));
                                return;
                            }
                        }
                        z3 = false;
                        if (z3) {
                        }
                        ((h) obj.f11428H).a(w.INAPP, new RunnableC0042e((Object) obj, vVar, context, 1));
                        return;
                    }
                    ((h) obj.f11428H).a(w.INAPP, new f(vVar, context, 0));
                    return;
                }
                if (vVar == v.V5_V7) {
                    l lVar = o.f833G;
                    synchronized (lVar) {
                        if (!R1.a.b(o.class)) {
                            try {
                                obj2 = o.f835I;
                            } catch (Throwable th3) {
                                R1.a.a(th3, o.class);
                            }
                        }
                        if (obj2 == null) {
                            obj2 = lVar.a(context);
                        }
                    }
                    obj.f11428H = obj2;
                }
                if (obj.f11428H != null) {
                }
            } catch (Throwable th4) {
                R1.a.a(th4, g.class);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(v vVar, String str) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        ConcurrentHashMap concurrentHashMap4;
        ConcurrentHashMap concurrentHashMap5;
        if (!R1.a.b(this)) {
            try {
                boolean z3 = false;
                if (!R1.a.b(r.class)) {
                    try {
                        z3 = !t1.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).contains("APP_HAS_BEEN_LAUNCHED_KEY");
                    } catch (Throwable th) {
                        R1.a.a(th, r.class);
                    }
                }
                boolean z4 = z3;
                if (z4) {
                    r.j();
                }
                if (vVar == v.V2_V4) {
                    r rVar = n.f817l;
                    r.f(r.g(), r.h(), false, str, vVar, z4);
                    r.f(r.i(), r.h(), true, str, vVar, z4);
                    r.g().clear();
                    r.i().clear();
                } else {
                    l lVar = o.f833G;
                    ConcurrentHashMap concurrentHashMap6 = null;
                    if (!R1.a.b(o.class)) {
                        try {
                            concurrentHashMap = o.f836J;
                        } catch (Throwable th2) {
                            R1.a.a(th2, o.class);
                        }
                        if (!R1.a.b(o.class)) {
                            try {
                                concurrentHashMap2 = o.f838L;
                            } catch (Throwable th3) {
                                R1.a.a(th3, o.class);
                            }
                            r.f(concurrentHashMap, concurrentHashMap2, false, str, vVar, z4);
                            if (!R1.a.b(o.class)) {
                                try {
                                    concurrentHashMap3 = o.f837K;
                                } catch (Throwable th4) {
                                    R1.a.a(th4, o.class);
                                }
                                if (!R1.a.b(o.class)) {
                                    try {
                                        concurrentHashMap4 = o.f838L;
                                    } catch (Throwable th5) {
                                        R1.a.a(th5, o.class);
                                    }
                                    r.f(concurrentHashMap3, concurrentHashMap4, true, str, vVar, z4);
                                    if (!R1.a.b(o.class)) {
                                        try {
                                            concurrentHashMap5 = o.f836J;
                                        } catch (Throwable th6) {
                                            R1.a.a(th6, o.class);
                                        }
                                        concurrentHashMap5.clear();
                                        if (!R1.a.b(o.class)) {
                                            try {
                                                concurrentHashMap6 = o.f837K;
                                            } catch (Throwable th7) {
                                                R1.a.a(th7, o.class);
                                            }
                                        }
                                        concurrentHashMap6.clear();
                                    }
                                    concurrentHashMap5 = null;
                                    concurrentHashMap5.clear();
                                    if (!R1.a.b(o.class)) {
                                    }
                                    concurrentHashMap6.clear();
                                }
                                concurrentHashMap4 = null;
                                r.f(concurrentHashMap3, concurrentHashMap4, true, str, vVar, z4);
                                if (!R1.a.b(o.class)) {
                                }
                                concurrentHashMap5 = null;
                                concurrentHashMap5.clear();
                                if (!R1.a.b(o.class)) {
                                }
                                concurrentHashMap6.clear();
                            }
                            concurrentHashMap3 = null;
                            if (!R1.a.b(o.class)) {
                            }
                            concurrentHashMap4 = null;
                            r.f(concurrentHashMap3, concurrentHashMap4, true, str, vVar, z4);
                            if (!R1.a.b(o.class)) {
                            }
                            concurrentHashMap5 = null;
                            concurrentHashMap5.clear();
                            if (!R1.a.b(o.class)) {
                            }
                            concurrentHashMap6.clear();
                        }
                        concurrentHashMap2 = null;
                        r.f(concurrentHashMap, concurrentHashMap2, false, str, vVar, z4);
                        if (!R1.a.b(o.class)) {
                        }
                        concurrentHashMap3 = null;
                        if (!R1.a.b(o.class)) {
                        }
                        concurrentHashMap4 = null;
                        r.f(concurrentHashMap3, concurrentHashMap4, true, str, vVar, z4);
                        if (!R1.a.b(o.class)) {
                        }
                        concurrentHashMap5 = null;
                        concurrentHashMap5.clear();
                        if (!R1.a.b(o.class)) {
                        }
                        concurrentHashMap6.clear();
                    }
                    concurrentHashMap = null;
                    if (!R1.a.b(o.class)) {
                    }
                    concurrentHashMap2 = null;
                    r.f(concurrentHashMap, concurrentHashMap2, false, str, vVar, z4);
                    if (!R1.a.b(o.class)) {
                    }
                    concurrentHashMap3 = null;
                    if (!R1.a.b(o.class)) {
                    }
                    concurrentHashMap4 = null;
                    r.f(concurrentHashMap3, concurrentHashMap4, true, str, vVar, z4);
                    if (!R1.a.b(o.class)) {
                    }
                    concurrentHashMap5 = null;
                    concurrentHashMap5.clear();
                    if (!R1.a.b(o.class)) {
                    }
                    concurrentHashMap6.clear();
                }
                if (z4) {
                    r.k();
                }
            } catch (Throwable th8) {
                R1.a.a(th8, this);
            }
        }
    }
}
