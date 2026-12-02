package io.sentry.android.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Looper;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.android.core.performance.TimeSpan;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.LazyEvaluator;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T implements EventProcessor {

    /* renamed from: H, reason: collision with root package name */
    public final Context f9000H;

    /* renamed from: L, reason: collision with root package name */
    public final Q f9001L;

    /* renamed from: M, reason: collision with root package name */
    public final SentryAndroidOptions f9002M;

    /* renamed from: Q, reason: collision with root package name */
    public final Future f9003Q;

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    public T(Context context, Q q6, SentryAndroidOptions sentryAndroidOptions) {
        Future future;
        new LazyEvaluator(new f3.p(27));
        Context applicationContext = context.getApplicationContext();
        this.f9000H = applicationContext != null ? applicationContext : context;
        this.f9001L = q6;
        this.f9002M = sentryAndroidOptions;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new Object());
        try {
            future = newSingleThreadExecutor.submit(new M1.G(this, 9, sentryAndroidOptions));
        } catch (RejectedExecutionException e5) {
            sentryAndroidOptions.getLogger().E(SentryLevel.WARNING, "Device info caching task rejected.", e5);
            future = null;
        }
        this.f9003Q = future;
        newSingleThreadExecutor.shutdown();
    }

    @Override // io.sentry.EventProcessor
    public final SentryReplayEvent a(SentryReplayEvent sentryReplayEvent, Hint hint) {
        boolean f2 = f(sentryReplayEvent, hint);
        if (f2) {
            d(sentryReplayEvent, hint);
        }
        e(sentryReplayEvent, false, f2);
        return sentryReplayEvent;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        boolean f2 = f(sentryTransaction, hint);
        if (f2) {
            d(sentryTransaction, hint);
        }
        e(sentryTransaction, false, f2);
        return sentryTransaction;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        io.sentry.protocol.t tVar;
        List list;
        boolean z3;
        boolean f2 = f(sentryEvent, hint);
        if (f2) {
            d(sentryEvent, hint);
            if (sentryEvent.getThreads() != null) {
                boolean m6 = io.sentry.util.a.m(hint);
                for (io.sentry.protocol.u uVar : sentryEvent.getThreads()) {
                    io.sentry.android.core.internal.util.e.f9264a.getClass();
                    Long l4 = uVar.f10213H;
                    if (l4 != null) {
                        if (io.sentry.android.core.internal.util.e.d(Looper.getMainLooper().getThread()) == l4.longValue()) {
                            z3 = true;
                            if (uVar.f10218Y == null) {
                                uVar.f10218Y = Boolean.valueOf(z3);
                            }
                            if (!m6 && uVar.f10220a0 == null) {
                                uVar.f10220a0 = Boolean.valueOf(z3);
                            }
                        }
                    }
                    z3 = false;
                    if (uVar.f10218Y == null) {
                    }
                    if (!m6) {
                        uVar.f10220a0 = Boolean.valueOf(z3);
                    }
                }
            }
        }
        e(sentryEvent, true, f2);
        List<SentryException> exceptions = sentryEvent.getExceptions();
        if (exceptions != null && exceptions.size() > 1) {
            SentryException sentryException = exceptions.get(exceptions.size() - 1);
            if ("java.lang".equals(sentryException.f10037M) && (tVar = sentryException.f10039X) != null && (list = tVar.f10208H) != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if ("com.android.internal.os.RuntimeInit$MethodAndArgsCaller".equals(((io.sentry.protocol.r) it.next()).f10192Y)) {
                        Collections.reverse(exceptions);
                        break;
                    }
                }
            }
        }
        return sentryEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(SentryBaseEvent sentryBaseEvent, Hint hint) {
        Boolean bool;
        Date date;
        io.sentry.protocol.a e5 = sentryBaseEvent.getContexts().e();
        io.sentry.protocol.a aVar = e5;
        if (e5 == null) {
            aVar = new Object();
        }
        aVar.f10053X = (String) P.f8963c.a(this.f9000H);
        TimeSpan b6 = io.sentry.android.core.performance.g.c().b(this.f9002M);
        V v6 = null;
        if (b6.e()) {
            if (b6.c() == null) {
                date = null;
            } else {
                date = new Date((long) (r1.f9958H / 1000000.0d));
            }
            aVar.f10050L = date;
        }
        if (!io.sentry.util.a.m(hint) && aVar.f10059d0 == null && (bool = J.f8932X.f8936Q) != null) {
            aVar.f10059d0 = Boolean.valueOf(!bool.booleanValue());
        }
        Context context = this.f9000H;
        SentryAndroidOptions sentryAndroidOptions = this.f9002M;
        ILogger logger = sentryAndroidOptions.getLogger();
        Q q6 = this.f9001L;
        PackageInfo e6 = P.e(context, logger, q6);
        if (e6 != null) {
            String g6 = P.g(e6, q6);
            if (sentryBaseEvent.getDist() == null) {
                sentryBaseEvent.setDist(g6);
            }
            Future future = this.f9003Q;
            if (future != null) {
                try {
                    v6 = (V) future.get();
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to retrieve device info", th);
                }
            } else {
                sentryAndroidOptions.getLogger().r(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            P.j(e6, q6, v6, aVar);
        }
        sentryBaseEvent.getContexts().o(aVar);
    }

    public final void e(SentryBaseEvent sentryBaseEvent, boolean z3, boolean z4) {
        String str;
        User user = sentryBaseEvent.getUser();
        if (user == null) {
            user = new User();
            sentryBaseEvent.setUser(user);
        }
        if (user.getId() == null) {
            user.setId(AbstractC1105b0.a(this.f9000H));
        }
        String ipAddress = user.getIpAddress();
        SentryAndroidOptions sentryAndroidOptions = this.f9002M;
        if (ipAddress == null && sentryAndroidOptions.isSendDefaultPii()) {
            user.setIpAddress("{{auto}}");
        }
        io.sentry.protocol.f f2 = sentryBaseEvent.getContexts().f();
        Future future = this.f9003Q;
        if (f2 == null) {
            if (future != null) {
                try {
                    sentryBaseEvent.getContexts().q(((V) future.get()).a(z3, z4));
                } catch (Throwable th) {
                    sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to retrieve device info", th);
                }
            } else {
                sentryAndroidOptions.getLogger().r(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            io.sentry.protocol.l h6 = sentryBaseEvent.getContexts().h();
            if (future != null) {
                try {
                    sentryBaseEvent.getContexts().t(((V) future.get()).f9021g);
                } catch (Throwable th2) {
                    sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to retrieve os system", th2);
                }
            } else {
                sentryAndroidOptions.getLogger().r(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
            }
            if (h6 != null) {
                String str2 = h6.f10139H;
                if (str2 != null && !str2.isEmpty()) {
                    str = "os_" + str2.trim().toLowerCase(Locale.ROOT);
                } else {
                    str = "os_1";
                }
                sentryBaseEvent.getContexts().l(str, h6);
            }
        }
        if (future != null) {
            try {
                G1.p pVar = ((V) future.get()).f9019e;
                if (pVar != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("isSideLoaded", String.valueOf(pVar.f1088b));
                    String str3 = pVar.f1089c;
                    if (str3 != null) {
                        hashMap.put("installerStore", str3);
                    }
                    for (Map.Entry entry : hashMap.entrySet()) {
                        sentryBaseEvent.setTag((String) entry.getKey(), (String) entry.getValue());
                    }
                    return;
                }
                return;
            } catch (Throwable th3) {
                sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Error getting side loaded info.", th3);
                return;
            }
        }
        sentryAndroidOptions.getLogger().r(SentryLevel.ERROR, "Failed to retrieve device info", new Object[0]);
    }

    public final boolean f(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (io.sentry.util.a.u(hint)) {
            return true;
        }
        this.f9002M.getLogger().r(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.getEventId());
        return false;
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 8000L;
    }
}
