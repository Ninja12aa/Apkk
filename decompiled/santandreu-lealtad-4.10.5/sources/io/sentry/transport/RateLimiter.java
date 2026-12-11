package io.sentry.transport;

import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.ISentryLifecycleToken;
import io.sentry.SentryEnvelope;
import io.sentry.SentryEnvelopeItem;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.clientreport.DiscardReason;
import io.sentry.hints.DiskFlushNotification;
import io.sentry.hints.Retryable;
import io.sentry.hints.SubmissionResult;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.HintUtils;
import io.sentry.util.StringUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes4.dex */
public final class RateLimiter implements Closeable {
    private static final int HTTP_RETRY_AFTER_DEFAULT_DELAY_MILLIS = 60000;
    private final ICurrentDateProvider currentDateProvider;
    private final AutoClosableReentrantLock notifyFuturesLock;
    private final List<Future<?>> notifyObserversFutures;
    private final SentryOptions options;
    private final List<IRateLimitObserver> rateLimitObservers;
    private final Map<DataCategory, Date> sentryRetryAfterLimit;

    public interface IRateLimitObserver {
        void onRateLimitChanged(RateLimiter rateLimiter);
    }

    public RateLimiter(ICurrentDateProvider iCurrentDateProvider, SentryOptions sentryOptions) {
        this.sentryRetryAfterLimit = new ConcurrentHashMap();
        this.rateLimitObservers = new CopyOnWriteArrayList();
        this.notifyObserversFutures = new ArrayList();
        this.notifyFuturesLock = new AutoClosableReentrantLock();
        this.currentDateProvider = iCurrentDateProvider;
        this.options = sentryOptions;
    }

    public RateLimiter(SentryOptions sentryOptions) {
        this(CurrentDateProvider.getInstance(), sentryOptions);
    }

    public SentryEnvelope filter(SentryEnvelope sentryEnvelope, Hint hint) {
        ArrayList arrayList = null;
        for (SentryEnvelopeItem sentryEnvelopeItem : sentryEnvelope.getItems()) {
            if (isRetryAfter(sentryEnvelopeItem.getHeader().getType().getItemType())) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(sentryEnvelopeItem);
                this.options.getClientReportRecorder().recordLostEnvelopeItem(DiscardReason.RATELIMIT_BACKOFF, sentryEnvelopeItem);
            }
        }
        if (arrayList == null) {
            return sentryEnvelope;
        }
        this.options.getLogger().log(SentryLevel.WARNING, "%d envelope items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
        ArrayList arrayList2 = new ArrayList();
        for (SentryEnvelopeItem sentryEnvelopeItem2 : sentryEnvelope.getItems()) {
            if (!arrayList.contains(sentryEnvelopeItem2)) {
                arrayList2.add(sentryEnvelopeItem2);
            }
        }
        if (arrayList2.isEmpty()) {
            this.options.getLogger().log(SentryLevel.WARNING, "Envelope discarded due all items rate limited.", new Object[0]);
            markHintWhenSendingFailed(hint, false);
            return null;
        }
        return new SentryEnvelope(sentryEnvelope.getHeader(), arrayList2);
    }

    public boolean isActiveForCategory(DataCategory dataCategory) {
        Date date;
        Date date2 = new Date(this.currentDateProvider.getCurrentTimeMillis());
        Date date3 = this.sentryRetryAfterLimit.get(DataCategory.All);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (DataCategory.Unknown.equals(dataCategory) || (date = this.sentryRetryAfterLimit.get(dataCategory)) == null) {
            return false;
        }
        return !date2.after(date);
    }

    public boolean isAnyRateLimitActive() {
        Date date = new Date(this.currentDateProvider.getCurrentTimeMillis());
        Iterator<DataCategory> it = this.sentryRetryAfterLimit.keySet().iterator();
        while (it.hasNext()) {
            Date date2 = this.sentryRetryAfterLimit.get(it.next());
            if (date2 != null && !date.after(date2)) {
                return true;
            }
        }
        return false;
    }

    private void markHintWhenSendingFailed(Hint hint, final boolean z) {
        HintUtils.runIfHasType(hint, SubmissionResult.class, new HintUtils.SentryConsumer() { // from class: io.sentry.transport.RateLimiter$$ExternalSyntheticLambda0
            @Override // io.sentry.util.HintUtils.SentryConsumer
            public final void accept(Object obj) {
                ((SubmissionResult) obj).setResult(false);
            }
        });
        HintUtils.runIfHasType(hint, Retryable.class, new HintUtils.SentryConsumer() { // from class: io.sentry.transport.RateLimiter$$ExternalSyntheticLambda1
            @Override // io.sentry.util.HintUtils.SentryConsumer
            public final void accept(Object obj) {
                ((Retryable) obj).setRetry(z);
            }
        });
        HintUtils.runIfHasType(hint, DiskFlushNotification.class, new HintUtils.SentryConsumer() { // from class: io.sentry.transport.RateLimiter$$ExternalSyntheticLambda2
            @Override // io.sentry.util.HintUtils.SentryConsumer
            public final void accept(Object obj) {
                RateLimiter.this.m1866xc3679093((DiskFlushNotification) obj);
            }
        });
    }

    /* renamed from: lambda$markHintWhenSendingFailed$2$io-sentry-transport-RateLimiter, reason: not valid java name */
    /* synthetic */ void m1866xc3679093(DiskFlushNotification diskFlushNotification) {
        diskFlushNotification.markFlushed();
        this.options.getLogger().log(SentryLevel.DEBUG, "Disk flush envelope fired due to rate limit", new Object[0]);
    }

    private boolean isRetryAfter(String str) {
        Iterator<DataCategory> it = getCategoryFromItemType(str).iterator();
        while (it.hasNext()) {
            if (isActiveForCategory(it.next())) {
                return true;
            }
        }
        return false;
    }

