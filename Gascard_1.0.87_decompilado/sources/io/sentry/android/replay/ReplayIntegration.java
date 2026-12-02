package io.sentry.android.replay;

import O2.I7;
import O2.R6;
import O2.X6;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import io.sentry.C1149d1;
import io.sentry.C1157h0;
import io.sentry.DataCategory;
import io.sentry.E;
import io.sentry.Hint;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.Integration;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.ReplayController;
import io.sentry.ReplayRecording;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.SentryReplayOptions;
import io.sentry.android.core.BuildConfig;
import io.sentry.android.core.H;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.android.replay.gestures.GestureRecorder;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$ObjectRef;
import t5.AbstractC1729h;
import t5.AbstractC1734m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration implements Integration, Closeable, t, io.sentry.android.replay.gestures.c, ReplayController, E, io.sentry.transport.m, w {
    private final Context context;
    private final ICurrentDateProvider dateProvider;
    private boolean debugMaskingEnabled;
    private GestureRecorder gestureRecorder;
    private Function0 gestureRecorderProvider;
    private final AtomicBoolean isEnabled;
    private boolean isManualPause;
    private IConnectionStatusProvider.ConnectionStatus lastKnownConnectionStatus;
    private final Lazy lazyPersistingExecutor;
    private final Lazy lazyReplayExecutor;
    private MainLooperHandler mainLooperHandler;
    private SentryOptions options;
    private final ThreadLocal<io.sentry.util.k> random;
    private Recorder recorder;
    private final Function0 recorderProvider;
    private ReplayBreadcrumbConverter replayBreadcrumbConverter;
    private final Function1 replayCacheProvider;
    private Function1 replayCaptureStrategyProvider;
    private final Lazy rootViewsSpy$delegate;
    private IScopes scopes;
    private final AtomicReference<ReplayState> state;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class PreviousReplayHint implements io.sentry.hints.b {
        @Override // io.sentry.hints.b
        public boolean shouldEnrich() {
            return false;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class ReplayExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            G5.i.f("r", runnable);
            StringBuilder sb = new StringBuilder("SentryReplayIntegration-");
            int i6 = this.cnt;
            this.cnt = i6 + 1;
            sb.append(i6);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class ReplayPersistingExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            G5.i.f("r", runnable);
            StringBuilder sb = new StringBuilder("SentryReplayPersister-");
            int i6 = this.cnt;
            this.cnt = i6 + 1;
            sb.append(i6);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class ReplayState {
        private final CaptureStrategy captureStrategy;
        private final long generation;
        private final ReplayLifecycleState lifecycleState;
        private final SentryId replayId;

        public ReplayState() {
            this(0L, null, null, null, 15, null);
        }

        public static /* synthetic */ ReplayState copy$default(ReplayState replayState, long j, ReplayLifecycleState replayLifecycleState, SentryId sentryId, CaptureStrategy captureStrategy, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                j = replayState.generation;
            }
            long j6 = j;
            if ((i6 & 2) != 0) {
                replayLifecycleState = replayState.lifecycleState;
            }
            ReplayLifecycleState replayLifecycleState2 = replayLifecycleState;
            if ((i6 & 4) != 0) {
                sentryId = replayState.replayId;
            }
            SentryId sentryId2 = sentryId;
            if ((i6 & 8) != 0) {
                captureStrategy = replayState.captureStrategy;
            }
            return replayState.copy(j6, replayLifecycleState2, sentryId2, captureStrategy);
        }

        public final long component1() {
            return this.generation;
        }

        public final ReplayLifecycleState component2() {
            return this.lifecycleState;
        }

        public final SentryId component3() {
            return this.replayId;
        }

        public final CaptureStrategy component4() {
            return this.captureStrategy;
        }

        public final ReplayState copy(long j, ReplayLifecycleState replayLifecycleState, SentryId sentryId, CaptureStrategy captureStrategy) {
            G5.i.f("lifecycleState", replayLifecycleState);
            G5.i.f("replayId", sentryId);
            return new ReplayState(j, replayLifecycleState, sentryId, captureStrategy);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ReplayState)) {
                return false;
            }
            ReplayState replayState = (ReplayState) obj;
            if (this.generation == replayState.generation && this.lifecycleState == replayState.lifecycleState && G5.i.a(this.replayId, replayState.replayId) && G5.i.a(this.captureStrategy, replayState.captureStrategy)) {
                return true;
            }
            return false;
        }

        public final CaptureStrategy getCaptureStrategy() {
            return this.captureStrategy;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final ReplayLifecycleState getLifecycleState() {
            return this.lifecycleState;
        }

        public final SentryId getReplayId() {
            return this.replayId;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = (this.replayId.hashCode() + ((this.lifecycleState.hashCode() + (Long.hashCode(this.generation) * 31)) * 31)) * 31;
            CaptureStrategy captureStrategy = this.captureStrategy;
            if (captureStrategy == null) {
                hashCode = 0;
            } else {
                hashCode = captureStrategy.hashCode();
            }
            return hashCode2 + hashCode;
        }

        public final boolean isBuffering() {
            return this.captureStrategy instanceof io.sentry.android.replay.capture.g;
        }

        public final boolean isRecording() {
            if (this.lifecycleState.compareTo(ReplayLifecycleState.STARTED) >= 0 && this.lifecycleState.compareTo(ReplayLifecycleState.STOPPED) < 0) {
                return true;
            }
            return false;
        }

        public final boolean isTouchRecordingAllowed() {
            ReplayLifecycleState replayLifecycleState = this.lifecycleState;
            if (replayLifecycleState != ReplayLifecycleState.STARTED && replayLifecycleState != ReplayLifecycleState.RESUMED) {
                return false;
            }
            return true;
        }

        public final boolean matches(long j, SentryId sentryId) {
            G5.i.f("replayId", sentryId);
            if (isRecording() && this.generation == j && G5.i.a(this.replayId, sentryId)) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "ReplayState(generation=" + this.generation + ", lifecycleState=" + this.lifecycleState + ", replayId=" + this.replayId + ", captureStrategy=" + this.captureStrategy + ')';
        }

        public ReplayState(long j, ReplayLifecycleState replayLifecycleState, SentryId sentryId, CaptureStrategy captureStrategy) {
            G5.i.f("lifecycleState", replayLifecycleState);
            G5.i.f("replayId", sentryId);
            this.generation = j;
            this.lifecycleState = replayLifecycleState;
            this.replayId = sentryId;
            this.captureStrategy = captureStrategy;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* synthetic */ ReplayState(long j, ReplayLifecycleState replayLifecycleState, SentryId sentryId, CaptureStrategy captureStrategy, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(r1, r3, sentryId, (i6 & 8) != 0 ? null : captureStrategy);
            long j6 = (i6 & 1) != 0 ? 0L : j;
            ReplayLifecycleState replayLifecycleState2 = (i6 & 2) != 0 ? ReplayLifecycleState.INITIAL : replayLifecycleState;
            if ((i6 & 4) != 0) {
                sentryId = SentryId.EMPTY_ID;
                G5.i.e("EMPTY_ID", sentryId);
            }
        }
    }

    static {
        C1149d1.d().b("maven:io.sentry:sentry-android-replay", BuildConfig.VERSION_NAME);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider) {
        this(r0 != null ? r0 : context, iCurrentDateProvider, null, null);
        G5.i.f("context", context);
        G5.i.f("dateProvider", iCurrentDateProvider);
        Context applicationContext = context.getApplicationContext();
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    public final void captureCurrentReplay(long j, SentryId sentryId, Function2 function2) {
        ReplayState replayState = this.state.get();
        CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
        if (replayState.matches(j, sentryId) && captureStrategy != null) {
            ?? obj = new Object();
            obj.f11428H = captureStrategy;
            function2.invoke(captureStrategy, new ReplayIntegration$captureCurrentReplay$2(this, j, sentryId, obj));
            CaptureStrategy g6 = captureStrategy.g();
            obj.f11428H = g6;
            SentryId f2 = g6.f();
            AtomicReference<ReplayState> atomicReference = this.state;
            if (f2 == null) {
                f2 = SentryId.EMPTY_ID;
            }
            SentryId sentryId2 = f2;
            G5.i.c(sentryId2);
            atomicReference.set(ReplayState.copy$default(replayState, 0L, null, sentryId2, (CaptureStrategy) obj.f11428H, 3, null));
            return;
        }
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new n(1, sentryId));
        }
        SentryOptions sentryOptions = this.options;
        if (sentryOptions != null) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Replay was stopped or restarted before capture could run, not capturing replay", new Object[0]);
        } else {
            G5.i.i(RRWebOptionsEvent.EVENT_TAG);
            throw null;
        }
    }

    public static final void captureCurrentReplay$lambda$0(SentryId sentryId, IScope iScope) {
        G5.i.f("it", iScope);
        if (G5.i.a(iScope.getReplayId(), sentryId)) {
            iScope.setReplayId(SentryId.EMPTY_ID);
        }
    }

    public static final void captureReplay$lambda$0(ReplayState replayState, IScope iScope) {
        G5.i.f("it", iScope);
        iScope.setReplayId(replayState.getReplayId());
    }

    public final void checkCanRecord() {
        IScopes iScopes;
        IScopes iScopes2;
        RateLimiter rateLimiter;
        RateLimiter rateLimiter2;
        if (this.state.get().getCaptureStrategy() instanceof io.sentry.android.replay.capture.p) {
            if (this.lastKnownConnectionStatus != IConnectionStatusProvider.ConnectionStatus.DISCONNECTED && (((iScopes = this.scopes) == null || (rateLimiter2 = iScopes.getRateLimiter()) == null || !rateLimiter2.b(DataCategory.All)) && ((iScopes2 = this.scopes) == null || (rateLimiter = iScopes2.getRateLimiter()) == null || !rateLimiter.b(DataCategory.Replay)))) {
                return;
            }
            pauseInternal();
        }
    }

    private final void cleanupReplays(String str) {
        File[] listFiles;
        SentryOptions sentryOptions = this.options;
        if (sentryOptions != null) {
            String cacheDirPath = sentryOptions.getCacheDirPath();
            if (cacheDirPath != null && (listFiles = new File(cacheDirPath).listFiles()) != null) {
                for (File file : listFiles) {
                    String name = file.getName();
                    G5.i.c(name);
                    if (O5.p.g(name, "replay_")) {
                        String sentryId = getReplayId().toString();
                        G5.i.e("toString(...)", sentryId);
                        if (!O5.h.h(name, sentryId, false) && (O5.h.m(str) || !O5.h.h(name, str, false))) {
                            io.sentry.util.a.g(file);
                        }
                    }
                }
                return;
            }
            return;
        }
        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }

    public static /* synthetic */ void cleanupReplays$default(ReplayIntegration replayIntegration, String str, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = "";
        }
        replayIntegration.cleanupReplays(str);
    }

    public static final void close$lambda$0(ReplayIntegration replayIntegration, CountDownLatch countDownLatch) {
        try {
            replayIntegration.closeInternal();
        } finally {
            replayIntegration.shutdownExecutors(false);
            countDownLatch.countDown();
        }
    }

    private final void closeInternal() {
        RateLimiter rateLimiter;
        ReplayLifecycleState lifecycleState = this.state.get().getLifecycleState();
        ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.CLOSED;
        if (!X6.a(lifecycleState, replayLifecycleState)) {
            return;
        }
        SentryOptions sentryOptions = this.options;
        if (sentryOptions != null) {
            sentryOptions.getConnectionStatusProvider().B(this);
            IScopes iScopes = this.scopes;
            if (iScopes != null && (rateLimiter = iScopes.getRateLimiter()) != null) {
                rateLimiter.f10342Q.remove(this);
            }
            stopInternal$default(this, false, 1, null);
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.close();
            }
            this.recorder = null;
            getRootViewsSpy$sentry_android_replay_release().close();
            AtomicReference<ReplayState> atomicReference = this.state;
            ReplayState replayState = atomicReference.get();
            G5.i.e("get(...)", replayState);
            atomicReference.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, null, null, 13, null));
            return;
        }
        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }

    private final void enqueueOnMainThread(final Function0 function0) {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                Function0.this.invoke();
            }
        });
    }

    private final void finalizePreviousReplay() {
        SentryOptions sentryOptions = this.options;
        if (sentryOptions != null) {
            ISentryExecutorService executorService = sentryOptions.getExecutorService();
            G5.i.e("getExecutorService(...)", executorService);
            SentryOptions sentryOptions2 = this.options;
            if (sentryOptions2 != null) {
                try {
                    executorService.submit(new U1.y(new m(this, 0), 21, sentryOptions2));
                    return;
                } catch (Throwable th) {
                    sentryOptions2.getLogger().E(SentryLevel.ERROR, "Failed to submit task ReplayIntegration.finalize_previous_replay to executor", th);
                    return;
                }
            }
            G5.i.i(RRWebOptionsEvent.EVENT_TAG);
            throw null;
        }
        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x027b, code lost:
    
        if (r6 != null) goto L293;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void finalizePreviousReplay$lambda$0(ReplayIntegration replayIntegration) {
        File file;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Date date;
        String str;
        SentryReplayEvent.ReplayType replayType;
        final ReplayCache replayCache;
        boolean z3;
        int intValue;
        Iterable iterable;
        List<? extends RRWebEvent> list;
        Boolean bool;
        List list2;
        SentryOptions sentryOptions = replayIntegration.options;
        f fVar = null;
        if (sentryOptions != null) {
            PersistingScopeObserver findPersistingScopeObserver = sentryOptions.findPersistingScopeObserver();
            if (findPersistingScopeObserver != null) {
                SentryOptions sentryOptions2 = replayIntegration.options;
                if (sentryOptions2 != null) {
                    String str2 = (String) findPersistingScopeObserver.k(sentryOptions2, "replay.json", String.class);
                    if (str2 != null) {
                        SentryId sentryId = new SentryId(str2);
                        if (sentryId.equals(SentryId.EMPTY_ID)) {
                            cleanupReplays$default(replayIntegration, null, 1, null);
                            return;
                        }
                        SentryOptions sentryOptions3 = replayIntegration.options;
                        if (sentryOptions3 != null) {
                            Function1 function1 = replayIntegration.replayCacheProvider;
                            String str3 = "";
                            String cacheDirPath = sentryOptions3.getCacheDirPath();
                            if (cacheDirPath != null && cacheDirPath.length() != 0) {
                                String cacheDirPath2 = sentryOptions3.getCacheDirPath();
                                G5.i.c(cacheDirPath2);
                                file = new File(cacheDirPath2, "replay_" + sentryId);
                                file.mkdirs();
                            } else {
                                sentryOptions3.getLogger().r(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                                file = null;
                            }
                            File file2 = new File(file, ".ongoing_segment");
                            boolean exists = file2.exists();
                            t5.p pVar = t5.p.f13078H;
                            if (!exists) {
                                sentryOptions3.getLogger().r(SentryLevel.DEBUG, "No ongoing segment found for replay: %s", sentryId);
                                io.sentry.util.a.g(file);
                                str = RRWebOptionsEvent.EVENT_TAG;
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2), O5.a.f3301a), 8192);
                                try {
                                    Iterator it = new N5.a(new C5.d(0, bufferedReader)).iterator();
                                    while (it.hasNext()) {
                                        List q6 = O5.h.q((String) it.next(), new String[]{"="}, 2, 2);
                                        linkedHashMap.put((String) q6.get(0), (String) q6.get(1));
                                    }
                                    bufferedReader.close();
                                    String str4 = (String) linkedHashMap.get("config.height");
                                    if (str4 != null) {
                                        num = O5.o.b(str4);
                                    } else {
                                        num = null;
                                    }
                                    String str5 = (String) linkedHashMap.get("config.width");
                                    if (str5 != null) {
                                        num2 = O5.o.b(str5);
                                    } else {
                                        num2 = null;
                                    }
                                    String str6 = (String) linkedHashMap.get("config.frame-rate");
                                    if (str6 != null) {
                                        num3 = O5.o.b(str6);
                                    } else {
                                        num3 = null;
                                    }
                                    String str7 = (String) linkedHashMap.get("config.bit-rate");
                                    if (str7 != null) {
                                        num4 = O5.o.b(str7);
                                    } else {
                                        num4 = null;
                                    }
                                    String str8 = (String) linkedHashMap.get("segment.id");
                                    if (str8 != null) {
                                        num5 = O5.o.b(str8);
                                    } else {
                                        num5 = null;
                                    }
                                    try {
                                        String str9 = (String) linkedHashMap.get("segment.timestamp");
                                        if (str9 == null) {
                                            str9 = "";
                                        }
                                        date = R6.b(str9);
                                    } catch (Throwable unused) {
                                        date = null;
                                    }
                                    str = RRWebOptionsEvent.EVENT_TAG;
                                    try {
                                        String str10 = (String) linkedHashMap.get("replay.type");
                                        if (str10 != null) {
                                            str3 = str10;
                                        }
                                        replayType = SentryReplayEvent.ReplayType.valueOf(str3);
                                    } catch (Throwable unused2) {
                                        replayType = null;
                                    }
                                    if (num != null && num2 != null && num3 != null && num4 != null && num5 != null) {
                                        Integer num6 = num;
                                        if (num5.intValue() != -1 && date != null && replayType != null) {
                                            ScreenshotRecorderConfig screenshotRecorderConfig = new ScreenshotRecorderConfig(num2.intValue(), num6.intValue(), 1.0f, 1.0f, num3.intValue(), num4.intValue());
                                            if (function1 == null || (replayCache = (ReplayCache) function1.invoke(sentryId)) == null) {
                                                replayCache = new ReplayCache(sentryOptions3, sentryId);
                                            }
                                            ArrayList arrayList = replayCache.f9504a0;
                                            File c6 = replayCache.c();
                                            if (c6 != null) {
                                                c6.listFiles(new FilenameFilter() { // from class: io.sentry.android.replay.h
                                                    @Override // java.io.FilenameFilter
                                                    public final boolean accept(File file3, String str11) {
                                                        int i6;
                                                        G5.i.c(str11);
                                                        if (str11.endsWith(".jpg")) {
                                                            File file4 = new File(file3, str11);
                                                            String name = file4.getName();
                                                            G5.i.e("getName(...)", name);
                                                            if ((6 & 2) != 0) {
                                                                i6 = O5.h.i(name);
                                                            } else {
                                                                i6 = 0;
                                                            }
                                                            G5.i.f("<this>", name);
                                                            G5.i.f("string", ".");
                                                            int lastIndexOf = name.lastIndexOf(".", i6);
                                                            if (lastIndexOf != -1) {
                                                                name = name.substring(0, lastIndexOf);
                                                                G5.i.e("substring(...)", name);
                                                            }
                                                            Long c7 = O5.o.c(name);
                                                            if (c7 != null) {
                                                                ReplayCache.this.a(file4, c7.longValue(), null);
                                                            }
                                                        }
                                                        return false;
                                                    }
                                                });
                                            }
                                            if (arrayList.isEmpty()) {
                                                sentryOptions3.getLogger().r(SentryLevel.DEBUG, "No frames found for replay: %s, deleting the replay", sentryId);
                                                io.sentry.util.a.g(file);
                                                fVar = null;
                                            } else {
                                                if (arrayList.size() > 1) {
                                                    AbstractC1734m.g(arrayList, new A4.c(3));
                                                }
                                                String str11 = (String) linkedHashMap.get("replay.flushed");
                                                if (str11 != null) {
                                                    if (str11.equals("true")) {
                                                        bool = Boolean.TRUE;
                                                    } else if (str11.equals("false")) {
                                                        bool = Boolean.FALSE;
                                                    } else {
                                                        bool = null;
                                                    }
                                                    z3 = G5.i.a(bool, Boolean.TRUE);
                                                } else {
                                                    z3 = false;
                                                }
                                                SentryReplayEvent.ReplayType replayType2 = SentryReplayEvent.ReplayType.SESSION;
                                                if (replayType != replayType2 && !z3) {
                                                    intValue = 0;
                                                } else {
                                                    intValue = num5.intValue();
                                                }
                                                if (replayType != replayType2) {
                                                    date = new Date(((l) AbstractC1729h.n(arrayList)).f9620b);
                                                }
                                                Date date2 = date;
                                                long time = (((l) AbstractC1729h.r(arrayList)).f9620b - date2.getTime()) + (1000 / num3.intValue());
                                                String str12 = (String) linkedHashMap.get("replay.recording");
                                                if (str12 != null) {
                                                    ReplayRecording replayRecording = (ReplayRecording) sentryOptions3.getSerializer().a(new StringReader(str12), ReplayRecording.class);
                                                    if (replayRecording != null) {
                                                        list = replayRecording.getPayload();
                                                    } else {
                                                        list = null;
                                                    }
                                                    if (list != null) {
                                                        List<? extends RRWebEvent> payload = replayRecording.getPayload();
                                                        G5.i.c(payload);
                                                        iterable = new LinkedList(payload);
                                                    } else {
                                                        iterable = null;
                                                    }
                                                }
                                                iterable = pVar;
                                                fVar = new f(screenshotRecorderConfig, replayCache, date2, intValue, time, replayType, (String) linkedHashMap.get("replay.screen-at-start"), AbstractC1729h.v(iterable, new A4.c(4)));
                                            }
                                        }
                                    }
                                    sentryOptions3.getLogger().r(SentryLevel.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", sentryId);
                                    io.sentry.util.a.g(file);
                                    fVar = null;
                                } finally {
                                }
                            }
                            if (fVar == null) {
                                cleanupReplays$default(replayIntegration, null, 1, null);
                                return;
                            }
                            ScreenshotRecorderConfig screenshotRecorderConfig2 = fVar.f9591a;
                            SentryOptions sentryOptions4 = replayIntegration.options;
                            if (sentryOptions4 != null) {
                                Object k6 = findPersistingScopeObserver.k(sentryOptions4, "breadcrumbs.json", List.class);
                                if (k6 instanceof List) {
                                    list2 = (List) k6;
                                } else {
                                    list2 = null;
                                }
                                IScopes iScopes = replayIntegration.scopes;
                                SentryOptions sentryOptions5 = replayIntegration.options;
                                if (sentryOptions5 != null) {
                                    io.sentry.android.replay.capture.l a6 = io.sentry.android.replay.capture.i.a(iScopes, sentryOptions5, fVar.f9595e, fVar.f9593c, sentryId, fVar.f9594d, screenshotRecorderConfig2.getRecordingHeight(), screenshotRecorderConfig2.getRecordingWidth(), fVar.f9596f, fVar.f9592b, screenshotRecorderConfig2.getFrameRate(), screenshotRecorderConfig2.getBitRate(), fVar.f9597g, list2, new LinkedList(fVar.f9598h), pVar, pVar);
                                    if (a6 instanceof io.sentry.android.replay.capture.j) {
                                        Hint f2 = io.sentry.util.a.f(new PreviousReplayHint());
                                        io.sentry.android.replay.capture.j jVar = (io.sentry.android.replay.capture.j) a6;
                                        IScopes iScopes2 = replayIntegration.scopes;
                                        if (iScopes2 != null) {
                                            SentryReplayEvent sentryReplayEvent = jVar.f9565a;
                                            f2.setReplayRecording(jVar.f9566b);
                                            iScopes2.captureReplay(sentryReplayEvent, f2);
                                        }
                                    }
                                    replayIntegration.cleanupReplays(str2);
                                    return;
                                }
                                G5.i.i(str);
                                throw null;
                            }
                            G5.i.i(str);
                            throw null;
                        }
                        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                        throw null;
                    }
                } else {
                    G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                    throw null;
                }
            }
            cleanupReplays$default(replayIntegration, null, 1, null);
            return;
        }
        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }

    public static final void onScreenshotRecorded$lambda$0(Ref$ObjectRef ref$ObjectRef, IScope iScope) {
        String str;
        G5.i.f("it", iScope);
        String screen = iScope.getScreen();
        if (screen != null) {
            str = O5.h.s(screen, screen);
        } else {
            str = null;
        }
        ref$ObjectRef.f11428H = str;
    }

    public static final void onScreenshotRecorded$lambda$2(Ref$ObjectRef ref$ObjectRef, IScope iScope) {
        String str;
        G5.i.f("it", iScope);
        String screen = iScope.getScreen();
        if (screen != null) {
            str = O5.h.s(screen, screen);
        } else {
            str = null;
        }
        ref$ObjectRef.f11428H = str;
    }

    public final void pauseInternal() {
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get()) {
            ReplayLifecycleState lifecycleState = replayState.getLifecycleState();
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.PAUSED;
            if (X6.a(lifecycleState, replayLifecycleState)) {
                Recorder recorder = this.recorder;
                if (recorder != null) {
                    recorder.pause();
                }
                CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                if (captureStrategy != null) {
                    captureStrategy.pause();
                }
                this.state.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, null, null, 13, null));
            }
        }
    }

    private final void registerRootViewListeners() {
        if (this.recorder instanceof g) {
            H h6 = getRootViewsSpy$sentry_android_replay_release().f9509M;
            Recorder recorder = this.recorder;
            G5.i.d("null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener", recorder);
            h6.add((g) recorder);
        }
        getRootViewsSpy$sentry_android_replay_release().f9509M.add(this.gestureRecorder);
    }

    public final void resumeInternal() {
        RateLimiter rateLimiter;
        RateLimiter rateLimiter2;
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get()) {
            ReplayLifecycleState lifecycleState = replayState.getLifecycleState();
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.RESUMED;
            if (X6.a(lifecycleState, replayLifecycleState) && !this.isManualPause && this.lastKnownConnectionStatus != IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                IScopes iScopes = this.scopes;
                if (iScopes == null || (rateLimiter2 = iScopes.getRateLimiter()) == null || !rateLimiter2.b(DataCategory.All)) {
                    IScopes iScopes2 = this.scopes;
                    if (iScopes2 == null || (rateLimiter = iScopes2.getRateLimiter()) == null || !rateLimiter.b(DataCategory.Replay)) {
                        CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                        if (captureStrategy != null) {
                            captureStrategy.resume();
                        }
                        Recorder recorder = this.recorder;
                        if (recorder != null) {
                            recorder.resume();
                        }
                        this.state.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, null, null, 13, null));
                    }
                }
            }
        }
    }

    public final boolean sample(Double d6) {
        io.sentry.util.k kVar = this.random.get();
        if (kVar == null) {
            kVar = new io.sentry.util.k();
            this.random.set(kVar);
        }
        if (d6 != null && d6.doubleValue() >= kVar.c()) {
            return true;
        }
        return false;
    }

    private final void shutdownExecutors(boolean z3) {
        if (this.lazyReplayExecutor.a()) {
            if (z3) {
                getReplayExecutor$sentry_android_replay_release().shutdown();
            } else {
                ReplayExecutorService replayExecutor$sentry_android_replay_release = getReplayExecutor$sentry_android_replay_release();
                synchronized (replayExecutor$sentry_android_replay_release) {
                    if (!replayExecutor$sentry_android_replay_release.f9710H.isShutdown()) {
                        replayExecutor$sentry_android_replay_release.f9710H.shutdown();
                    }
                }
            }
        }
        if (this.lazyPersistingExecutor.a()) {
            if (z3) {
                getPersistingExecutor$sentry_android_replay_release().shutdown();
                return;
            }
            ReplayExecutorService persistingExecutor$sentry_android_replay_release = getPersistingExecutor$sentry_android_replay_release();
            synchronized (persistingExecutor$sentry_android_replay_release) {
                if (!persistingExecutor$sentry_android_replay_release.f9710H.isShutdown()) {
                    persistingExecutor$sentry_android_replay_release.f9710H.shutdown();
                }
            }
        }
    }

    public final void startInternal(boolean z3) {
        CaptureStrategy gVar;
        if (!this.isEnabled.get()) {
            return;
        }
        ReplayState replayState = this.state.get();
        ReplayLifecycleState lifecycleState = replayState.getLifecycleState();
        ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.STARTED;
        if (!X6.a(lifecycleState, replayLifecycleState)) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions != null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                return;
            } else {
                G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                throw null;
            }
        }
        this.isManualPause = false;
        Function1 function1 = this.replayCaptureStrategyProvider;
        if (function1 == null || (gVar = (CaptureStrategy) function1.invoke(Boolean.valueOf(z3))) == null) {
            if (z3) {
                SentryOptions sentryOptions2 = this.options;
                if (sentryOptions2 != null) {
                    gVar = new io.sentry.android.replay.capture.p(sentryOptions2, this.scopes, this.dateProvider, getReplayExecutor$sentry_android_replay_release(), getPersistingExecutor$sentry_android_replay_release(), this.replayCacheProvider);
                } else {
                    G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                    throw null;
                }
            } else {
                SentryOptions sentryOptions3 = this.options;
                if (sentryOptions3 != null) {
                    gVar = new io.sentry.android.replay.capture.g(sentryOptions3, this.scopes, this.dateProvider, getReplayExecutor$sentry_android_replay_release(), getPersistingExecutor$sentry_android_replay_release(), this.replayCacheProvider);
                } else {
                    G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                    throw null;
                }
            }
        }
        CaptureStrategy captureStrategy = gVar;
        Recorder recorder = this.recorder;
        if (recorder != null) {
            recorder.start();
        }
        captureStrategy.h(0, new SentryId(), null);
        SentryId f2 = captureStrategy.f();
        AtomicReference<ReplayState> atomicReference = this.state;
        long generation = replayState.getGeneration() + 1;
        if (f2 == null) {
            f2 = SentryId.EMPTY_ID;
        }
        SentryId sentryId = f2;
        G5.i.c(sentryId);
        atomicReference.set(new ReplayState(generation, replayLifecycleState, sentryId, captureStrategy));
        registerRootViewListeners();
    }

    public final void stopInternal(boolean z3) {
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && X6.a(replayState.getLifecycleState(), ReplayLifecycleState.STOPPED)) {
            unregisterRootViewListeners();
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.reset();
            }
            Recorder recorder2 = this.recorder;
            if (recorder2 != null) {
                recorder2.stop();
            }
            GestureRecorder gestureRecorder = this.gestureRecorder;
            if (gestureRecorder != null) {
                ArrayList arrayList = gestureRecorder.f9601M;
                AutoClosableReentrantLock autoClosableReentrantLock = gestureRecorder.f9602Q;
                autoClosableReentrantLock.a();
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        View view = (View) ((WeakReference) it.next()).get();
                        if (view != null) {
                            gestureRecorder.c(view);
                        }
                    }
                    arrayList.clear();
                    N2.s.a(autoClosableReentrantLock, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        N2.s.a(autoClosableReentrantLock, th);
                        throw th2;
                    }
                }
            }
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.stop();
            }
            if (z3) {
                this.isManualPause = false;
            }
            AtomicReference<ReplayState> atomicReference = this.state;
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.STOPPED;
            SentryId sentryId = SentryId.EMPTY_ID;
            G5.i.e("EMPTY_ID", sentryId);
            atomicReference.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, sentryId, null, 1, null));
        }
    }

    public static /* synthetic */ void stopInternal$default(ReplayIntegration replayIntegration, boolean z3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z3 = true;
        }
        replayIntegration.stopInternal(z3);
    }

    public static /* synthetic */ void t(ReplayIntegration replayIntegration, CountDownLatch countDownLatch) {
        close$lambda$0(replayIntegration, countDownLatch);
    }

    private final void unregisterRootViewListeners() {
        if (this.recorder instanceof g) {
            H h6 = getRootViewsSpy$sentry_android_replay_release().f9509M;
            Recorder recorder = this.recorder;
            G5.i.d("null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener", recorder);
            h6.remove((g) recorder);
        }
        getRootViewsSpy$sentry_android_replay_release().f9509M.remove(this.gestureRecorder);
    }

    @Override // io.sentry.ReplayController
    public SentryId captureReplay(Boolean bool) {
        final ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording()) {
            SentryId replayId = replayState.getReplayId();
            SentryId sentryId = SentryId.EMPTY_ID;
            if (G5.i.a(replayId, sentryId)) {
                SentryOptions sentryOptions = this.options;
                if (sentryOptions != null) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
                    G5.i.e("EMPTY_ID", sentryId);
                    return sentryId;
                }
                G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                throw null;
            }
            if (replayState.isBuffering()) {
                SentryOptions sentryOptions2 = this.options;
                if (sentryOptions2 != null) {
                    if (!sample(sentryOptions2.getSessionReplay().getOnErrorSampleRate())) {
                        SentryOptions sentryOptions3 = this.options;
                        if (sentryOptions3 != null) {
                            sentryOptions3.getLogger().r(SentryLevel.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
                            G5.i.e("EMPTY_ID", sentryId);
                            return sentryId;
                        }
                        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                        throw null;
                    }
                } else {
                    G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                    throw null;
                }
            }
            IScopes iScopes = this.scopes;
            if (iScopes != null) {
                iScopes.configureScope(new n(0, replayState));
            }
            if (G5.i.a(bool, Boolean.TRUE)) {
                CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                if (captureStrategy != null) {
                    captureStrategy.i(true, ReplayIntegration$captureReplay$2.INSTANCE);
                }
            } else {
                this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$$inlined$enqueueOnMainThread$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        ReplayIntegration.this.captureCurrentReplay(replayState.getGeneration(), replayState.getReplayId(), ReplayIntegration$captureReplay$3$1.INSTANCE);
                    }
                });
            }
            return replayState.getReplayId();
        }
        SentryId sentryId2 = SentryId.EMPTY_ID;
        G5.i.e("EMPTY_ID", sentryId2);
        return sentryId2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.isEnabled.get()) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions != null) {
                if (sentryOptions.getThreadChecker().c()) {
                    closeInternal();
                    shutdownExecutors(false);
                    return;
                }
                CountDownLatch countDownLatch = new CountDownLatch(1);
                if (this.mainLooperHandler.a(new U1.y(this, 18, countDownLatch))) {
                    try {
                        SentryOptions sentryOptions2 = this.options;
                        if (sentryOptions2 != null) {
                            if (countDownLatch.await(sentryOptions2.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                                shutdownExecutors(true);
                                return;
                            }
                            return;
                        }
                        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                        throw null;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                return;
            }
            G5.i.i(RRWebOptionsEvent.EVENT_TAG);
            throw null;
        }
    }

    public void disableDebugMaskingOverlay() {
        this.debugMaskingEnabled = false;
    }

    public void enableDebugMaskingOverlay() {
        this.debugMaskingEnabled = true;
    }

    public void flush() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$flush$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                atomicReference = ReplayIntegration.this.state;
                ReplayIntegration.ReplayState replayState = (ReplayIntegration.ReplayState) atomicReference.get();
                if (!replayState.isRecording()) {
                    ReplayIntegration.this.startInternal(true);
                } else {
                    ReplayIntegration.this.captureCurrentReplay(replayState.getGeneration(), replayState.getReplayId(), ReplayIntegration$flush$1$1.INSTANCE);
                }
            }
        });
    }

    @Override // io.sentry.ReplayController
    public ReplayBreadcrumbConverter getBreadcrumbConverter() {
        return this.replayBreadcrumbConverter;
    }

    public final Lazy getLazyPersistingExecutor$sentry_android_replay_release() {
        return this.lazyPersistingExecutor;
    }

    public final Lazy getLazyReplayExecutor$sentry_android_replay_release() {
        return this.lazyReplayExecutor;
    }

    public final ReplayExecutorService getPersistingExecutor$sentry_android_replay_release() {
        return (ReplayExecutorService) this.lazyPersistingExecutor.getValue();
    }

    public final File getReplayCacheDir() {
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            return captureStrategy.c();
        }
        return null;
    }

    public final ReplayExecutorService getReplayExecutor$sentry_android_replay_release() {
        return (ReplayExecutorService) this.lazyReplayExecutor.getValue();
    }

    @Override // io.sentry.ReplayController
    public SentryId getReplayId() {
        return this.state.get().getReplayId();
    }

    public final RootViewsSpy getRootViewsSpy$sentry_android_replay_release() {
        return (RootViewsSpy) this.rootViewsSpy$delegate.getValue();
    }

    @Override // io.sentry.ReplayController
    public boolean isDebugMaskingOverlayEnabled() {
        return this.debugMaskingEnabled;
    }

    public final AtomicBoolean isEnabled$sentry_android_replay_release() {
        return this.isEnabled;
    }

    public final boolean isManualPause$sentry_android_replay_release() {
        return this.isManualPause;
    }

    public boolean isRecording() {
        return this.state.get().isRecording();
    }

    @Override // io.sentry.ReplayController
    public void onAppBackgrounded() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppBackgrounded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.pauseInternal();
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void onAppForegrounded(final boolean z3) {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppForegrounded$$inlined$enqueueOnMainThread$1
            /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                SentryOptions sentryOptions;
                boolean sample;
                SentryOptions sentryOptions2;
                SentryOptions sentryOptions3;
                if (!ReplayIntegration.this.isEnabled$sentry_android_replay_release().get()) {
                    return;
                }
                if (z3) {
                    boolean isManualPause$sentry_android_replay_release = ReplayIntegration.this.isManualPause$sentry_android_replay_release();
                    ReplayIntegration.stopInternal$default(ReplayIntegration.this, false, 1, null);
                    ReplayIntegration replayIntegration = ReplayIntegration.this;
                    sentryOptions = replayIntegration.options;
                    if (sentryOptions != null) {
                        sample = replayIntegration.sample(sentryOptions.getSessionReplay().getSessionSampleRate());
                        if (!sample) {
                            sentryOptions2 = ReplayIntegration.this.options;
                            if (sentryOptions2 != null) {
                                if (!sentryOptions2.getSessionReplay().isSessionReplayForErrorsEnabled()) {
                                    sentryOptions3 = ReplayIntegration.this.options;
                                    if (sentryOptions3 != null) {
                                        sentryOptions3.getLogger().r(SentryLevel.INFO, "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified", new Object[0]);
                                        ReplayIntegration.this.setManualPause$sentry_android_replay_release(isManualPause$sentry_android_replay_release);
                                        if (isManualPause$sentry_android_replay_release) {
                                            ReplayIntegration.this.pauseInternal();
                                        }
                                    } else {
                                        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                                        throw null;
                                    }
                                }
                            } else {
                                G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                                throw null;
                            }
                        }
                        ReplayIntegration.this.startInternal(sample);
                        ReplayIntegration.this.setManualPause$sentry_android_replay_release(isManualPause$sentry_android_replay_release);
                        if (isManualPause$sentry_android_replay_release) {
                        }
                    } else {
                        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                        throw null;
                    }
                }
                ReplayIntegration.this.resumeInternal();
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void onAppSessionEnded() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppSessionEnded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.stopInternal(false);
            }
        });
    }

    public final void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig) {
        Recorder recorder;
        G5.i.f("config", screenshotRecorderConfig);
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording()) {
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.onConfigurationChanged(screenshotRecorderConfig);
            }
            Recorder recorder2 = this.recorder;
            if (recorder2 != null) {
                recorder2.onConfigurationChanged(screenshotRecorderConfig);
            }
            if (replayState.getLifecycleState() == ReplayLifecycleState.PAUSED && (recorder = this.recorder) != null) {
                recorder.pause();
            }
        }
    }

    @Override // io.sentry.E
    public void onConnectionStatusChanged(final IConnectionStatusProvider.ConnectionStatus connectionStatus) {
        G5.i.f("status", connectionStatus);
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onConnectionStatusChanged$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                ReplayIntegration.this.lastKnownConnectionStatus = connectionStatus;
                atomicReference = ReplayIntegration.this.state;
                if (!(((ReplayIntegration.ReplayState) atomicReference.get()).getCaptureStrategy() instanceof io.sentry.android.replay.capture.p)) {
                    return;
                }
                if (connectionStatus == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                    ReplayIntegration.this.pauseInternal();
                } else {
                    ReplayIntegration.this.resumeInternal();
                }
            }
        });
    }

    @Override // io.sentry.transport.m
    public void onRateLimitChanged(final RateLimiter rateLimiter) {
        G5.i.f("rateLimiter", rateLimiter);
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onRateLimitChanged$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                atomicReference = ReplayIntegration.this.state;
                if (!(((ReplayIntegration.ReplayState) atomicReference.get()).getCaptureStrategy() instanceof io.sentry.android.replay.capture.p)) {
                    return;
                }
                if (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.Replay)) {
                    ReplayIntegration.this.pauseInternal();
                } else {
                    ReplayIntegration.this.resumeInternal();
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    @Override // io.sentry.android.replay.t
    public void onScreenshotRecorded(Bitmap bitmap) {
        G5.i.f("bitmap", bitmap);
        ?? obj = new Object();
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new o(obj, 1));
        }
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            captureStrategy.e(new ReplayIntegration$onScreenshotRecorded$2(this, bitmap, obj));
        }
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.checkCanRecord();
            }
        });
    }

    @Override // io.sentry.android.replay.gestures.c
    public void onTouchEvent(MotionEvent motionEvent) {
        CaptureStrategy captureStrategy;
        G5.i.f("event", motionEvent);
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isTouchRecordingAllowed() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.onTouchEvent(motionEvent);
        }
    }

    @Override // io.sentry.android.replay.w
    public void onWindowSizeChanged(int i6, int i7) {
        if (this.isEnabled.get() && this.state.get().isRecording()) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions != null) {
                if (sentryOptions.getSessionReplay().isTrackConfiguration()) {
                    ScreenshotRecorderConfig.Companion companion = ScreenshotRecorderConfig.Companion;
                    Context context = this.context;
                    SentryOptions sentryOptions2 = this.options;
                    if (sentryOptions2 != null) {
                        SentryReplayOptions sessionReplay = sentryOptions2.getSessionReplay();
                        G5.i.e("getSessionReplay(...)", sessionReplay);
                        onConfigurationChanged(companion.fromSize(context, sessionReplay, i6, i7));
                        return;
                    }
                    G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                    throw null;
                }
                return;
            }
            G5.i.i(RRWebOptionsEvent.EVENT_TAG);
            throw null;
        }
    }

    public void pause() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$pause$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.setManualPause$sentry_android_replay_release(true);
                ReplayIntegration.this.pauseInternal();
            }
        });
    }

    @Override // io.sentry.Integration
    public void register(IScopes iScopes, SentryOptions sentryOptions) {
        ReplayIntegration replayIntegration;
        SentryOptions sentryOptions2;
        Recorder b6;
        GestureRecorder gestureRecorder;
        G5.i.f("scopes", iScopes);
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        this.options = sentryOptions;
        if (Build.VERSION.SDK_INT < 26) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Session replay is only supported on API 26 and above", new Object[0]);
            return;
        }
        this.scopes = iScopes;
        Function0 function0 = this.recorderProvider;
        if (function0 != null && (b6 = (Recorder) function0.invoke()) != null) {
            replayIntegration = this;
            sentryOptions2 = sentryOptions;
        } else {
            replayIntegration = this;
            sentryOptions2 = sentryOptions;
            b6 = new B(sentryOptions2, replayIntegration, this, this.mainLooperHandler, getReplayExecutor$sentry_android_replay_release());
        }
        replayIntegration.recorder = b6;
        Function0 function02 = replayIntegration.gestureRecorderProvider;
        if (function02 == null || (gestureRecorder = (GestureRecorder) function02.invoke()) == null) {
            gestureRecorder = new GestureRecorder(sentryOptions2, this);
        }
        replayIntegration.gestureRecorder = gestureRecorder;
        replayIntegration.isEnabled.set(true);
        sentryOptions2.getConnectionStatusProvider().l(this);
        RateLimiter rateLimiter = iScopes.getRateLimiter();
        if (rateLimiter != null) {
            rateLimiter.f10342Q.add(this);
        }
        io.sentry.util.a.a("Replay");
        finalizePreviousReplay();
    }

    @Override // io.sentry.ReplayController
    public void registerSegmentName(String str) {
        CaptureStrategy captureStrategy;
        G5.i.f("segmentName", str);
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.registerSegmentName(str);
        }
    }

    @Override // io.sentry.ReplayController
    public void registerTraceId(SentryId sentryId) {
        CaptureStrategy captureStrategy;
        G5.i.f("traceId", sentryId);
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.registerTraceId(sentryId);
        }
    }

    public void resume() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$resume$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.setManualPause$sentry_android_replay_release(false);
                ReplayIntegration.this.resumeInternal();
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void setBreadcrumbConverter(ReplayBreadcrumbConverter replayBreadcrumbConverter) {
        G5.i.f("converter", replayBreadcrumbConverter);
        this.replayBreadcrumbConverter = replayBreadcrumbConverter;
    }

    public final void setManualPause$sentry_android_replay_release(boolean z3) {
        this.isManualPause = z3;
    }

    public void start() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$start$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.startInternal(true);
            }
        });
    }

    public void startBuffering() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$startBuffering$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.startInternal(false);
            }
        });
    }

    @Override // io.sentry.IReplayApi
    public void stop() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$stop$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.stopInternal$default(ReplayIntegration.this, false, 1, null);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1, Function1 function12, MainLooperHandler mainLooperHandler, Function0 function02) {
        this(r0 != null ? r0 : context, iCurrentDateProvider, function0, function1);
        G5.i.f("context", context);
        G5.i.f("dateProvider", iCurrentDateProvider);
        Context applicationContext = context.getApplicationContext();
        this.replayCaptureStrategyProvider = function12;
        this.mainLooperHandler = mainLooperHandler == null ? new MainLooperHandler() : mainLooperHandler;
        this.gestureRecorderProvider = function02;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, kotlin.jvm.internal.Ref$ObjectRef] */
    public void onScreenshotRecorded(File file, long j) {
        G5.i.f("screenshot", file);
        ?? obj = new Object();
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new o(obj, 0));
        }
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            captureStrategy.e(new ReplayIntegration$onScreenshotRecorded$5(this, file, j, obj));
        }
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$$inlined$enqueueOnMainThread$2
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.checkCanRecord();
            }
        });
    }

    public ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1) {
        G5.i.f("context", context);
        G5.i.f("dateProvider", iCurrentDateProvider);
        this.context = context;
        this.dateProvider = iCurrentDateProvider;
        this.recorderProvider = function0;
        this.replayCacheProvider = function1;
        this.lastKnownConnectionStatus = IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
        this.random = new ThreadLocal<>();
        this.rootViewsSpy$delegate = I7.b(ReplayIntegration$rootViewsSpy$2.INSTANCE);
        this.lazyReplayExecutor = I7.b(new ReplayIntegration$lazyReplayExecutor$1(this));
        this.lazyPersistingExecutor = I7.b(new ReplayIntegration$lazyPersistingExecutor$1(this));
        this.isEnabled = new AtomicBoolean(false);
        this.replayBreadcrumbConverter = C1157h0.f9913a;
        this.mainLooperHandler = new MainLooperHandler();
        this.state = new AtomicReference<>(new ReplayState(0L, null, null, null, 15, null));
    }

    public /* synthetic */ ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, iCurrentDateProvider, (i6 & 4) != 0 ? null : function0, (i6 & 8) != 0 ? null : function1);
    }

    public /* synthetic */ ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1, Function1 function12, MainLooperHandler mainLooperHandler, Function0 function02, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, iCurrentDateProvider, function0, function1, (i6 & 16) != 0 ? null : function12, (i6 & 32) != 0 ? null : mainLooperHandler, (i6 & 64) != 0 ? null : function02);
    }
}
