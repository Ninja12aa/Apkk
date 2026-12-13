package B2;

import J2.C0091s;
import J2.EnumC0090q;
import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f329a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f330b = new AtomicBoolean(false);

    /* JADX WARN: Removed duplicated region for block: B:28:0x0073 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:10:0x000e, B:14:0x001d, B:16:0x0026, B:17:0x0028, B:24:0x003f, B:25:0x0040, B:26:0x006f, B:28:0x0073, B:31:0x0079, B:33:0x0081, B:38:0x0099, B:45:0x0091, B:46:0x00a8, B:55:0x0047, B:58:0x004d, B:59:0x004f, B:66:0x0069, B:67:0x006a, B:75:0x006e, B:42:0x008d, B:61:0x0050, B:64:0x0062, B:72:0x005d, B:19:0x0029, B:22:0x003b, B:51:0x0036), top: B:9:0x000e, outer: #6, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079 A[Catch: all -> 0x0043, TRY_ENTER, TryCatch #1 {all -> 0x0043, blocks: (B:10:0x000e, B:14:0x001d, B:16:0x0026, B:17:0x0028, B:24:0x003f, B:25:0x0040, B:26:0x006f, B:28:0x0073, B:31:0x0079, B:33:0x0081, B:38:0x0099, B:45:0x0091, B:46:0x00a8, B:55:0x0047, B:58:0x004d, B:59:0x004f, B:66:0x0069, B:67:0x006a, B:75:0x006e, B:42:0x008d, B:61:0x0050, B:64:0x0062, B:72:0x005d, B:19:0x0029, B:22:0x003b, B:51:0x0036), top: B:9:0x000e, outer: #6, inners: #0, #3, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void b(Context context, int i9) {
        boolean z8;
        synchronized (h.class) {
            if (O2.a.b(h.class)) {
                return;
            }
            try {
                h.e.m(i9, "billingClientVersion");
                AtomicBoolean atomicBoolean = f330b;
                if (atomicBoolean.get()) {
                    return;
                }
                kotlin.jvm.internal.r rVar = new kotlin.jvm.internal.r();
                Object obj = null;
                if (i9 == 3) {
                    synchronized (o.l) {
                        try {
                            if (!O2.a.b(o.class)) {
                                try {
                                    obj = o.m;
                                } catch (Throwable th) {
                                    O2.a.a(th, o.class);
                                }
                            }
                            if (obj == null) {
                                obj = s.c(context);
                            }
                        } finally {
                        }
                    }
                    rVar.f13730a = obj;
                    if (rVar.f13730a != null) {
                        atomicBoolean.set(true);
                        return;
                    }
                    if (C0091s.b(EnumC0090q.AndroidIAPSubscriptionAutoLogging)) {
                        C2.f fVar = C2.f.f1065a;
                        if (!O2.a.b(C2.f.class)) {
                            try {
                                z8 = C2.f.f1066b;
                            } catch (Throwable th2) {
                                O2.a.a(th2, C2.f.class);
                            }
                            if (z8 || i9 == 3) {
                                ((i) rVar.f13730a).a(w.INAPP, new f(rVar, i9, 0, context));
                                return;
                            }
                        }
                        z8 = false;
                        if (z8) {
                        }
                        ((i) rVar.f13730a).a(w.INAPP, new f(rVar, i9, 0, context));
                        return;
                    }
                    ((i) rVar.f13730a).a(w.INAPP, new g(i9, 0, context));
                    return;
                }
                if (i9 == 4) {
                    m mVar = p.f358G;
                    synchronized (mVar) {
                        if (!O2.a.b(p.class)) {
                            try {
                                obj = p.f360I;
                            } catch (Throwable th3) {
                                O2.a.a(th3, p.class);
                            }
                        }
                        if (obj == null) {
                            obj = mVar.a(context);
                        }
                    }
                    rVar.f13730a = obj;
                }
                if (rVar.f13730a != null) {
                }
            } catch (Throwable th4) {
                O2.a.a(th4, h.class);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i9, String str) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3;
        ConcurrentHashMap concurrentHashMap4;
        ConcurrentHashMap concurrentHashMap5;
        if (O2.a.b(this)) {
            return;
        }
        try {
            boolean z8 = false;
            if (!O2.a.b(s.class)) {
                try {
                    z8 = !q2.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).contains("APP_HAS_BEEN_LAUNCHED_KEY");
                } catch (Throwable th) {
                    O2.a.a(th, s.class);
                }
            }
            boolean z9 = z8;
            if (z9) {
                s.j();
            }
            if (i9 == 3) {
                s sVar = o.l;
                s.f(s.g(), s.h(), false, str, i9, z9);
                s.f(s.i(), s.h(), true, str, i9, z9);
                s.g().clear();
                s.i().clear();
            } else {
                m mVar = p.f358G;
                ConcurrentHashMap concurrentHashMap6 = null;
                if (!O2.a.b(p.class)) {
                    try {
                        concurrentHashMap = p.f361J;
                    } catch (Throwable th2) {
                        O2.a.a(th2, p.class);
                    }
                    if (!O2.a.b(p.class)) {
                        try {
                            concurrentHashMap2 = p.f363L;
                        } catch (Throwable th3) {
                            O2.a.a(th3, p.class);
                        }
                        s.f(concurrentHashMap, concurrentHashMap2, false, str, i9, z9);
                        if (!O2.a.b(p.class)) {
                            try {
                                concurrentHashMap3 = p.f362K;
                            } catch (Throwable th4) {
                                O2.a.a(th4, p.class);
                            }
                            if (!O2.a.b(p.class)) {
                                try {
                                    concurrentHashMap4 = p.f363L;
                                } catch (Throwable th5) {
                                    O2.a.a(th5, p.class);
                                }
                                s.f(concurrentHashMap3, concurrentHashMap4, true, str, i9, z9);
                                if (!O2.a.b(p.class)) {
                                    try {
                                        concurrentHashMap5 = p.f361J;
                                    } catch (Throwable th6) {
                                        O2.a.a(th6, p.class);
                                    }
                                    concurrentHashMap5.clear();
                                    if (!O2.a.b(p.class)) {
                                        try {
                                            concurrentHashMap6 = p.f362K;
                                        } catch (Throwable th7) {
                                            O2.a.a(th7, p.class);
                                        }
                                    }
                                    concurrentHashMap6.clear();
                                }
                                concurrentHashMap5 = null;
                                concurrentHashMap5.clear();
                                if (!O2.a.b(p.class)) {
                                }
                                concurrentHashMap6.clear();
                            }
                            concurrentHashMap4 = null;
                            s.f(concurrentHashMap3, concurrentHashMap4, true, str, i9, z9);
                            if (!O2.a.b(p.class)) {
                            }
                            concurrentHashMap5 = null;
                            concurrentHashMap5.clear();
                            if (!O2.a.b(p.class)) {
                            }
                            concurrentHashMap6.clear();
                        }
                        concurrentHashMap3 = null;
                        if (!O2.a.b(p.class)) {
                        }
                        concurrentHashMap4 = null;
                        s.f(concurrentHashMap3, concurrentHashMap4, true, str, i9, z9);
                        if (!O2.a.b(p.class)) {
                        }
                        concurrentHashMap5 = null;
                        concurrentHashMap5.clear();
                        if (!O2.a.b(p.class)) {
                        }
                        concurrentHashMap6.clear();
                    }
                    concurrentHashMap2 = null;
                    s.f(concurrentHashMap, concurrentHashMap2, false, str, i9, z9);
                    if (!O2.a.b(p.class)) {
                    }
                    concurrentHashMap3 = null;
                    if (!O2.a.b(p.class)) {
                    }
                    concurrentHashMap4 = null;
                    s.f(concurrentHashMap3, concurrentHashMap4, true, str, i9, z9);
                    if (!O2.a.b(p.class)) {
                    }
                    concurrentHashMap5 = null;
                    concurrentHashMap5.clear();
                    if (!O2.a.b(p.class)) {
                    }
                    concurrentHashMap6.clear();
                }
                concurrentHashMap = null;
                if (!O2.a.b(p.class)) {
                }
                concurrentHashMap2 = null;
                s.f(concurrentHashMap, concurrentHashMap2, false, str, i9, z9);
                if (!O2.a.b(p.class)) {
                }
                concurrentHashMap3 = null;
                if (!O2.a.b(p.class)) {
                }
                concurrentHashMap4 = null;
                s.f(concurrentHashMap3, concurrentHashMap4, true, str, i9, z9);
                if (!O2.a.b(p.class)) {
                }
                concurrentHashMap5 = null;
                concurrentHashMap5.clear();
                if (!O2.a.b(p.class)) {
                }
                concurrentHashMap6.clear();
            }
            if (z9) {
                s.k();
            }
        } catch (Throwable th8) {
            O2.a.a(th8, this);
        }
    }
}
