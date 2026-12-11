package io.sentry.android.core;

import android.os.SystemClock;
import io.sentry.CompositePerformanceCollector;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IContinuousProfiler;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.ISentryLifecycleToken;
import io.sentry.NoOpScopes;
import io.sentry.PerformanceCollectionData;
import io.sentry.ProfileChunk;
import io.sentry.ProfileLifecycle;
import io.sentry.Sentry;
import io.sentry.SentryDate;
import io.sentry.SentryLevel;
import io.sentry.SentryNanotimeDate;
import io.sentry.SentryOptions;
import io.sentry.TracesSampler;
import io.sentry.android.core.internal.profiling.ChunkRecord;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.profilemeasurements.ProfileMeasurement;
import io.sentry.profilemeasurements.ProfileMeasurementValue;
import io.sentry.profiling.ProfileRecordingState;
import io.sentry.protocol.SentryId;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import io.sentry.util.SentryRandom;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* loaded from: classes4.dex */
public class PerfettoContinuousProfiler implements IContinuousProfiler, RateLimiter.IRateLimitObserver {
    private static final String EXECUTOR_THREAD_NAME_PREFIX = "SentryExecutorServiceThreadFactory";
    private static final long MAX_CHUNK_DURATION_MILLIS = 60000;
    static final int MAX_CHUNK_HISTORY_SIZE = 10;
    private final ChunkMeasurementCollector chunkMeasurements;
    private final LazyEvaluator.Evaluator<ISentryExecutorService> executorServiceSupplier;
    private final ILogger logger;
    private final Supplier<PerfettoProfiler> perfettoProfilerFactory;
    private CompositePerformanceCollector performanceCollector;
    private IScopes scopes;
    private Future<?> stopFuture;
    private PerfettoProfiler perfettoProfiler = null;
    private boolean isRunning = false;
    private SentryId profilerId = SentryId.EMPTY_ID;
    private SentryId chunkId = SentryId.EMPTY_ID;
    private final AtomicBoolean isClosed = new AtomicBoolean(false);
    private SentryDate startProfileChunkTimestamp = new SentryNanotimeDate();
    private boolean shouldSample = true;
    private boolean shouldStop = false;
    private boolean isSampled = false;
    private int activeTraceCount = 0;
    private final AutoClosableReentrantLock lock = new AutoClosableReentrantLock();
    private final ArrayDeque<ChunkRecord> chunkHistory = new ArrayDeque<>(10);
    private final AutoClosableReentrantLock chunkHistoryLock = new AutoClosableReentrantLock();

    public PerfettoContinuousProfiler(ILogger iLogger, SentryFrameMetricsCollector sentryFrameMetricsCollector, LazyEvaluator.Evaluator<ISentryExecutorService> evaluator, Supplier<PerfettoProfiler> supplier) {
        this.logger = iLogger;
        this.chunkMeasurements = new ChunkMeasurementCollector(sentryFrameMetricsCollector);
        this.executorServiceSupplier = evaluator;
        this.perfettoProfilerFactory = supplier;
    }

