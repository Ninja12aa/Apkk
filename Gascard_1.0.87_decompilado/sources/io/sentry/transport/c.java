package io.sentry.transport;

import io.sentry.C1;
import io.sentry.C1177s;
import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.ILogger;
import io.sentry.P0;
import io.sentry.SentryDateProvider;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.W0;
import io.sentry.cache.IEnvelopeCache;
import io.sentry.clientreport.DiscardReason;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements f {

    /* renamed from: H, reason: collision with root package name */
    public final l f10352H;

    /* renamed from: L, reason: collision with root package name */
    public final IEnvelopeCache f10353L;

    /* renamed from: M, reason: collision with root package name */
    public final SentryOptions f10354M;

    /* renamed from: Q, reason: collision with root package name */
    public final RateLimiter f10355Q;

    /* renamed from: X, reason: collision with root package name */
    public final ITransportGate f10356X;

    /* renamed from: Y, reason: collision with root package name */
    public final e f10357Y;

    /* renamed from: Z, reason: collision with root package name */
    public volatile b f10358Z;

    /* JADX WARN: Type inference failed for: r3v0, types: [io.sentry.transport.a] */
    public c(SentryOptions sentryOptions, RateLimiter rateLimiter, ITransportGate iTransportGate, V0.a aVar) {
        int maxQueueSize = sentryOptions.getMaxQueueSize();
        final IEnvelopeCache envelopeDiskCache = sentryOptions.getEnvelopeDiskCache();
        final ILogger logger = sentryOptions.getLogger();
        SentryDateProvider dateProvider = sentryOptions.getDateProvider();
        l lVar = new l(maxQueueSize, new U4.a(3), new RejectedExecutionHandler() { // from class: io.sentry.transport.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                if (runnable instanceof b) {
                    b bVar = (b) runnable;
                    Hint hint = bVar.f10348L;
                    if (!io.sentry.util.a.k(hint, io.sentry.hints.d.class)) {
                        IEnvelopeCache.this.L(bVar.f10347H, hint);
                    }
                    Object obj = hint.get("sentry:typeCheckHint");
                    if (io.sentry.hints.k.class.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                        ((io.sentry.hints.k) obj).b(false);
                    }
                    Object obj2 = hint.get("sentry:typeCheckHint");
                    if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                        ((io.sentry.hints.h) obj2).e(true);
                    }
                    logger.r(SentryLevel.WARNING, "Envelope rejected", new Object[0]);
                }
            }
        }, logger, dateProvider);
        e eVar = new e(sentryOptions, aVar, rateLimiter);
        this.f10358Z = null;
        this.f10352H = lVar;
        IEnvelopeCache envelopeDiskCache2 = sentryOptions.getEnvelopeDiskCache();
        io.sentry.util.a.s("envelopeCache is required", envelopeDiskCache2);
        this.f10353L = envelopeDiskCache2;
        this.f10354M = sentryOptions;
        this.f10355Q = rateLimiter;
        io.sentry.util.a.s("transportGate is required", iTransportGate);
        this.f10356X = iTransportGate;
        this.f10357Y = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0154  */
    @Override // io.sentry.transport.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A(SentryEnvelope sentryEnvelope, Hint hint) {
        IEnvelopeCache iEnvelopeCache;
        boolean z3;
        List singletonList;
        Iterator it;
        boolean k6 = io.sentry.util.a.k(hint, io.sentry.hints.d.class);
        SentryOptions sentryOptions = this.f10354M;
        IEnvelopeCache iEnvelopeCache2 = this.f10353L;
        if (k6) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Captured Envelope is already cached", new Object[0]);
            iEnvelopeCache = g.f10365H;
            z3 = true;
        } else {
            iEnvelopeCache = iEnvelopeCache2;
            z3 = false;
        }
        RateLimiter rateLimiter = this.f10355Q;
        SentryOptions sentryOptions2 = rateLimiter.f10340L;
        SentryEnvelope sentryEnvelope2 = null;
        ArrayList arrayList = null;
        for (W0 w02 : sentryEnvelope.f8666b) {
            String itemType = w02.f8789a.f8796X.getItemType();
            itemType.getClass();
            char c6 = 65535;
            switch (itemType.hashCode()) {
                case -1963501277:
                    if (itemType.equals("attachment")) {
                        c6 = 0;
                    }
                    switch (c6) {
                        case 0:
                            singletonList = Collections.singletonList(DataCategory.Attachment);
                            break;
                        case 1:
                            singletonList = Collections.singletonList(DataCategory.Replay);
                            break;
                        case 2:
                            singletonList = Arrays.asList(DataCategory.ProfileChunkUi, DataCategory.ProfileChunk);
                            break;
                        case 3:
                            singletonList = Collections.singletonList(DataCategory.Profile);
                            break;
                        case 4:
                            singletonList = Collections.singletonList(DataCategory.Feedback);
                            break;
                        case 5:
                            singletonList = Arrays.asList(DataCategory.LogItem, DataCategory.LogByte);
                            break;
                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                            singletonList = Collections.singletonList(DataCategory.Span);
                            break;
                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                            singletonList = Collections.singletonList(DataCategory.Error);
                            break;
                        case '\b':
                            singletonList = Arrays.asList(DataCategory.TraceMetric, DataCategory.TraceMetricByte);
                            break;
                        case '\t':
                            singletonList = Collections.singletonList(DataCategory.Monitor);
                            break;
                        case '\n':
                            singletonList = Collections.singletonList(DataCategory.Session);
                            break;
                        case 11:
                            singletonList = Collections.singletonList(DataCategory.Transaction);
                            break;
                        default:
                            singletonList = Collections.singletonList(DataCategory.Unknown);
                            break;
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (rateLimiter.b((DataCategory) it.next())) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(w02);
                            sentryOptions2.getClientReportRecorder().h(DiscardReason.RATELIMIT_BACKOFF, w02);
                        }
                    }
                    break;
                case -1639516637:
                    if (itemType.equals("replay_video")) {
                        c6 = 1;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case -729715625:
                    if (itemType.equals("profile_chunk")) {
                        c6 = 2;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case -309425751:
                    if (itemType.equals("profile")) {
                        c6 = 3;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case -191501435:
                    if (itemType.equals("feedback")) {
                        c6 = 4;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case 107332:
                    if (itemType.equals("log")) {
                        c6 = 5;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case 3536714:
                    if (itemType.equals("span")) {
                        c6 = 6;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case 96891546:
                    if (itemType.equals("event")) {
                        c6 = 7;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case 229505514:
                    if (itemType.equals("trace_metric")) {
                        c6 = '\b';
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case 1536888764:
                    if (itemType.equals("check_in")) {
                        c6 = '\t';
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case 1984987798:
                    if (itemType.equals("session")) {
                        c6 = '\n';
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                case 2141246174:
                    if (itemType.equals(SentryEvent.JsonKeys.TRANSACTION)) {
                        c6 = 11;
                    }
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
                default:
                    switch (c6) {
                    }
                    it = singletonList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                    }
                    break;
            }
        }
        if (arrayList != null) {
            sentryOptions2.getLogger().r(SentryLevel.WARNING, "%d envelope items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
            ArrayList arrayList2 = new ArrayList();
            for (W0 w03 : sentryEnvelope.f8666b) {
                if (!arrayList.contains(w03)) {
                    arrayList2.add(w03);
                }
            }
            if (arrayList2.isEmpty()) {
                sentryOptions2.getLogger().r(SentryLevel.WARNING, "Envelope discarded due all items rate limited.", new Object[0]);
                Object obj = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.k.class.isInstance(hint.get("sentry:typeCheckHint")) && obj != null) {
                    ((io.sentry.hints.k) obj).b(false);
                }
                Object obj2 = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.h.class.isInstance(hint.get("sentry:typeCheckHint")) && obj2 != null) {
                    ((io.sentry.hints.h) obj2).e(false);
                }
                Object obj3 = hint.get("sentry:typeCheckHint");
                if (io.sentry.hints.c.class.isInstance(hint.get("sentry:typeCheckHint")) && obj3 != null) {
                    ((io.sentry.hints.c) obj3).f9917H.countDown();
                    sentryOptions2.getLogger().r(SentryLevel.DEBUG, "Disk flush envelope fired due to rate limit", new Object[0]);
                }
            } else {
                sentryEnvelope2 = new SentryEnvelope(sentryEnvelope.f8665a, arrayList2);
            }
        } else {
            sentryEnvelope2 = sentryEnvelope;
        }
        if (sentryEnvelope2 == null) {
            if (z3) {
                iEnvelopeCache2.c(sentryEnvelope);
                return;
            }
            return;
        }
        if (C1.class.isInstance(hint.get("sentry:typeCheckHint"))) {
            sentryEnvelope2 = sentryOptions.getClientReportRecorder().g(sentryEnvelope2);
        }
        Future submit = this.f10352H.submit(new b(this, sentryEnvelope2, hint, iEnvelopeCache));
        if (submit != null && submit.isCancelled()) {
            sentryOptions.getClientReportRecorder().k(DiscardReason.QUEUE_OVERFLOW, sentryEnvelope2);
            return;
        }
        Object obj4 = hint.get("sentry:typeCheckHint");
        if (C1177s.class.isInstance(hint.get("sentry:typeCheckHint")) && obj4 != null) {
            C1177s c1177s = (C1177s) obj4;
            c1177s.f10313Z.add(c1177s.f10312Y);
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Envelope enqueued", new Object[0]);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        close(false);
    }

    @Override // io.sentry.transport.f
    public final void flush(long j) {
        l lVar = this.f10352H;
        lVar.getClass();
        try {
            io.flutter.plugin.editing.a aVar = lVar.f10375X;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar.getClass();
            ((n) aVar.f7823L).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e5) {
            lVar.f10373M.E(SentryLevel.ERROR, "Failed to wait till idle", e5);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.transport.f
    public final RateLimiter getRateLimiter() {
        return this.f10355Q;
    }

    @Override // io.sentry.transport.f
    public final boolean isHealthy() {
        boolean z3;
        boolean z4;
        RateLimiter rateLimiter = this.f10355Q;
        rateLimiter.getClass();
        rateLimiter.f10339H.getClass();
        Date date = new Date(System.currentTimeMillis());
        ConcurrentHashMap concurrentHashMap = rateLimiter.f10341M;
        Iterator it = concurrentHashMap.keySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Date date2 = (Date) concurrentHashMap.get((DataCategory) it.next());
                if (date2 != null && !date.after(date2)) {
                    z3 = true;
                    break;
                }
            } else {
                z3 = false;
                break;
            }
        }
        l lVar = this.f10352H;
        P0 p02 = lVar.f10372L;
        if (p02 == null || lVar.f10374Q.a().b(p02) >= 2000000000) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z3 || z4) {
            return false;
        }
        return true;
    }

    @Override // io.sentry.transport.f
    public final void close(boolean z3) {
        this.f10355Q.close();
        this.f10352H.shutdown();
        this.f10354M.getLogger().r(SentryLevel.DEBUG, "Shutting down", new Object[0]);
        if (z3) {
            return;
        }
        try {
            long flushTimeoutMillis = this.f10354M.getFlushTimeoutMillis();
            if (this.f10352H.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.f10354M.getLogger().r(SentryLevel.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
            this.f10352H.shutdownNow();
            if (this.f10358Z != null) {
                this.f10352H.getRejectedExecutionHandler().rejectedExecution(this.f10358Z, this.f10352H);
            }
        } catch (InterruptedException unused) {
            this.f10354M.getLogger().r(SentryLevel.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
            Thread.currentThread().interrupt();
        }
    }
}
