package io.sentry;

import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.SentryReplayOptions;
import io.sentry.Session;
import io.sentry.clientreport.DiscardReason;
import io.sentry.clientreport.IClientReportRecorder;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.Message;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.SentryTransaction;
import io.sentry.transport.RateLimiter;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class N0 implements ISentryClient {

    /* renamed from: b, reason: collision with root package name */
    public final SentryOptions f8593b;

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.transport.f f8594c;

    /* renamed from: e, reason: collision with root package name */
    public final io.sentry.logger.a f8596e;

    /* renamed from: f, reason: collision with root package name */
    public final io.sentry.metrics.a f8597f;

    /* renamed from: d, reason: collision with root package name */
    public final M0 f8595d = new Object();

    /* renamed from: a, reason: collision with root package name */
    public boolean f8592a = true;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.M0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15, types: [io.sentry.ITransportFactory, java.lang.Object] */
    public N0(SentryOptions sentryOptions) {
        String str;
        this.f8593b = sentryOptions;
        ITransportFactory transportFactory = sentryOptions.getTransportFactory();
        boolean z3 = transportFactory instanceof C1180t0;
        ITransportFactory iTransportFactory = transportFactory;
        if (z3) {
            ?? obj = new Object();
            sentryOptions.setTransportFactory(obj);
            iTransportFactory = obj;
        }
        Dsn retrieveParsedDsn = sentryOptions.retrieveParsedDsn();
        String sentryClientName = sentryOptions.getSentryClientName();
        URI uri = retrieveParsedDsn.f8502c;
        String uri2 = uri.resolve(uri.getPath() + "/envelope/").toString();
        String str2 = retrieveParsedDsn.f8501b;
        String str3 = retrieveParsedDsn.f8500a;
        StringBuilder sb = new StringBuilder("Sentry sentry_version=7,sentry_client=");
        sb.append(sentryClientName);
        sb.append(",sentry_key=");
        sb.append(str2);
        if (str3 != null && str3.length() > 0) {
            str = ",sentry_secret=".concat(str3);
        } else {
            str = "";
        }
        sb.append(str);
        String sb2 = sb.toString();
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", sentryClientName);
        hashMap.put("X-Sentry-Auth", sb2);
        this.f8594c = iTransportFactory.b(sentryOptions, new V0.a(uri2, hashMap));
        if (sentryOptions.getLogs().isEnabled()) {
            this.f8596e = sentryOptions.getLogs().getLoggerBatchProcessorFactory().a(sentryOptions, this);
        } else {
            this.f8596e = io.sentry.logger.c.f9966L;
        }
        if (sentryOptions.getMetrics().isEnabled()) {
            this.f8597f = sentryOptions.getMetrics().getMetricsBatchProcessorFactory().mo13a(sentryOptions, this);
        } else {
            this.f8597f = io.sentry.metrics.c.f9974L;
        }
    }

    public static List p(Hint hint) {
        List<Attachment> attachments = hint.getAttachments();
        Attachment screenshot = hint.getScreenshot();
        if (screenshot != null) {
            attachments.add(screenshot);
        }
        Attachment viewHierarchy = hint.getViewHierarchy();
        if (viewHierarchy != null) {
            attachments.add(viewHierarchy);
        }
        Attachment threadDump = hint.getThreadDump();
        if (threadDump != null) {
            attachments.add(threadDump);
        }
        Attachment tombstone = hint.getTombstone();
        if (tombstone != null) {
            attachments.add(tombstone);
        }
        return attachments;
    }

    @Override // io.sentry.ISentryClient
    public final void a(Session session, Hint hint) {
        io.sentry.util.a.s("Session is required.", session);
        String str = session.f8721f0;
        SentryOptions sentryOptions = this.f8593b;
        if (str != null && !str.isEmpty()) {
            try {
                ISerializer serializer = sentryOptions.getSerializer();
                SdkVersion sdkVersion = sentryOptions.getSdkVersion();
                io.sentry.util.a.s("Serializer is required.", serializer);
                captureEnvelope(new SentryEnvelope(null, sdkVersion, W0.e(serializer, session)), hint);
                return;
            } catch (IOException e5) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to capture session.", e5);
                return;
            }
        }
        sentryOptions.getLogger().r(SentryLevel.WARNING, "Sessions can't be captured without setting a release.", new Object[0]);
    }

    @Override // io.sentry.ISentryClient
    public final SentryId b(Feedback feedback, Hint hint, IScope iScope) {
        SentryId sentryId;
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        SentryEvent sentryEvent = new SentryEvent();
        sentryEvent.getContexts().l("feedback", feedback);
        if (hint == null) {
            hint = new Hint();
        }
        if (feedback.f10013Y == null) {
            feedback.f10013Y = iScope.getScreen();
        }
        SentryOptions sentryOptions = this.f8593b;
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing feedback: %s", sentryEvent.getEventId());
        if (v(sentryEvent, hint)) {
            if (sentryEvent.getUser() == null) {
                sentryEvent.setUser(iScope.getUser());
            }
            if (sentryEvent.getTags() == null) {
                sentryEvent.setTags(iScope.getTags());
            } else {
                for (Map.Entry entry : iScope.getTags().entrySet()) {
                    if (!sentryEvent.getTags().containsKey(entry.getKey())) {
                        sentryEvent.getTags().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            Contexts contexts = sentryEvent.getContexts();
            for (Map.Entry entry2 : new Contexts(iScope.getContexts()).f10001H.entrySet()) {
                if (!contexts.b(entry2.getKey())) {
                    contexts.l((String) entry2.getKey(), entry2.getValue());
                }
            }
            ISpan span = iScope.getSpan();
            if (sentryEvent.getContexts().j() == null) {
                if (span == null) {
                    sentryEvent.getContexts().x(TransactionContext.b(iScope.getPropagationContext()));
                } else {
                    sentryEvent.getContexts().x(span.o());
                }
            }
            sentryEvent = s(sentryEvent, hint, iScope.getEventProcessors());
            if (sentryEvent == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Feedback was dropped by applyScope", new Object[0]);
                return SentryId.EMPTY_ID;
            }
        }
        SentryEvent s6 = s(sentryEvent, hint, sentryOptions.getEventProcessors());
        if (s6 != null) {
            SentryOptions.BeforeSendCallback beforeSendFeedback = sentryOptions.getBeforeSendFeedback();
            if (beforeSendFeedback != null) {
                try {
                    io.sentry.util.l a6 = io.sentry.util.m.a();
                    try {
                        s6 = beforeSendFeedback.execute(s6, hint);
                        if (a6 != null) {
                            a6.close();
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "The BeforeSendFeedback callback threw an exception.", th);
                    s6 = null;
                }
            }
            if (s6 == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                sentryOptions.getClientReportRecorder().b(DiscardReason.BEFORE_SEND, DataCategory.Feedback);
            }
        }
        SentryEvent sentryEvent2 = s6;
        if (sentryEvent2 == null) {
            return SentryId.EMPTY_ID;
        }
        SentryId sentryId2 = SentryId.EMPTY_ID;
        if (sentryEvent2.getEventId() != null) {
            sentryId = sentryEvent2.getEventId();
        } else {
            sentryId = sentryId2;
        }
        if (feedback.f10012X == null) {
            SentryId replayId = iScope.getReplayId();
            SentryId captureReplay = sentryOptions.getReplayController().captureReplay(Boolean.FALSE);
            if (!captureReplay.equals(sentryId2)) {
                replayId = captureReplay;
            }
            if (!replayId.equals(sentryId2)) {
                feedback.f10012X = replayId;
            }
        }
        try {
            try {
                SentryEnvelope k6 = k(sentryEvent2, p(hint), null, q(iScope, hint, sentryEvent2, sentryEvent2.getTransaction()), null);
                hint.clear();
                if (k6 != null) {
                    return u(k6, hint);
                }
                return sentryId;
            } catch (io.sentry.exception.c e5) {
                e = e5;
                sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing feedback %s failed.", sentryId);
                return SentryId.EMPTY_ID;
            } catch (IOException e6) {
                e = e6;
                sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing feedback %s failed.", sentryId);
                return SentryId.EMPTY_ID;
            }
        } catch (io.sentry.exception.c | IOException e7) {
            e = e7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        r2.getLogger().r(io.sentry.SentryLevel.DEBUG, "Check-in was dropped as slug %s is ignored", null);
        r2.getClientReportRecorder().b(io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR, io.sentry.DataCategory.Monitor);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        return io.sentry.protocol.SentryId.EMPTY_ID;
     */
    @Override // io.sentry.ISentryClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryId c(CheckIn checkIn, IScope iScope) {
        boolean matches;
        Hint hint = new Hint();
        String str = checkIn.f8489L;
        SentryOptions sentryOptions = this.f8593b;
        if (str == null) {
            checkIn.f8489L = sentryOptions.getEnvironment();
        }
        if (checkIn.f8488H == null) {
            checkIn.f8488H = sentryOptions.getRelease();
        }
        if (!io.sentry.util.a.u(hint)) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Check-in was cached so not applying scope: %s", null);
            List<C1191z> ignoredCheckIns = sentryOptions.getIgnoredCheckIns();
            if (ignoredCheckIns != null && !ignoredCheckIns.isEmpty()) {
                Iterator<C1191z> it = ignoredCheckIns.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().f10489a.equalsIgnoreCase(null)) {
                            break;
                        }
                    } else {
                        Iterator<C1191z> it2 = ignoredCheckIns.iterator();
                        while (it2.hasNext()) {
                            try {
                                Pattern pattern = it2.next().f10490b;
                                if (pattern == null) {
                                    matches = false;
                                } else {
                                    matches = pattern.matcher(null).matches();
                                }
                            } catch (Throwable unused) {
                            }
                            if (matches) {
                            }
                        }
                    }
                }
            }
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing check-in: %s", null);
            try {
                SentryEnvelope j = j(checkIn, q(iScope, hint, null, null));
                hint.clear();
                return u(j, hint);
            } catch (IOException e5) {
                sentryOptions.getLogger().C(SentryLevel.WARNING, e5, "Capturing check-in %s failed.", null);
                return SentryId.EMPTY_ID;
            }
        }
        iScope.getSpan();
        throw null;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureEnvelope(SentryEnvelope sentryEnvelope, Hint hint) {
        io.sentry.util.a.s("SentryEnvelope is required.", sentryEnvelope);
        if (hint == null) {
            hint = new Hint();
        }
        try {
            hint.clear();
            return u(sentryEnvelope, hint);
        } catch (IOException e5) {
            this.f8593b.getLogger().E(SentryLevel.ERROR, "Failed to capture envelope.", e5);
            return SentryId.EMPTY_ID;
        }
    }

    @Override // io.sentry.ISentryClient
    public final SentryId captureProfileChunk(ProfileChunk profileChunk) {
        W0 d6;
        io.sentry.util.a.s("profileChunk is required.", profileChunk);
        SentryOptions sentryOptions = this.f8593b;
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing profile chunk: %s", profileChunk.f8606M);
        SentryId sentryId = profileChunk.f8606M;
        DebugMeta a6 = DebugMeta.a(profileChunk.f8604H, sentryOptions);
        if (a6 != null) {
            profileChunk.f8604H = a6;
        }
        try {
            if ("application/x-perfetto-trace".equals(profileChunk.f8614d0)) {
                d6 = W0.c(profileChunk, sentryOptions.getSerializer());
            } else {
                d6 = W0.d(profileChunk, sentryOptions.getSerializer(), sentryOptions.getProfilerConverter());
            }
            return u(new SentryEnvelope(new R0(sentryId, sentryOptions.getSdkVersion(), null), Collections.singletonList(d6)), null);
        } catch (io.sentry.exception.c e5) {
            e = e5;
            sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing profile chunk %s failed.", sentryId);
            return SentryId.EMPTY_ID;
        } catch (IOException e6) {
            e = e6;
            sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing profile chunk %s failed.", sentryId);
            return SentryId.EMPTY_ID;
        }
    }

    @Override // io.sentry.ISentryClient
    public final void captureUserFeedback(UserFeedback userFeedback) {
        io.sentry.util.a.s("SentryEvent is required.", userFeedback);
        SentryId sentryId = SentryId.EMPTY_ID;
        SentryId sentryId2 = userFeedback.f8773H;
        boolean equals = sentryId.equals(sentryId2);
        SentryOptions sentryOptions = this.f8593b;
        if (equals) {
            sentryOptions.getLogger().r(SentryLevel.WARNING, "Capturing userFeedback without a Sentry Id.", new Object[0]);
            return;
        }
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing userFeedback: %s", sentryId2);
        try {
            u(o(userFeedback), null);
        } catch (IOException e5) {
            sentryOptions.getLogger().C(SentryLevel.WARNING, e5, "Capturing user feedback %s failed.", sentryId2);
        }
    }

    @Override // io.sentry.ISentryClient
    public final void close(boolean z3) {
        long shutdownTimeoutMillis;
        SentryOptions sentryOptions = this.f8593b;
        sentryOptions.getLogger().r(SentryLevel.INFO, "Closing SentryClient.", new Object[0]);
        if (z3) {
            shutdownTimeoutMillis = 0;
        } else {
            try {
                shutdownTimeoutMillis = sentryOptions.getShutdownTimeoutMillis();
            } catch (IOException e5) {
                sentryOptions.getLogger().E(SentryLevel.WARNING, "Failed to close the connection to the Sentry Server.", e5);
            }
        }
        flush(shutdownTimeoutMillis);
        this.f8596e.close(z3);
        this.f8597f.close(z3);
        this.f8594c.close(z3);
        for (EventProcessor eventProcessor : sentryOptions.getEventProcessors()) {
            if (eventProcessor instanceof Closeable) {
                try {
                    ((Closeable) eventProcessor).close();
                } catch (IOException e6) {
                    sentryOptions.getLogger().r(SentryLevel.WARNING, "Failed to close the event processor {}.", eventProcessor, e6);
                }
            }
        }
        this.f8592a = false;
    }

    @Override // io.sentry.ISentryClient
    public final SentryId d(SentryReplayEvent sentryReplayEvent, IScope iScope, Hint hint) {
        io.sentry.util.a.s("SessionReplay is required.", sentryReplayEvent);
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        if (hint == null) {
            hint = new Hint();
        }
        if (v(sentryReplayEvent, hint)) {
            if (sentryReplayEvent.getRequest() == null) {
                sentryReplayEvent.setRequest(iScope.getRequest());
            }
            if (sentryReplayEvent.getUser() == null) {
                sentryReplayEvent.setUser(iScope.getUser());
            }
            if (sentryReplayEvent.getTags() == null) {
                sentryReplayEvent.setTags(iScope.getTags());
            } else {
                for (Map.Entry entry : iScope.getTags().entrySet()) {
                    if (!sentryReplayEvent.getTags().containsKey(entry.getKey())) {
                        sentryReplayEvent.getTags().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            Contexts contexts = sentryReplayEvent.getContexts();
            for (Map.Entry entry2 : new Contexts(iScope.getContexts()).f10001H.entrySet()) {
                if (!contexts.b(entry2.getKey())) {
                    contexts.l((String) entry2.getKey(), entry2.getValue());
                }
            }
            ISpan span = iScope.getSpan();
            if (sentryReplayEvent.getContexts().j() == null) {
                if (span == null) {
                    sentryReplayEvent.getContexts().x(TransactionContext.b(iScope.getPropagationContext()));
                } else {
                    sentryReplayEvent.getContexts().x(span.o());
                }
            }
        }
        SentryOptions sentryOptions = this.f8593b;
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing session replay: %s", sentryReplayEvent.getEventId());
        SentryId sentryId = SentryId.EMPTY_ID;
        if (sentryReplayEvent.getEventId() != null) {
            sentryId = sentryReplayEvent.getEventId();
        }
        Iterator<EventProcessor> it = sentryOptions.getEventProcessors().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor next = it.next();
            try {
                sentryReplayEvent = next.a(sentryReplayEvent, hint);
            } catch (Throwable th) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "An exception occurred while processing replay event by processor: %s", next.getClass().getName());
            }
            if (sentryReplayEvent == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Replay event was dropped by a processor: %s", next.getClass().getName());
                sentryOptions.getClientReportRecorder().b(DiscardReason.EVENT_PROCESSOR, DataCategory.Replay);
                break;
            }
        }
        if (sentryReplayEvent != null) {
            SentryOptions.BeforeSendReplayCallback beforeSendReplay = sentryOptions.getBeforeSendReplay();
            if (beforeSendReplay != null) {
                try {
                    io.sentry.util.l a6 = io.sentry.util.m.a();
                    try {
                        sentryReplayEvent = beforeSendReplay.execute(sentryReplayEvent, hint);
                        if (a6 != null) {
                            a6.close();
                        }
                    } finally {
                    }
                } catch (Throwable th2) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "The BeforeSendReplay callback threw an exception. It will be added as breadcrumb and continue.", th2);
                    sentryReplayEvent = null;
                }
            }
            if (sentryReplayEvent == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event was dropped by beforeSendReplay", new Object[0]);
                sentryOptions.getClientReportRecorder().b(DiscardReason.BEFORE_SEND, DataCategory.Replay);
            }
        }
        if (sentryReplayEvent == null) {
            return SentryId.EMPTY_ID;
        }
        try {
            SentryEnvelope n6 = n(sentryReplayEvent, hint.getReplayRecording(), q(iScope, hint, sentryReplayEvent, null), io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint")));
            hint.clear();
            this.f8594c.A(n6, hint);
            return sentryId;
        } catch (IOException e5) {
            sentryOptions.getLogger().C(SentryLevel.WARNING, e5, "Capturing event %s failed.", sentryId);
            return SentryId.EMPTY_ID;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0088, code lost:
    
        r8.getLogger().r(io.sentry.SentryLevel.DEBUG, "Transaction was dropped as transaction name %s is ignored", r13.f10042H);
        r2 = r8.getClientReportRecorder();
        r3 = io.sentry.clientreport.DiscardReason.EVENT_PROCESSOR;
        r2.b(r3, io.sentry.DataCategory.Transaction);
        r8.getClientReportRecorder().d(r3, io.sentry.DataCategory.Span, r13.f10045Q.size() + 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b8, code lost:
    
        return io.sentry.protocol.SentryId.EMPTY_ID;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f3  */
    @Override // io.sentry.ISentryClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryId e(SentryTransaction sentryTransaction, TraceContext traceContext, IScope iScope, Hint hint, ProfilingTraceData profilingTraceData) {
        Hint hint2;
        SentryId sentryId;
        SentryTransaction sentryTransaction2;
        SentryTransaction sentryTransaction3;
        int size;
        SentryTransaction sentryTransaction4;
        boolean matches;
        io.sentry.util.a.s("Transaction is required.", sentryTransaction);
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        if (hint == null) {
            hint2 = new Hint();
        } else {
            hint2 = hint;
        }
        if (v(sentryTransaction, hint2)) {
            hint2.addAttachments(iScope.getAttachments());
        }
        SentryOptions sentryOptions = this.f8593b;
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Capturing transaction: %s", sentryTransaction.getEventId());
        List<C1191z> ignoredTransactions = sentryOptions.getIgnoredTransactions();
        String str = sentryTransaction.f10042H;
        if (str != null && ignoredTransactions != null && !ignoredTransactions.isEmpty()) {
            Iterator<C1191z> it = ignoredTransactions.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next().f10489a.equalsIgnoreCase(str)) {
                        break;
                    }
                } else {
                    Iterator<C1191z> it2 = ignoredTransactions.iterator();
                    while (it2.hasNext()) {
                        try {
                            Pattern pattern = it2.next().f10490b;
                            if (pattern == null) {
                                matches = false;
                            } else {
                                matches = pattern.matcher(str).matches();
                            }
                        } catch (Throwable unused) {
                        }
                        if (matches) {
                        }
                    }
                }
            }
        }
        SentryId sentryId2 = SentryId.EMPTY_ID;
        if (sentryTransaction.getEventId() != null) {
            sentryId = sentryTransaction.getEventId();
        } else {
            sentryId = sentryId2;
        }
        if (v(sentryTransaction, hint2)) {
            i(sentryTransaction, iScope, io.sentry.hints.d.class.isInstance(hint2.get("sentry:typeCheckHint")));
            sentryTransaction2 = t(sentryTransaction, hint2, iScope.getEventProcessors());
            if (sentryTransaction2 == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Transaction was dropped by applyScope", new Object[0]);
            }
        } else {
            sentryTransaction2 = sentryTransaction;
        }
        if (sentryTransaction2 != null) {
            sentryTransaction2 = t(sentryTransaction2, hint2, sentryOptions.getEventProcessors());
        }
        if (sentryTransaction2 == null) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Transaction was dropped by Event processors.", new Object[0]);
            return sentryId2;
        }
        int size2 = sentryTransaction2.f10045Q.size();
        SentryOptions.BeforeSendTransactionCallback beforeSendTransaction = sentryOptions.getBeforeSendTransaction();
        ArrayList arrayList = null;
        if (beforeSendTransaction != null) {
            try {
                io.sentry.util.l a6 = io.sentry.util.m.a();
                try {
                    sentryTransaction2 = beforeSendTransaction.execute(sentryTransaction2, hint2);
                    if (a6 != null) {
                        a6.close();
                    }
                } finally {
                }
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "The BeforeSendTransaction callback threw an exception. It will be added as breadcrumb and continue.", th);
                sentryTransaction3 = null;
            }
        }
        sentryTransaction3 = sentryTransaction2;
        if (sentryTransaction3 == null) {
            size = 0;
        } else {
            size = sentryTransaction3.f10045Q.size();
        }
        if (sentryTransaction3 == null) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Transaction was dropped by beforeSendTransaction.", new Object[0]);
            IClientReportRecorder clientReportRecorder = sentryOptions.getClientReportRecorder();
            DiscardReason discardReason = DiscardReason.BEFORE_SEND;
            clientReportRecorder.b(discardReason, DataCategory.Transaction);
            sentryOptions.getClientReportRecorder().d(discardReason, DataCategory.Span, size2 + 1);
            return SentryId.EMPTY_ID;
        }
        if (size < size2) {
            int i6 = size2 - size;
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "%d spans were dropped by beforeSendTransaction.", Integer.valueOf(i6));
            sentryOptions.getClientReportRecorder().d(DiscardReason.BEFORE_SEND, DataCategory.Span, i6);
        }
        try {
            List p6 = p(hint2);
            if (p6 != null) {
                arrayList = new ArrayList();
                Iterator it3 = p6.iterator();
                while (it3.hasNext()) {
                    ((Attachment) it3.next()).getClass();
                }
            }
            sentryTransaction4 = sentryTransaction3;
            try {
                SentryEnvelope k6 = k(sentryTransaction4, arrayList, null, traceContext, profilingTraceData);
                hint2.clear();
                if (k6 != null) {
                    sentryId = u(k6, hint2);
                }
            } catch (io.sentry.exception.c e5) {
                e = e5;
                sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing transaction %s failed.", sentryId);
                sentryId = SentryId.EMPTY_ID;
                if (!sentryId.equals(SentryId.EMPTY_ID)) {
                }
                return sentryId;
            } catch (IOException e6) {
                e = e6;
                sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing transaction %s failed.", sentryId);
                sentryId = SentryId.EMPTY_ID;
                if (!sentryId.equals(SentryId.EMPTY_ID)) {
                }
                return sentryId;
            }
        } catch (io.sentry.exception.c | IOException e7) {
            e = e7;
            sentryTransaction4 = sentryTransaction3;
        }
        if (!sentryId.equals(SentryId.EMPTY_ID)) {
            w1 j = sentryTransaction4.getContexts().j();
            if (j != null) {
                sentryOptions.getReplayController().registerTraceId(j.f10461H);
            }
            String str2 = sentryTransaction4.f10042H;
            if (str2 != null && !str2.isEmpty()) {
                sentryOptions.getReplayController().registerSegmentName(str2);
            }
        }
        return sentryId;
    }

    @Override // io.sentry.ISentryClient
    public final void flush(long j) {
        this.f8596e.flush(j);
        this.f8597f.flush(j);
        this.f8594c.flush(j);
    }

    @Override // io.sentry.ISentryClient
    public final RateLimiter getRateLimiter() {
        return this.f8594c.getRateLimiter();
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x02cd, code lost:
    
        if (r5 == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0347, code lost:
    
        if (r0.f8715Z != r13) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0358, code lost:
    
        if (r0.f8711M.get() <= 0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0248, code lost:
    
        if (io.sentry.util.b.a(r0, r10) != false) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x035d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03bd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0443 A[Catch: c -> 0x0448, IOException -> 0x044a, TryCatch #10 {c -> 0x0448, IOException -> 0x044a, blocks: (B:229:0x0433, B:202:0x0439, B:206:0x0443, B:207:0x044d, B:209:0x0459), top: B:228:0x0433 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0459 A[Catch: c -> 0x0448, IOException -> 0x044a, TRY_LEAVE, TryCatch #10 {c -> 0x0448, IOException -> 0x044a, blocks: (B:229:0x0433, B:202:0x0439, B:206:0x0443, B:207:0x044d, B:209:0x0459), top: B:228:0x0433 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0433 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02fb  */
    @Override // io.sentry.ISentryClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryId h(SentryEvent sentryEvent, IScope iScope, Hint hint) {
        Hint hint2;
        SentryEvent execute;
        Session session;
        Session withSession;
        io.sentry.util.k a6;
        boolean z3;
        SentryId sentryId;
        boolean z4;
        String transaction;
        ITransaction transaction2;
        Object obj;
        List list;
        SentryEnvelope k6;
        SentryReplayOptions.BeforeErrorSamplingCallback beforeErrorSampling;
        io.sentry.util.l a7;
        boolean execute2;
        SentryId sentryId2;
        ITransaction transaction3;
        C1141b c1141b;
        boolean z6;
        FeatureFlags featureFlags;
        boolean matches;
        SentryEvent sentryEvent2 = sentryEvent;
        io.sentry.util.a.s("SentryEvent is required.", sentryEvent2);
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        if (hint == null) {
            hint2 = new Hint();
        } else {
            hint2 = hint;
        }
        if (v(sentryEvent2, hint2) && !io.sentry.hints.d.class.isInstance(hint2.get("sentry:typeCheckHint")) && iScope != null) {
            hint2.addAttachments(iScope.getAttachments());
        }
        SentryOptions sentryOptions = this.f8593b;
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "Capturing event: %s", sentryEvent2.getEventId());
        Throwable throwable = sentryEvent2.getThrowable();
        if (throwable != null && sentryOptions.getIgnoredExceptionsForType().contains(throwable.getClass())) {
            sentryOptions.getLogger().r(sentryLevel, "Event was dropped as the exception %s is ignored", throwable.getClass());
            sentryOptions.getClientReportRecorder().b(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
            return SentryId.EMPTY_ID;
        }
        List<C1191z> ignoredErrors = sentryOptions.getIgnoredErrors();
        if (ignoredErrors != null && !ignoredErrors.isEmpty()) {
            HashSet hashSet = new HashSet();
            Message message = sentryEvent2.getMessage();
            if (message != null) {
                String str = message.f10020L;
                if (str != null) {
                    hashSet.add(str);
                }
                String str2 = message.f10019H;
                if (str2 != null) {
                    hashSet.add(str2);
                }
            }
            Throwable throwable2 = sentryEvent2.getThrowable();
            if (throwable2 != null) {
                hashSet.add(throwable2.toString());
            }
            Iterator<C1191z> it = ignoredErrors.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (hashSet.contains(it.next().f10489a)) {
                        break;
                    }
                } else {
                    for (C1191z c1191z : ignoredErrors) {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            String str3 = (String) it2.next();
                            Pattern pattern = c1191z.f10490b;
                            if (pattern == null) {
                                matches = false;
                            } else {
                                matches = pattern.matcher(str3).matches();
                            }
                            if (matches) {
                            }
                        }
                    }
                }
            }
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event was dropped as it matched a string/pattern in ignoredErrors", sentryEvent2.getMessage());
            sentryOptions.getClientReportRecorder().b(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
            return SentryId.EMPTY_ID;
        }
        if (v(sentryEvent2, hint2)) {
            if (iScope != null) {
                i(sentryEvent2, iScope, io.sentry.hints.d.class.isInstance(hint2.get("sentry:typeCheckHint")));
                if (sentryEvent2.getTransaction() == null) {
                    sentryEvent2.setTransaction(iScope.getTransactionName());
                }
                if (sentryEvent2.getFingerprints() == null) {
                    sentryEvent2.setFingerprints(iScope.getFingerprint());
                }
                if (iScope.getLevel() != null) {
                    sentryEvent2.setLevel(iScope.getLevel());
                }
                ISpan span = iScope.getSpan();
                if (sentryEvent2.getContexts().j() == null) {
                    if (span == null) {
                        sentryEvent2.getContexts().x(TransactionContext.b(iScope.getPropagationContext()));
                    } else {
                        sentryEvent2.getContexts().x(span.o());
                    }
                }
                if (sentryEvent2.getContexts().g() == null && (featureFlags = iScope.getFeatureFlags()) != null) {
                    sentryEvent2.getContexts().r(featureFlags);
                }
                sentryEvent2 = r(sentryEvent2, hint2, iScope.getEventProcessors());
            }
            if (sentryEvent2 == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event was dropped by applyScope", new Object[0]);
                return SentryId.EMPTY_ID;
            }
        }
        SentryEvent r6 = r(sentryEvent2, hint2, sentryOptions.getEventProcessors());
        if (r6 != null) {
            SentryOptions.BeforeSendCallback beforeSend = sentryOptions.getBeforeSend();
            if (beforeSend != null) {
                try {
                    io.sentry.util.l a8 = io.sentry.util.m.a();
                    try {
                        r6 = beforeSend.execute(r6, hint2);
                        if (a8 != null) {
                            a8.close();
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    sentryOptions.getLogger().E(SentryLevel.ERROR, "The BeforeSend callback threw an exception. It will be added as breadcrumb and continue.", th);
                    r6 = null;
                }
            }
            if (r6 == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event was dropped by beforeSend", new Object[0]);
                sentryOptions.getClientReportRecorder().b(DiscardReason.BEFORE_SEND, DataCategory.Error);
            }
        }
        SentryEvent sentryEvent3 = r6;
        if (sentryEvent3 != null) {
            try {
                if (sentryOptions.isEnableEventSizeLimiting() && !io.sentry.util.b.a(sentryEvent3, sentryOptions)) {
                    sentryOptions.getLogger().r(SentryLevel.INFO, "Event %s exceeds %d bytes limit. Reducing size by dropping fields.", sentryEvent3.getEventId(), Long.valueOf(SentryOptions.MAX_EVENT_SIZE_BYTES));
                    SentryOptions.OnOversizedEventCallback onOversizedEvent = sentryOptions.getOnOversizedEvent();
                    if (onOversizedEvent != null) {
                        try {
                            execute = onOversizedEvent.execute(sentryEvent3, hint2);
                        } catch (Throwable th2) {
                            sentryOptions.getLogger().E(SentryLevel.ERROR, "The onOversizedEvent callback threw an exception. It will be ignored and automatic reduction will continue.", th2);
                        }
                    }
                    execute = sentryEvent3;
                    List<Breadcrumb> breadcrumbs = execute.getBreadcrumbs();
                    if (breadcrumbs != null && !breadcrumbs.isEmpty()) {
                        execute.setBreadcrumbs(null);
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Removed breadcrumbs to reduce size of event %s", execute.getEventId());
                    }
                    if (!io.sentry.util.b.a(execute, sentryOptions)) {
                        io.sentry.util.b.b(execute, sentryOptions);
                        if (!io.sentry.util.b.a(execute, sentryOptions)) {
                            sentryOptions.getLogger().r(SentryLevel.WARNING, "Event %s still exceeds size limit after reducing all fields. Event may be rejected by server.", sentryEvent3.getEventId());
                        }
                    }
                    sentryEvent3 = execute;
                }
            } catch (Throwable th3) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "An error occurred while limiting event size. Event will be sent as-is.", th3);
            }
        }
        if (sentryEvent3 == null) {
            return SentryId.EMPTY_ID;
        }
        if (iScope != null) {
            session = iScope.withSession(new f3.p(16));
        } else {
            session = null;
        }
        boolean z7 = true;
        if (session != null) {
            if (session.f8715Z != Session.State.Ok) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        if (io.sentry.util.a.u(hint2)) {
            if (iScope != null) {
                withSession = iScope.withSession(new H.Z(this, sentryEvent3, hint2, 6));
                if (sentryOptions.getSampleRate() != null) {
                    a6 = null;
                } else {
                    a6 = io.sentry.util.n.a();
                }
                if (sentryOptions.getSampleRate() != null && a6 != null && sentryOptions.getSampleRate().doubleValue() < a6.c()) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event %s was dropped due to sampling decision.", sentryEvent3.getEventId());
                    sentryOptions.getClientReportRecorder().b(DiscardReason.SAMPLE_RATE, DataCategory.Error);
                    sentryEvent3 = null;
                }
                if (withSession != null) {
                    if (session != null) {
                        Session.State state = withSession.f8715Z;
                        Session.State state2 = Session.State.Crashed;
                        if (state == state2) {
                        }
                        if (withSession.f8711M.get() > 0) {
                        }
                    }
                    z3 = true;
                    if (sentryEvent3 != null && !z3) {
                        sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not sending session update for dropped event as it did not cause the session health to change.", new Object[0]);
                        return SentryId.EMPTY_ID;
                    }
                    sentryId = SentryId.EMPTY_ID;
                    if (sentryEvent3 != null && sentryEvent3.getEventId() != null) {
                        sentryId = sentryEvent3.getEventId();
                    }
                    SentryId sentryId3 = sentryId;
                    boolean isInstance = io.sentry.hints.b.class.isInstance(hint2.get("sentry:typeCheckHint"));
                    if (!io.sentry.hints.d.class.isInstance(hint2.get("sentry:typeCheckHint")) && !io.sentry.android.core.X.class.isInstance(hint2.get("sentry:typeCheckHint"))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (sentryEvent3 != null && !isInstance && !z4 && (sentryEvent3.isErrored() || sentryEvent3.isCrashed())) {
                        beforeErrorSampling = sentryOptions.getSessionReplay().getBeforeErrorSampling();
                        if (beforeErrorSampling != null) {
                            try {
                                a7 = io.sentry.util.m.a();
                            } catch (Throwable th4) {
                                sentryOptions.getLogger().E(SentryLevel.ERROR, "The beforeErrorSampling callback threw an exception. Proceeding with replay capture.", th4);
                            }
                            try {
                                execute2 = beforeErrorSampling.execute(sentryEvent3, hint2);
                                if (a7 != null) {
                                    a7.close();
                                }
                                if (execute2) {
                                    if (iScope != null) {
                                        sentryId2 = iScope.getReplayId();
                                    } else {
                                        sentryId2 = SentryId.EMPTY_ID;
                                    }
                                    SentryId captureReplay = sentryOptions.getReplayController().captureReplay(Boolean.valueOf(sentryEvent3.isCrashed()));
                                    SentryId sentryId4 = SentryId.EMPTY_ID;
                                    SentryId sentryId5 = sentryId2;
                                    if (!captureReplay.equals(sentryId4)) {
                                        sentryId5 = captureReplay;
                                    }
                                    if (iScope != null && !sentryId5.equals(sentryId4) && (transaction3 = iScope.getTransaction()) != null && (c1141b = transaction3.o().f10473f0) != null && !sentryId4.equals(sentryId5)) {
                                        c1141b.f9784a.put("sentry-replay_id", sentryId5.toString());
                                    }
                                }
                            } finally {
                                if (a7 != null) {
                                    try {
                                        a7.close();
                                        throw th;
                                    } catch (Throwable th5) {
                                        th.addSuppressed(th5);
                                    }
                                }
                                throw th;
                            }
                        }
                        execute2 = true;
                        if (execute2) {
                        }
                    }
                    if (sentryEvent3 != null) {
                        try {
                            transaction = sentryEvent3.getTransaction();
                        } catch (io.sentry.exception.c e5) {
                            e = e5;
                            sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing event %s failed.", sentryId3);
                            hint2.set("sentry:captureFailed", Boolean.TRUE);
                            sentryId3 = SentryId.EMPTY_ID;
                            if (iScope != null) {
                            }
                            return sentryId3;
                        } catch (IOException e6) {
                            e = e6;
                            sentryOptions.getLogger().C(SentryLevel.WARNING, e, "Capturing event %s failed.", sentryId3);
                            hint2.set("sentry:captureFailed", Boolean.TRUE);
                            sentryId3 = SentryId.EMPTY_ID;
                            if (iScope != null) {
                            }
                            return sentryId3;
                        }
                    } else {
                        transaction = null;
                    }
                    TraceContext q6 = q(iScope, hint2, sentryEvent3, transaction);
                    if (sentryEvent3 == null) {
                        z7 = false;
                    }
                    if (z7) {
                        list = p(hint2);
                    } else {
                        list = null;
                    }
                    k6 = k(sentryEvent3, list, withSession, q6, null);
                    hint2.clear();
                    if (k6 != null) {
                        sentryId3 = u(k6, hint2);
                    }
                    if (iScope != null && (transaction2 = iScope.getTransaction()) != null && io.sentry.hints.l.class.isInstance(hint2.get("sentry:typeCheckHint"))) {
                        obj = hint2.get("sentry:typeCheckHint");
                        if (!(obj instanceof io.sentry.hints.c)) {
                            ((io.sentry.hints.c) obj).f(transaction2.j());
                            transaction2.k(y1.ABORTED, false, hint2);
                        } else {
                            transaction2.k(y1.ABORTED, false, null);
                        }
                    }
                    return sentryId3;
                }
                z3 = false;
                if (sentryEvent3 != null) {
                }
                sentryId = SentryId.EMPTY_ID;
                if (sentryEvent3 != null) {
                    sentryId = sentryEvent3.getEventId();
                }
                SentryId sentryId32 = sentryId;
                boolean isInstance2 = io.sentry.hints.b.class.isInstance(hint2.get("sentry:typeCheckHint"));
                if (!io.sentry.hints.d.class.isInstance(hint2.get("sentry:typeCheckHint"))) {
                }
                z4 = false;
                if (sentryEvent3 != null) {
                    beforeErrorSampling = sentryOptions.getSessionReplay().getBeforeErrorSampling();
                    if (beforeErrorSampling != null) {
                    }
                    execute2 = true;
                    if (execute2) {
                    }
                }
                if (sentryEvent3 != null) {
                }
                TraceContext q62 = q(iScope, hint2, sentryEvent3, transaction);
                if (sentryEvent3 == null) {
                }
                if (z7) {
                }
                k6 = k(sentryEvent3, list, withSession, q62, null);
                hint2.clear();
                if (k6 != null) {
                }
                if (iScope != null) {
                    obj = hint2.get("sentry:typeCheckHint");
                    if (!(obj instanceof io.sentry.hints.c)) {
                    }
                }
                return sentryId32;
            }
            sentryOptions.getLogger().r(SentryLevel.INFO, "Scope is null on client.captureEvent", new Object[0]);
        }
        withSession = null;
        if (sentryOptions.getSampleRate() != null) {
        }
        if (sentryOptions.getSampleRate() != null) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event %s was dropped due to sampling decision.", sentryEvent3.getEventId());
            sentryOptions.getClientReportRecorder().b(DiscardReason.SAMPLE_RATE, DataCategory.Error);
            sentryEvent3 = null;
        }
        if (withSession != null) {
        }
        z3 = false;
        if (sentryEvent3 != null) {
        }
        sentryId = SentryId.EMPTY_ID;
        if (sentryEvent3 != null) {
        }
        SentryId sentryId322 = sentryId;
        boolean isInstance22 = io.sentry.hints.b.class.isInstance(hint2.get("sentry:typeCheckHint"));
        if (!io.sentry.hints.d.class.isInstance(hint2.get("sentry:typeCheckHint"))) {
        }
        z4 = false;
        if (sentryEvent3 != null) {
        }
        if (sentryEvent3 != null) {
        }
        TraceContext q622 = q(iScope, hint2, sentryEvent3, transaction);
        if (sentryEvent3 == null) {
        }
        if (z7) {
        }
        k6 = k(sentryEvent3, list, withSession, q622, null);
        hint2.clear();
        if (k6 != null) {
        }
        if (iScope != null) {
        }
        return sentryId322;
    }

    public final void i(SentryBaseEvent sentryBaseEvent, IScope iScope, boolean z3) {
        if (iScope != null) {
            if (sentryBaseEvent.getRequest() == null) {
                sentryBaseEvent.setRequest(iScope.getRequest());
            }
            if (sentryBaseEvent.getUser() == null) {
                sentryBaseEvent.setUser(iScope.getUser());
            }
            if (sentryBaseEvent.getTags() == null) {
                sentryBaseEvent.setTags(iScope.getTags());
            } else {
                for (Map.Entry entry : iScope.getTags().entrySet()) {
                    if (!sentryBaseEvent.getTags().containsKey(entry.getKey())) {
                        sentryBaseEvent.getTags().put((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            List<Breadcrumb> breadcrumbs = sentryBaseEvent.getBreadcrumbs();
            if (breadcrumbs != null && !breadcrumbs.isEmpty()) {
                if (!z3) {
                    Queue breadcrumbs2 = iScope.getBreadcrumbs();
                    List<Breadcrumb> breadcrumbs3 = sentryBaseEvent.getBreadcrumbs();
                    if (breadcrumbs3 != null && !breadcrumbs2.isEmpty()) {
                        breadcrumbs3.addAll(breadcrumbs2);
                        Collections.sort(breadcrumbs3, this.f8595d);
                    }
                }
            } else if (!z3) {
                sentryBaseEvent.setBreadcrumbs(new ArrayList(iScope.getBreadcrumbs()));
            }
            if (sentryBaseEvent.getExtras() == null) {
                sentryBaseEvent.setExtras(iScope.getExtras());
            } else {
                for (Map.Entry entry2 : iScope.getExtras().entrySet()) {
                    if (!sentryBaseEvent.getExtras().containsKey(entry2.getKey())) {
                        sentryBaseEvent.getExtras().put((String) entry2.getKey(), entry2.getValue());
                    }
                }
            }
            Contexts contexts = sentryBaseEvent.getContexts();
            for (Map.Entry entry3 : new Contexts(iScope.getContexts()).f10001H.entrySet()) {
                if (!contexts.b(entry3.getKey())) {
                    contexts.l((String) entry3.getKey(), entry3.getValue());
                }
            }
        }
    }

    @Override // io.sentry.ISentryClient
    public final boolean isEnabled() {
        return this.f8592a;
    }

    @Override // io.sentry.ISentryClient
    public final boolean isHealthy() {
        return this.f8594c.isHealthy();
    }

    public final SentryEnvelope j(CheckIn checkIn, TraceContext traceContext) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f8593b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = W0.f8788d;
        io.sentry.util.a.s("ISerializer is required.", serializer);
        io.sentry.util.a.s("CheckIn is required.", checkIn);
        V0.a aVar = new V0.a(25, new M1.G(serializer, 5, checkIn));
        arrayList.add(new W0(new X0(e1.CheckIn, new S0(aVar, 13), "application/json", null, null), new S0(aVar, 15)));
        return new SentryEnvelope(new R0(null, sentryOptions.getSdkVersion(), traceContext), arrayList);
    }

    public final SentryEnvelope k(SentryBaseEvent sentryBaseEvent, List list, Session session, TraceContext traceContext, ProfilingTraceData profilingTraceData) {
        SentryId sentryId;
        ArrayList arrayList = new ArrayList();
        int i6 = 25;
        SentryOptions sentryOptions = this.f8593b;
        if (sentryBaseEvent != null) {
            ISerializer serializer = sentryOptions.getSerializer();
            Charset charset = W0.f8788d;
            io.sentry.util.a.s("ISerializer is required.", serializer);
            V0.a aVar = new V0.a(i6, new M1.G(serializer, 3, sentryBaseEvent));
            arrayList.add(new W0(new X0(e1.resolve(sentryBaseEvent), new S0(aVar, 9), "application/json", null, null), new S0(aVar, 10)));
            sentryId = sentryBaseEvent.getEventId();
        } else {
            sentryId = null;
        }
        if (session != null) {
            arrayList.add(W0.e(sentryOptions.getSerializer(), session));
        }
        if (profilingTraceData != null) {
            long maxTraceFileSize = sentryOptions.getMaxTraceFileSize();
            ISerializer serializer2 = sentryOptions.getSerializer();
            Charset charset2 = W0.f8788d;
            File file = profilingTraceData.f8618H;
            V0.a aVar2 = new V0.a(i6, new U0(file, maxTraceFileSize, profilingTraceData, serializer2));
            arrayList.add(new W0(new X0(e1.Profile, new S0(aVar2, 7), "application-json", file.getName(), null), new S0(aVar2, 8)));
            if (sentryId == null) {
                sentryId = new SentryId(profilingTraceData.f8639p0);
            }
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Attachment attachment = (Attachment) it.next();
                ISerializer serializer3 = sentryOptions.getSerializer();
                ILogger logger = sentryOptions.getLogger();
                long maxAttachmentSize = sentryOptions.getMaxAttachmentSize();
                Charset charset3 = W0.f8788d;
                V0.a aVar3 = new V0.a(i6, new U0(attachment, maxAttachmentSize, serializer3, logger));
                arrayList.add(new W0(new X0(e1.Attachment, new S0(aVar3, 0), attachment.f8470e, attachment.f8469d, attachment.f8471f), new S0(aVar3, 1)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new SentryEnvelope(new R0(sentryId, sentryOptions.getSdkVersion(), traceContext), arrayList);
    }

    public final SentryEnvelope l(h1 h1Var) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f8593b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = W0.f8788d;
        io.sentry.util.a.s("ISerializer is required.", serializer);
        V0.a aVar = new V0.a(25, new M1.G(serializer, 6, h1Var));
        arrayList.add(new W0(new X0(e1.Log, new S0(aVar, 16), "application/vnd.sentry.items.log+json", null, null, null, Integer.valueOf(((List) h1Var.f9915L).size())), new S0(aVar, 17)));
        return new SentryEnvelope(new R0(null, sentryOptions.getSdkVersion(), null), arrayList);
    }

    public final SentryEnvelope m(m1 m1Var) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f8593b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = W0.f8788d;
        io.sentry.util.a.s("ISerializer is required.", serializer);
        V0.a aVar = new V0.a(25, new M1.G(serializer, 8, m1Var));
        arrayList.add(new W0(new X0(e1.TraceMetric, new S0(aVar, 22), "application/vnd.sentry.items.trace-metric+json", null, null, null, Integer.valueOf(m1Var.f9971H.size())), new S0(aVar, 23)));
        return new SentryEnvelope(new R0(null, sentryOptions.getSdkVersion(), null), arrayList);
    }

    public final SentryEnvelope n(final SentryReplayEvent sentryReplayEvent, final ReplayRecording replayRecording, TraceContext traceContext, final boolean z3) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f8593b;
        final ISerializer serializer = sentryOptions.getSerializer();
        final ILogger logger = sentryOptions.getLogger();
        Charset charset = W0.f8788d;
        final File videoFile = sentryReplayEvent.getVideoFile();
        V0.a aVar = new V0.a(25, new Callable() { // from class: io.sentry.V0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ISerializer iSerializer = ISerializer.this;
                SentryReplayEvent sentryReplayEvent2 = sentryReplayEvent;
                File file = videoFile;
                ILogger iLogger = logger;
                boolean z4 = z3;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, W0.f8788d), RecognitionOptions.UPC_A);
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            iSerializer.b(sentryReplayEvent2, bufferedWriter);
                            linkedHashMap.put(e1.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                            byteArrayOutputStream.reset();
                            ReplayRecording replayRecording2 = replayRecording;
                            if (replayRecording2 != null) {
                                iSerializer.b(replayRecording2, bufferedWriter);
                                linkedHashMap.put(e1.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                                byteArrayOutputStream.reset();
                            }
                            if (file != null && file.exists()) {
                                byte[] q6 = io.sentry.util.a.q(file.getPath(), SentryReplayEvent.REPLAY_VIDEO_MAX_SIZE);
                                if (q6.length > 0) {
                                    linkedHashMap.put(e1.ReplayVideo.getItemType(), q6);
                                }
                            }
                            byte[] i6 = W0.i(linkedHashMap);
                            bufferedWriter.close();
                            byteArrayOutputStream.close();
                            if (file != null) {
                                if (z4) {
                                    return i6;
                                }
                            }
                            return i6;
                        } finally {
                        }
                    } catch (Throwable th) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        iLogger.E(SentryLevel.ERROR, "Could not serialize replay recording", th3);
                        if (file != null) {
                            if (z4) {
                                io.sentry.util.a.g(file.getParentFile());
                                return null;
                            }
                            file.delete();
                            return null;
                        }
                        return null;
                    } finally {
                        if (file != null) {
                            if (z4) {
                                io.sentry.util.a.g(file.getParentFile());
                            } else {
                                file.delete();
                            }
                        }
                    }
                }
            }
        });
        arrayList.add(new W0(new X0(e1.ReplayVideo, new S0(aVar, 20), null, null, null), new S0(aVar, 21)));
        return new SentryEnvelope(new R0(sentryReplayEvent.getEventId(), sentryOptions.getSessionReplay().getSdkVersion(), traceContext), arrayList);
    }

    public final SentryEnvelope o(UserFeedback userFeedback) {
        ArrayList arrayList = new ArrayList();
        SentryOptions sentryOptions = this.f8593b;
        ISerializer serializer = sentryOptions.getSerializer();
        Charset charset = W0.f8788d;
        io.sentry.util.a.s("ISerializer is required.", serializer);
        io.sentry.util.a.s("UserFeedback is required.", userFeedback);
        V0.a aVar = new V0.a(25, new M1.G(serializer, 4, userFeedback));
        arrayList.add(new W0(new X0(e1.UserFeedback, new S0(aVar, 11), "application/json", null, null), new S0(aVar, 12)));
        return new SentryEnvelope(new R0(userFeedback.f8773H, sentryOptions.getSdkVersion(), null), arrayList);
    }

    public final TraceContext q(IScope iScope, Hint hint, SentryBaseEvent sentryBaseEvent, String str) {
        String str2;
        boolean isInstance = io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint"));
        SentryOptions sentryOptions = this.f8593b;
        if (isInstance) {
            if (sentryBaseEvent != null) {
                C1141b c1141b = new C1141b(sentryOptions.getLogger());
                w1 j = sentryBaseEvent.getContexts().j();
                if (j != null) {
                    str2 = j.f10461H.toString();
                } else {
                    str2 = null;
                }
                c1141b.d("sentry-trace_id", str2);
                c1141b.d("sentry-public_key", sentryOptions.retrieveParsedDsn().f8501b);
                c1141b.d("sentry-release", sentryBaseEvent.getRelease());
                c1141b.d("sentry-environment", sentryBaseEvent.getEnvironment());
                c1141b.d("sentry-org_id", sentryOptions.getEffectiveOrgId());
                c1141b.d("sentry-transaction", str);
                if (c1141b.f9789f) {
                    c1141b.f9786c = null;
                }
                c1141b.d("sentry-sampled", null);
                if (c1141b.f9789f) {
                    c1141b.f9787d = null;
                }
                Object d6 = sentryBaseEvent.getContexts().d(SentryReplayEvent.JsonKeys.REPLAY_ID);
                if (d6 != null && !d6.toString().equals(SentryId.EMPTY_ID.toString())) {
                    c1141b.d("sentry-replay_id", d6.toString());
                    sentryBaseEvent.getContexts().n(SentryReplayEvent.JsonKeys.REPLAY_ID);
                }
                c1141b.f9789f = false;
                return c1141b.f();
            }
        } else if (iScope != null) {
            ITransaction transaction = iScope.getTransaction();
            if (transaction != null) {
                return transaction.d();
            }
            return iScope.withPropagationContext(new A.h(iScope, 26, sentryOptions)).f8649e.f();
        }
        return null;
    }

    public final SentryEvent r(SentryEvent sentryEvent, Hint hint, List list) {
        SentryOptions sentryOptions = this.f8593b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor eventProcessor = (EventProcessor) it.next();
            try {
                boolean z3 = eventProcessor instanceof io.sentry.android.core.M;
                boolean isInstance = io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint"));
                if (isInstance && z3) {
                    sentryEvent = ((io.sentry.android.core.M) eventProcessor).c(sentryEvent, hint);
                } else if (!isInstance && !z3) {
                    sentryEvent = eventProcessor.c(sentryEvent, hint);
                }
            } catch (Throwable th) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "An exception occurred while processing event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryEvent == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Event was dropped by a processor: %s", eventProcessor.getClass().getName());
                sentryOptions.getClientReportRecorder().b(DiscardReason.EVENT_PROCESSOR, DataCategory.Error);
                break;
            }
        }
        return sentryEvent;
    }

    public final SentryEvent s(SentryEvent sentryEvent, Hint hint, List list) {
        SentryOptions sentryOptions = this.f8593b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor eventProcessor = (EventProcessor) it.next();
            try {
                sentryEvent = eventProcessor.c(sentryEvent, hint);
            } catch (Throwable th) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "An exception occurred while processing feedback event by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryEvent == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Feedback event was dropped by a processor: %s", eventProcessor.getClass().getName());
                sentryOptions.getClientReportRecorder().b(DiscardReason.EVENT_PROCESSOR, DataCategory.Feedback);
                break;
            }
        }
        return sentryEvent;
    }

    public final SentryTransaction t(SentryTransaction sentryTransaction, Hint hint, List list) {
        int size;
        SentryOptions sentryOptions = this.f8593b;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            EventProcessor eventProcessor = (EventProcessor) it.next();
            int size2 = sentryTransaction.f10045Q.size();
            try {
                sentryTransaction = eventProcessor.b(sentryTransaction, hint);
            } catch (Throwable th) {
                sentryOptions.getLogger().C(SentryLevel.ERROR, th, "An exception occurred while processing transaction by processor: %s", eventProcessor.getClass().getName());
            }
            if (sentryTransaction == null) {
                size = 0;
            } else {
                size = sentryTransaction.f10045Q.size();
            }
            if (sentryTransaction == null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Transaction was dropped by a processor: %s", eventProcessor.getClass().getName());
                IClientReportRecorder clientReportRecorder = sentryOptions.getClientReportRecorder();
                DiscardReason discardReason = DiscardReason.EVENT_PROCESSOR;
                clientReportRecorder.b(discardReason, DataCategory.Transaction);
                sentryOptions.getClientReportRecorder().d(discardReason, DataCategory.Span, size2 + 1);
                break;
            }
            if (size < size2) {
                int i6 = size2 - size;
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "%d spans were dropped by a processor: %s", Integer.valueOf(i6), eventProcessor.getClass().getName());
                sentryOptions.getClientReportRecorder().d(DiscardReason.EVENT_PROCESSOR, DataCategory.Span, i6);
            }
        }
        return sentryTransaction;
    }

    public final SentryId u(SentryEnvelope sentryEnvelope, Hint hint) {
        if (io.sentry.util.m.b()) {
            return SentryId.EMPTY_ID;
        }
        SentryOptions sentryOptions = this.f8593b;
        SentryOptions.BeforeEnvelopeCallback beforeEnvelopeCallback = sentryOptions.getBeforeEnvelopeCallback();
        if (beforeEnvelopeCallback != null) {
            try {
                io.sentry.util.l a6 = io.sentry.util.m.a();
                try {
                    beforeEnvelopeCallback.execute(sentryEnvelope, hint);
                    if (a6 != null) {
                        a6.close();
                    }
                } finally {
                }
            } catch (Throwable th) {
                sentryOptions.getLogger().E(SentryLevel.ERROR, "The BeforeEnvelope callback threw an exception.", th);
            }
        }
        C1149d1.d().c(sentryOptions.getLogger());
        io.sentry.transport.f fVar = this.f8594c;
        if (hint == null) {
            fVar.getClass();
            fVar.A(sentryEnvelope, new Hint());
        } else {
            fVar.A(sentryEnvelope, hint);
        }
        SentryId sentryId = sentryEnvelope.f8665a.f8651H;
        if (sentryId == null) {
            return SentryId.EMPTY_ID;
        }
        return sentryId;
    }

    public final boolean v(SentryBaseEvent sentryBaseEvent, Hint hint) {
        if (io.sentry.util.a.u(hint)) {
            return true;
        }
        this.f8593b.getLogger().r(SentryLevel.DEBUG, "Event was cached so not applying scope: %s", sentryBaseEvent.getEventId());
        return false;
    }
}
