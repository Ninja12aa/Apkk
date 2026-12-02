package io.sentry;

import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryTransaction;
import io.sentry.protocol.User;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class V implements EventProcessor, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final SentryOptions f8778H;

    /* renamed from: L, reason: collision with root package name */
    public final io.flutter.plugin.editing.a f8779L;

    /* renamed from: M, reason: collision with root package name */
    public final io.flutter.plugins.googlemaps.r f8780M;

    /* renamed from: Q, reason: collision with root package name */
    public volatile C f8781Q = null;

    public V(SentryOptions sentryOptions) {
        this.f8778H = sentryOptions;
        C1174q c1174q = new C1174q(sentryOptions);
        this.f8780M = new io.flutter.plugins.googlemaps.r(c1174q);
        this.f8779L = new io.flutter.plugin.editing.a(4, c1174q);
    }

    @Override // io.sentry.EventProcessor
    public final SentryReplayEvent a(SentryReplayEvent sentryReplayEvent, Hint hint) {
        if (sentryReplayEvent.getPlatform() == null) {
            sentryReplayEvent.setPlatform(SentryBaseEvent.DEFAULT_PLATFORM);
        }
        if (q(sentryReplayEvent, hint)) {
            o(sentryReplayEvent);
            SdkVersion sdkVersion = this.f8778H.getSessionReplay().getSdkVersion();
            if (sdkVersion != null) {
                sentryReplayEvent.setSdk(sdkVersion);
            }
        }
        return sentryReplayEvent;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        if (sentryTransaction.getPlatform() == null) {
            sentryTransaction.setPlatform(SentryBaseEvent.DEFAULT_PLATFORM);
        }
        DebugMeta a6 = DebugMeta.a(sentryTransaction.getDebugMeta(), this.f8778H);
        if (a6 != null) {
            sentryTransaction.setDebugMeta(a6);
        }
        if (q(sentryTransaction, hint)) {
            o(sentryTransaction);
        }
        return sentryTransaction;
    }

    @Override // io.sentry.EventProcessor
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        ArrayList arrayList;
        if (sentryEvent.getPlatform() == null) {
            sentryEvent.setPlatform(SentryBaseEvent.DEFAULT_PLATFORM);
        }
        Throwable throwableMechanism = sentryEvent.getThrowableMechanism();
        if (throwableMechanism != null) {
            AtomicInteger atomicInteger = new AtomicInteger(-1);
            HashSet hashSet = new HashSet();
            ArrayDeque arrayDeque = new ArrayDeque();
            this.f8780M.p(throwableMechanism, atomicInteger, hashSet, arrayDeque, null);
            sentryEvent.setExceptions(new ArrayList(arrayDeque));
        }
        DebugMeta debugMeta = sentryEvent.getDebugMeta();
        SentryOptions sentryOptions = this.f8778H;
        DebugMeta a6 = DebugMeta.a(debugMeta, sentryOptions);
        if (a6 != null) {
            sentryEvent.setDebugMeta(a6);
        }
        Map a7 = sentryOptions.getModulesLoader().a();
        if (a7 != null) {
            Map<String, String> modules = sentryEvent.getModules();
            if (modules == null) {
                sentryEvent.setModules(a7);
            } else {
                modules.putAll(a7);
            }
        }
        if (q(sentryEvent, hint)) {
            o(sentryEvent);
            if (sentryEvent.getThreads() == null) {
                List<SentryException> exceptions = sentryEvent.getExceptions();
                if (exceptions != null && !exceptions.isEmpty()) {
                    arrayList = null;
                    for (SentryException sentryException : exceptions) {
                        if (sentryException.f10040Y != null && sentryException.f10038Q != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(sentryException.f10038Q);
                        }
                    }
                } else {
                    arrayList = null;
                }
                boolean isAttachThreads = sentryOptions.isAttachThreads();
                boolean z3 = false;
                io.flutter.plugin.editing.a aVar = this.f8779L;
                if (!isAttachThreads && !io.sentry.hints.a.class.isInstance(hint.get("sentry:typeCheckHint"))) {
                    if (sentryOptions.isAttachStacktrace() && ((exceptions == null || exceptions.isEmpty()) && !io.sentry.hints.d.class.isInstance(hint.get("sentry:typeCheckHint")))) {
                        boolean isAttachStacktrace = sentryOptions.isAttachStacktrace();
                        HashMap hashMap = new HashMap();
                        Thread currentThread = Thread.currentThread();
                        hashMap.put(currentThread, currentThread.getStackTrace());
                        sentryEvent.setThreads(aVar.r(hashMap, null, false, isAttachStacktrace));
                        return sentryEvent;
                    }
                } else {
                    Object obj = hint.get("sentry:typeCheckHint");
                    boolean isAttachStacktrace2 = sentryOptions.isAttachStacktrace();
                    if (obj instanceof io.sentry.hints.a) {
                        z3 = ((io.sentry.hints.a) obj).b();
                        isAttachStacktrace2 = true;
                    }
                    sentryEvent.setThreads(aVar.r(Thread.getAllStackTraces(), arrayList, z3, isAttachStacktrace2));
                }
            }
        }
        return sentryEvent;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f8781Q != null) {
            this.f8781Q.f8485f.shutdown();
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 0L;
    }

    public final void o(SentryBaseEvent sentryBaseEvent) {
        if (sentryBaseEvent.getRelease() == null) {
            sentryBaseEvent.setRelease(this.f8778H.getRelease());
        }
        if (sentryBaseEvent.getEnvironment() == null) {
            sentryBaseEvent.setEnvironment(this.f8778H.getEnvironment());
        }
        if (sentryBaseEvent.getServerName() == null) {
            sentryBaseEvent.setServerName(this.f8778H.getServerName());
        }
        if (this.f8778H.isAttachServerName() && sentryBaseEvent.getServerName() == null) {
            if (this.f8781Q == null) {
                if (C.f8479i == null) {
                    AutoClosableReentrantLock autoClosableReentrantLock = C.j;
                    autoClosableReentrantLock.a();
                    try {
                        if (C.f8479i == null) {
                            C.f8479i = new C();
                        }
                        autoClosableReentrantLock.close();
                    } catch (Throwable th) {
                        try {
                            autoClosableReentrantLock.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                this.f8781Q = C.f8479i;
            }
            if (this.f8781Q != null) {
                C c6 = this.f8781Q;
                if (c6.f8482c < System.currentTimeMillis() && c6.f8483d.compareAndSet(false, true)) {
                    c6.a();
                }
                sentryBaseEvent.setServerName(c6.f8481b);
            }
        }
        if (sentryBaseEvent.getDist() == null) {
            sentryBaseEvent.setDist(this.f8778H.getDist());
        }
        if (sentryBaseEvent.getSdk() == null) {
            sentryBaseEvent.setSdk(this.f8778H.getSdkVersion());
        }
        SentryOptions sentryOptions = this.f8778H;
        if (sentryBaseEvent.getTags() == null) {
            sentryBaseEvent.setTags(sentryOptions.getTags());
        } else {
            for (Map.Entry<String, String> entry : sentryOptions.getTags().entrySet()) {
                if (!sentryBaseEvent.getTags().containsKey(entry.getKey())) {
                    sentryBaseEvent.setTag(entry.getKey(), entry.getValue());
                }
            }
        }
        User user = sentryBaseEvent.getUser();
        if (user == null) {
            user = new User();
            sentryBaseEvent.setUser(user);
        }
        if (user.getIpAddress() == null && this.f8778H.isSendDefaultPii()) {
            user.setIpAddress("{{auto}}");
        }
    }

    public final boolean q(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (io.sentry.util.a.u(hint)) {
            return true;
        }
        this.f8778H.getLogger().r(SentryLevel.DEBUG, "Event was cached so not applying data relevant to the current app execution/version: %s", sentryBaseEvent.getEventId());
        return false;
    }
}