    private List<DataCategory> getCategoryFromItemType(String str) {
        str.hashCode();
        switch (str) {
            case "attachment":
                return Collections.singletonList(DataCategory.Attachment);
            case "replay_video":
                return Collections.singletonList(DataCategory.Replay);
            case "profile_chunk":
                return Arrays.asList(DataCategory.ProfileChunkUi, DataCategory.ProfileChunk);
            case "profile":
                return Collections.singletonList(DataCategory.Profile);
            case "feedback":
                return Collections.singletonList(DataCategory.Feedback);
            case "log":
                return Arrays.asList(DataCategory.LogItem, DataCategory.LogByte);
            case "span":
                return Collections.singletonList(DataCategory.Span);
            case "event":
                return Collections.singletonList(DataCategory.Error);
            case "trace_metric":
                return Arrays.asList(DataCategory.TraceMetric, DataCategory.TraceMetricByte);
            case "check_in":
                return Collections.singletonList(DataCategory.Monitor);
            case "session":
                return Collections.singletonList(DataCategory.Session);
            case "transaction":
                return Collections.singletonList(DataCategory.Transaction);
            default:
                return Collections.singletonList(DataCategory.Unknown);
        }
    }

    public void updateRetryAfterLimits(String str, String str2, int i) {
        if (str == null) {
            if (i == 429) {
                long parseRetryAfterOrDefault = parseRetryAfterOrDefault(str2);
                applyRetryAfterOnlyIfLonger(DataCategory.All, new Date(this.currentDateProvider.getCurrentTimeMillis() + parseRetryAfterOrDefault), parseRetryAfterOrDefault);
                return;
            }
            return;
        }
        int i2 = -1;
        String[] split = str.split(",", -1);
        int length = split.length;
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            String[] split2 = split[i4].replace(" ", "").split(":", i2);
            if (split2.length > 0) {
                long parseRetryAfterOrDefault2 = parseRetryAfterOrDefault(split2[i3]);
                if (split2.length > 1) {
                    String str3 = split2[1];
                    Date date = new Date(this.currentDateProvider.getCurrentTimeMillis() + parseRetryAfterOrDefault2);
                    if (str3 != null && !str3.isEmpty()) {
                        String[] split3 = str3.split(";", i2);
                        int length2 = split3.length;
                        for (int i5 = i3; i5 < length2; i5++) {
                            String str4 = split3[i5];
                            DataCategory dataCategory = DataCategory.Unknown;
                            try {
                                String camelCase = StringUtils.camelCase(str4);
                                if (camelCase != null) {
                                    dataCategory = DataCategory.valueOf(camelCase);
                                } else {
                                    this.options.getLogger().log(SentryLevel.ERROR, "Couldn't capitalize: %s", str4);
                                }
                            } catch (IllegalArgumentException e) {
                                this.options.getLogger().log(SentryLevel.INFO, e, "Unknown category: %s", str4);
                            }
                            if (!DataCategory.Unknown.equals(dataCategory)) {
                                applyRetryAfterOnlyIfLonger(dataCategory, date, parseRetryAfterOrDefault2);
                            }
                        }
                    } else {
                        applyRetryAfterOnlyIfLonger(DataCategory.All, date, parseRetryAfterOrDefault2);
                    }
                }
            }
            i4++;
            i2 = -1;
            i3 = 0;
        }
    }

    private void applyRetryAfterOnlyIfLonger(DataCategory dataCategory, Date date, long j) {
        Date date2 = this.sentryRetryAfterLimit.get(dataCategory);
        if (date2 == null || date.after(date2)) {
            this.sentryRetryAfterLimit.put(dataCategory, date);
            notifyRateLimitObservers();
            ISentryLifecycleToken acquire = this.notifyFuturesLock.acquire();
            try {
                Iterator<Future<?>> it = this.notifyObserversFutures.iterator();
                while (it.hasNext()) {
                    if (it.next().isDone()) {
                        it.remove();
                    }
                }
                try {
                    this.notifyObserversFutures.add(this.options.getTimerExecutorService().schedule(new Runnable() { // from class: io.sentry.transport.RateLimiter$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            RateLimiter.this.notifyRateLimitObservers();
                        }
                    }, j));
                } catch (RejectedExecutionException e) {
                    this.options.getLogger().log(SentryLevel.WARNING, "Failed to schedule rate limit lifted notification.", e);
                }
                if (acquire != null) {
                    acquire.close();
                }
            } catch (Throwable th) {
                if (acquire != null) {
                    try {
                        acquire.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    private long parseRetryAfterOrDefault(String str) {
        if (str == null) {
            return 60000L;
        }
        try {
            return (long) (Double.parseDouble(str) * 1000.0d);
        } catch (NumberFormatException unused) {
            return 60000L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRateLimitObservers() {
        Iterator<IRateLimitObserver> it = this.rateLimitObservers.iterator();
        while (it.hasNext()) {
            it.next().onRateLimitChanged(this);
        }
    }

    public void addRateLimitObserver(IRateLimitObserver iRateLimitObserver) {
        this.rateLimitObservers.add(iRateLimitObserver);
    }

    public void removeRateLimitObserver(IRateLimitObserver iRateLimitObserver) {
        this.rateLimitObservers.remove(iRateLimitObserver);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        ISentryLifecycleToken acquire = this.notifyFuturesLock.acquire();
        try {
            Iterator<Future<?>> it = this.notifyObserversFutures.iterator();
            while (it.hasNext()) {
                it.next().cancel(false);
            }
            this.notifyObserversFutures.clear();
            if (acquire != null) {
                acquire.close();
            }
            this.rateLimitObservers.clear();
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