    @Override // io.sentry.IContinuousProfiler
    public void startProfiler(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            if (this.shouldSample) {
                this.isSampled = tracesSampler.sampleSessionProfile(SentryRandom.current().nextDouble());
                this.shouldSample = false;
            }
            if (!this.isSampled) {
                this.logger.log(SentryLevel.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                if (acquire != null) {
                    acquire.close();
                    return;
                }
                return;
            }
            int i = AnonymousClass1.$SwitchMap$io$sentry$ProfileLifecycle[profileLifecycle.ordinal()];
            if (i == 1) {
                this.activeTraceCount = Math.max(0, this.activeTraceCount) + 1;
            } else if (i == 2 && isRunning()) {
                this.logger.log(SentryLevel.WARNING, "Unexpected call to startProfiler(MANUAL) while profiler already running. Skipping.", new Object[0]);
                if (acquire != null) {
                    acquire.close();
                    return;
                }
                return;
            }
            if (!isRunning()) {
                this.logger.log(SentryLevel.DEBUG, "Started Profiler.", new Object[0]);
                this.shouldStop = false;
                startInternal();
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

    /* renamed from: io.sentry.android.core.PerfettoContinuousProfiler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$sentry$ProfileLifecycle;

        static {
            int[] iArr = new int[ProfileLifecycle.values().length];
            $SwitchMap$io$sentry$ProfileLifecycle = iArr;
            try {
                iArr[ProfileLifecycle.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$sentry$ProfileLifecycle[ProfileLifecycle.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // io.sentry.IContinuousProfiler
    public void stopProfiler(ProfileLifecycle profileLifecycle) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            int i = AnonymousClass1.$SwitchMap$io$sentry$ProfileLifecycle[profileLifecycle.ordinal()];
            if (i == 1) {
                int i2 = this.activeTraceCount - 1;
                this.activeTraceCount = i2;
                int max = Math.max(0, i2);
                this.activeTraceCount = max;
                if (max > 0) {
                    if (acquire != null) {
                        acquire.close();
                        return;
                    }
                    return;
                }
                this.shouldStop = true;
            } else if (i == 2) {
                this.shouldStop = true;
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

    @Override // io.sentry.transport.RateLimiter.IRateLimitObserver
    public void onRateLimitChanged(RateLimiter rateLimiter) {
        if (rateLimiter.isActiveForCategory(DataCategory.All) || rateLimiter.isActiveForCategory(DataCategory.ProfileChunkUi)) {
            ISentryLifecycleToken acquire = this.lock.acquire();
            try {
                this.logger.log(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                stopInternal(false);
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

    @Override // io.sentry.IContinuousProfiler
    public void close(boolean z) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            this.activeTraceCount = 0;
            this.shouldStop = true;
            if (z) {
                this.isClosed.set(true);
                stopInternal(false);
                markLastChunkNotRecordedIfUnknown();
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

    @Override // io.sentry.IContinuousProfiler
    public SentryId getProfilerId() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            SentryId sentryId = this.profilerId;
            if (acquire != null) {
                acquire.close();
            }
            return sentryId;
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

    @Override // io.sentry.IContinuousProfiler
    public SentryId getChunkId() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            SentryId sentryId = this.chunkId;
            if (acquire != null) {
                acquire.close();
            }
            return sentryId;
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

    @Override // io.sentry.IContinuousProfiler
    public boolean isRunning() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            boolean z = this.isRunning;
            if (acquire != null) {
                acquire.close();
            }
            return z;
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

    @Override // io.sentry.IContinuousProfiler
    public ProfileRecordingState getProfileRecordingState(SentryId sentryId, SentryDate sentryDate, SentryDate sentryDate2) {
        ISentryLifecycleToken acquire = this.chunkHistoryLock.acquire();
        try {
            Iterator<ChunkRecord> it = this.chunkHistory.iterator();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                ChunkRecord next = it.next();
                if (next.getProfilerId().equals(sentryId) && next.overlaps(sentryDate, sentryDate2)) {
                    ProfileRecordingState recordingState = next.getRecordingState();
                    if (recordingState == ProfileRecordingState.RECORDED) {
                        ProfileRecordingState profileRecordingState = ProfileRecordingState.RECORDED;
                        if (acquire != null) {
                            acquire.close();
                        }
                        return profileRecordingState;
                    }
                    if (recordingState == ProfileRecordingState.UNKNOWN) {
                        z = true;
                    } else {
                        z2 = true;
                    }
                }
            }
            if (z) {
                ProfileRecordingState profileRecordingState2 = ProfileRecordingState.UNKNOWN;
                if (acquire != null) {
                    acquire.close();
                }
                return profileRecordingState2;
            }
            if (z2) {
                ProfileRecordingState profileRecordingState3 = ProfileRecordingState.NOT_RECORDED;
                if (acquire != null) {
                    acquire.close();
                }
                return profileRecordingState3;
            }
            ProfileRecordingState profileRecordingState4 = ProfileRecordingState.UNKNOWN;
            if (acquire != null) {
                acquire.close();
            }
            return profileRecordingState4;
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

    private void markLastChunkNotRecordedIfUnknown() {
        ISentryLifecycleToken acquire = this.chunkHistoryLock.acquire();
        try {
            ChunkRecord peekLast = this.chunkHistory.peekLast();
            if (peekLast != null && peekLast.getRecordingState() == ProfileRecordingState.UNKNOWN) {
                peekLast.setRecordingState(ProfileRecordingState.NOT_RECORDED);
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

    private void addChunkRecord(ChunkRecord chunkRecord) {
        ISentryLifecycleToken acquire = this.chunkHistoryLock.acquire();
        try {
            if (this.chunkHistory.size() == 10) {
                this.chunkHistory.removeFirst();
            }
            this.chunkHistory.addLast(chunkRecord);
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

    private void removeChunkRecord(ChunkRecord chunkRecord) {
        ISentryLifecycleToken acquire = this.chunkHistoryLock.acquire();
        try {
            this.chunkHistory.remove(chunkRecord);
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

    private ChunkRecord endChunkRecord(SentryDate sentryDate) {
        ISentryLifecycleToken acquire = this.chunkHistoryLock.acquire();
        try {
            ChunkRecord peekLast = this.chunkHistory.peekLast();
            if (peekLast != null && !peekLast.hasEnded()) {
                peekLast.setEndTimestamp(sentryDate);
                if (acquire != null) {
                    acquire.close();
                }
                return peekLast;
            }
            if (acquire != null) {
                acquire.close();
            }
            return null;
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

    private IScopes resolveScopes() {
        IScopes iScopes = this.scopes;
        if (iScopes != null && iScopes != NoOpScopes.getInstance()) {
            return this.scopes;
        }
        IScopes currentScopes = Sentry.getCurrentScopes();
        if (currentScopes == NoOpScopes.getInstance()) {
            this.logger.log(SentryLevel.ERROR, "PerfettoContinuousProfiler: scopes not available. This is unexpected.", new Object[0]);
            return currentScopes;
        }
        this.scopes = currentScopes;
        this.performanceCollector = currentScopes.getOptions().getCompositePerformanceCollector();
        RateLimiter rateLimiter = currentScopes.getRateLimiter();
        if (rateLimiter != null) {
            rateLimiter.addRateLimitObserver(this);
        }
        return this.scopes;
    }

    private void startInternal() {
        IScopes resolveScopes = resolveScopes();
        RateLimiter rateLimiter = resolveScopes.getRateLimiter();
        if (rateLimiter != null && (rateLimiter.isActiveForCategory(DataCategory.All) || rateLimiter.isActiveForCategory(DataCategory.ProfileChunkUi))) {
            this.logger.log(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            stopInternal(false);
            return;
        }
        if (resolveScopes.getOptions().getConnectionStatusProvider().getConnectionStatus() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
            this.logger.log(SentryLevel.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
            stopInternal(false);
            return;
        }
        this.startProfileChunkTimestamp = resolveScopes.getOptions().getDateProvider().now();
        PerfettoProfiler perfettoProfiler = this.perfettoProfilerFactory.get();
        this.perfettoProfiler = perfettoProfiler;
        if (perfettoProfiler == null) {
            return;
        }
        if (SentryId.EMPTY_ID.equals(this.profilerId)) {
            this.profilerId = new SentryId();
        }
        ChunkRecord chunkRecord = new ChunkRecord(this.profilerId, this.startProfileChunkTimestamp);
        addChunkRecord(chunkRecord);
        if (!this.perfettoProfiler.start(chunkRecord, 60000L)) {
            removeChunkRecord(chunkRecord);
            this.profilerId = SentryId.EMPTY_ID;
            this.chunkId = SentryId.EMPTY_ID;
            this.logger.log(SentryLevel.ERROR, "Failed to start Perfetto profiling.", new Object[0]);
            return;
        }
        this.isRunning = true;
        if (this.chunkId.equals(SentryId.EMPTY_ID)) {
            this.chunkId = new SentryId();
        }
        this.chunkMeasurements.start(this.performanceCollector, this.chunkId.toString());
        try {
            this.stopFuture = this.executorServiceSupplier.evaluate().schedule(new Runnable() { // from class: io.sentry.android.core.PerfettoContinuousProfiler$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PerfettoContinuousProfiler.this.m1778xb1a85e9e();
                }
            }, 60000L);
        } catch (RejectedExecutionException e) {
            this.logger.log(SentryLevel.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e);
            this.shouldStop = true;
        }
    }

    /* renamed from: lambda$startInternal$0$io-sentry-android-core-PerfettoContinuousProfiler, reason: not valid java name */
    /* synthetic */ void m1778xb1a85e9e() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            stopInternal(true);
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

    private void stopInternal(boolean z) {
        PerfettoProfiler perfettoProfiler = this.perfettoProfiler;
        Future<?> future = this.stopFuture;
        boolean z2 = false;
        if (future != null) {
            future.cancel(false);
        }
        if (perfettoProfiler == null || !this.isRunning) {
            this.profilerId = SentryId.EMPTY_ID;
            this.chunkId = SentryId.EMPTY_ID;
            return;
        }
        final IScopes resolveScopes = resolveScopes();
        final SentryOptions options = resolveScopes.getOptions();
        final Map<String, ProfileMeasurement> stop = this.chunkMeasurements.stop();
        final SentryId sentryId = this.profilerId;
        final SentryId sentryId2 = this.chunkId;
        final SentryDate sentryDate = this.startProfileChunkTimestamp;
        final ChunkRecord endChunkRecord = endChunkRecord(options.getDateProvider().now());
        this.isRunning = false;
        this.perfettoProfiler = null;
        this.chunkId = SentryId.EMPTY_ID;
        if (!z || this.shouldStop) {
            this.profilerId = SentryId.EMPTY_ID;
        }
        if (z && !this.shouldStop) {
            z2 = true;
        }
        final boolean z3 = z2;
        perfettoProfiler.endAndCollect(new Consumer() { // from class: io.sentry.android.core.PerfettoContinuousProfiler$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                PerfettoContinuousProfiler.this.m1779xce662d9(sentryId, sentryId2, endChunkRecord, stop, sentryDate, z3, resolveScopes, options, (File) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onChunkCollected, reason: merged with bridge method [inline-methods] */
    public void m1779xce662d9(File file, SentryId sentryId, SentryId sentryId2, ChunkRecord chunkRecord, Map<String, ProfileMeasurement> map, SentryDate sentryDate, boolean z, IScopes iScopes, SentryOptions sentryOptions) {
        ProfileRecordingState profileRecordingState;
        if (chunkRecord != null) {
            if (file != null && !this.isClosed.get()) {
                profileRecordingState = ProfileRecordingState.RECORDED;
            } else {
                profileRecordingState = ProfileRecordingState.NOT_RECORDED;
            }
            chunkRecord.setRecordingState(profileRecordingState);
        }
        if (file == null) {
            this.logger.log(SentryLevel.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
        } else {
            ProfileChunk.Builder builder = new ProfileChunk.Builder(sentryId, sentryId2, map, file, sentryDate, "android");
            builder.setContentType(ProfileChunk.CONTENT_TYPE_PERFETTO);
            sendChunk(builder, iScopes, sentryOptions);
        }
        if (z) {
            ISentryLifecycleToken acquire = this.lock.acquire();
            try {
                if (!this.isRunning && !this.isClosed.get() && !this.shouldStop) {
                    this.logger.log(SentryLevel.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                    startInternal();
                    if (acquire != null) {
                        acquire.close();
                        return;
                    }
                    return;
                }
                this.logger.log(SentryLevel.DEBUG, "Profile chunk finished, but profiler was already restarted, closed or stopped. Skipping.", new Object[0]);
                if (acquire != null) {
                    acquire.close();
                }
            } finally {
            }
        } else {
            this.logger.log(SentryLevel.DEBUG, "Profile chunk finished.", new Object[0]);
        }
    }

    @Override // io.sentry.IContinuousProfiler
    public void reevaluateSampling() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            this.shouldSample = true;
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

    private void sendChunk(final ProfileChunk.Builder builder, final IScopes iScopes, final SentryOptions sentryOptions) {
        Runnable runnable = new Runnable() { // from class: io.sentry.android.core.PerfettoContinuousProfiler$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PerfettoContinuousProfiler.this.m1777x81ed9726(iScopes, builder, sentryOptions);
            }
        };
        try {
            if (Thread.currentThread().getName().startsWith(EXECUTOR_THREAD_NAME_PREFIX)) {
                runnable.run();
            } else {
                this.executorServiceSupplier.evaluate().submit(runnable);
            }
        } catch (Throwable th) {
            sentryOptions.getLogger().log(SentryLevel.DEBUG, "Failed to send profile chunk.", th);
        }
    }

    /* renamed from: lambda$sendChunk$2$io-sentry-android-core-PerfettoContinuousProfiler, reason: not valid java name */
    /* synthetic */ void m1777x81ed9726(IScopes iScopes, ProfileChunk.Builder builder, SentryOptions sentryOptions) {
        if (this.isClosed.get()) {
            return;
        }
        iScopes.captureProfileChunk(builder.build(sentryOptions));
    }

    static class ChunkMeasurementCollector {
        private final SentryFrameMetricsCollector frameMetricsCollector;
        private String frameMetricsListenerId = null;
        private CompositePerformanceCollector performanceCollector = null;
        private String chunkId = null;
        private final ConcurrentLinkedDeque<ProfileMeasurementValue> slowFrameRenderMeasurements = new ConcurrentLinkedDeque<>();
        private final ConcurrentLinkedDeque<ProfileMeasurementValue> frozenFrameRenderMeasurements = new ConcurrentLinkedDeque<>();
        private final ConcurrentLinkedDeque<ProfileMeasurementValue> screenFrameRateMeasurements = new ConcurrentLinkedDeque<>();
        private long profileStartElapsedRealtimeNanos = 0;

        ChunkMeasurementCollector(SentryFrameMetricsCollector sentryFrameMetricsCollector) {
            this.frameMetricsCollector = sentryFrameMetricsCollector;
        }

        void start(CompositePerformanceCollector compositePerformanceCollector, String str) {
            this.performanceCollector = compositePerformanceCollector;
            this.chunkId = str;
            this.profileStartElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            this.slowFrameRenderMeasurements.clear();
            this.frozenFrameRenderMeasurements.clear();
            this.screenFrameRateMeasurements.clear();
            this.frameMetricsListenerId = this.frameMetricsCollector.startCollection(new SentryFrameMetricsCollector.FrameMetricsCollectorListener() { // from class: io.sentry.android.core.PerfettoContinuousProfiler.ChunkMeasurementCollector.1
                float lastRefreshRate = 0.0f;

                @Override // io.sentry.android.core.internal.util.SentryFrameMetricsCollector.FrameMetricsCollectorListener
                public void onFrameMetricCollected(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
                    long nanoTimestamp = new SentryNanotimeDate().nanoTimestamp();
                    long nanoTime = ((j2 - System.nanoTime()) + SystemClock.elapsedRealtimeNanos()) - ChunkMeasurementCollector.this.profileStartElapsedRealtimeNanos;
                    if (nanoTime < 0) {
                        return;
                    }
                    if (z2) {
                        ChunkMeasurementCollector.this.frozenFrameRenderMeasurements.addLast(new ProfileMeasurementValue(Long.valueOf(nanoTime), Long.valueOf(j3), nanoTimestamp));
                    } else if (z) {
                        ChunkMeasurementCollector.this.slowFrameRenderMeasurements.addLast(new ProfileMeasurementValue(Long.valueOf(nanoTime), Long.valueOf(j3), nanoTimestamp));
                    }
                    if (f != this.lastRefreshRate) {
                        this.lastRefreshRate = f;
                        ChunkMeasurementCollector.this.screenFrameRateMeasurements.addLast(new ProfileMeasurementValue(Long.valueOf(nanoTime), Float.valueOf(f), nanoTimestamp));
                    }
                }
            });
            if (compositePerformanceCollector != null) {
                compositePerformanceCollector.start(str);
            }
        }

        Map<String, ProfileMeasurement> stop() {
            String str;
            HashMap hashMap = new HashMap();
            this.frameMetricsCollector.stopCollection(this.frameMetricsListenerId);
            this.frameMetricsListenerId = null;
            addFrameDataToMeasurements(hashMap);
            CompositePerformanceCollector compositePerformanceCollector = this.performanceCollector;
            if (compositePerformanceCollector != null && (str = this.chunkId) != null) {
                addPerformanceDataToMeasurements(compositePerformanceCollector.stop(str), hashMap, TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis()), SystemClock.elapsedRealtimeNanos(), this.profileStartElapsedRealtimeNanos);
            }
            this.performanceCollector = null;
            this.chunkId = null;
            return hashMap;
        }

        private void addFrameDataToMeasurements(Map<String, ProfileMeasurement> map) {
            if (!this.slowFrameRenderMeasurements.isEmpty()) {
                map.put(ProfileMeasurement.ID_SLOW_FRAME_RENDERS, new ProfileMeasurement("nanosecond", new ArrayList(this.slowFrameRenderMeasurements)));
            }
            if (!this.frozenFrameRenderMeasurements.isEmpty()) {
                map.put(ProfileMeasurement.ID_FROZEN_FRAME_RENDERS, new ProfileMeasurement("nanosecond", new ArrayList(this.frozenFrameRenderMeasurements)));
            }
            if (this.screenFrameRateMeasurements.isEmpty()) {
                return;
            }
            map.put(ProfileMeasurement.ID_SCREEN_FRAME_RATES, new ProfileMeasurement(ProfileMeasurement.UNIT_HZ, new ArrayList(this.screenFrameRateMeasurements)));
        }

        private static void addPerformanceDataToMeasurements(List<PerformanceCollectionData> list, Map<String, ProfileMeasurement> map, long j, long j2, long j3) {
            if (list == null || list.isEmpty()) {
                return;
            }
            ArrayDeque arrayDeque = new ArrayDeque(list.size());
            ArrayDeque arrayDeque2 = new ArrayDeque(list.size());
            ArrayDeque arrayDeque3 = new ArrayDeque(list.size());
            synchronized (list) {
                for (PerformanceCollectionData performanceCollectionData : list) {
                    long nanoTimestamp = performanceCollectionData.getNanoTimestamp();
                    long j4 = (j2 - (j - nanoTimestamp)) - j3;
                    if (performanceCollectionData.hasCpuUsagePercentage()) {
                        arrayDeque.addLast(new ProfileMeasurementValue(Long.valueOf(j4), Double.valueOf(performanceCollectionData.getCpuUsagePercentage()), nanoTimestamp));
                    }
                    if (performanceCollectionData.hasUsedHeapMemory()) {
                        arrayDeque2.addLast(new ProfileMeasurementValue(Long.valueOf(j4), Long.valueOf(performanceCollectionData.getUsedHeapMemory()), nanoTimestamp));
                    }
                    if (performanceCollectionData.hasUsedNativeMemory()) {
                        arrayDeque3.addLast(new ProfileMeasurementValue(Long.valueOf(j4), Long.valueOf(performanceCollectionData.getUsedNativeMemory()), nanoTimestamp));
                    }
                }
            }
            if (!arrayDeque.isEmpty()) {
                map.put(ProfileMeasurement.ID_CPU_USAGE, new ProfileMeasurement("percent", arrayDeque));
            }
            if (!arrayDeque2.isEmpty()) {
                map.put(ProfileMeasurement.ID_MEMORY_FOOTPRINT, new ProfileMeasurement("byte", arrayDeque2));
            }
            if (arrayDeque3.isEmpty()) {
                return;
            }
            map.put(ProfileMeasurement.ID_MEMORY_NATIVE_FOOTPRINT, new ProfileMeasurement("byte", arrayDeque3));
        }
    }
}
