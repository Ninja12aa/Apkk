package io.sentry.android.replay;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.onesignal.core.internal.config.ConfigModelStoreKt;
import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.Integration;
import io.sentry.NoOpReplayBreadcrumbConverter;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.ReplayController;
import io.sentry.ScopeCallback;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.TypeCheckHint;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.capture.BufferCaptureStrategy;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.android.replay.capture.SessionCaptureStrategy;
import io.sentry.android.replay.gestures.GestureRecorder;
import io.sentry.android.replay.gestures.TouchRecorderCallback;
import io.sentry.android.replay.util.ContextKt;
import io.sentry.android.replay.util.ExecutorsKt;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.android.replay.util.SamplingKt;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.hints.Backfillable;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.transport.RateLimiter;
import io.sentry.util.FileUtils;
import io.sentry.util.HintUtils;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Random;
import java.io.Closeable;
import java.io.File;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: ReplayIntegration.kt */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u0012\b\u0007\u0018\u0000 ¢\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\n¢\u0001£\u0001¤\u0001¥\u0001¦\u0001B\u0017\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rB\u0091\u0001\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012#\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012\u0012%\b\u0002\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u000f¢\u0006\u0002\u0010 BN\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012¢\u0006\u0002\u0010!J>\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00132$\u0010[\u001a \u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020W0\u0012\u0012\u0004\u0012\u00020W0\\H\u0002J\u0017\u0010^\u001a\u00020\u00132\b\u0010_\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\u0010`J\b\u0010a\u001a\u00020WH\u0002J\u0012\u0010b\u001a\u00020W2\b\b\u0002\u0010c\u001a\u00020dH\u0002J\b\u0010e\u001a\u00020WH\u0016J\b\u0010f\u001a\u00020WH\u0002J\b\u0010g\u001a\u00020WH\u0016J\b\u0010h\u001a\u00020WH\u0016J\u0019\u0010i\u001a\u00020W2\u000e\b\u0004\u0010j\u001a\b\u0012\u0004\u0012\u00020W0\u000fH\u0082\bJ\b\u0010k\u001a\u00020WH\u0002J\b\u0010l\u001a\u00020WH\u0016J\b\u0010m\u001a\u00020BH\u0016J\b\u0010n\u001a\u00020\u0013H\u0016J\b\u0010o\u001a\u00020\u0019H\u0016J\b\u0010p\u001a\u00020\u0019H\u0016J\b\u0010q\u001a\u00020WH\u0016J\u0010\u0010r\u001a\u00020W2\u0006\u0010s\u001a\u00020\u0019H\u0016J\b\u0010t\u001a\u00020WH\u0016J\u000e\u0010u\u001a\u00020W2\u0006\u0010v\u001a\u00020wJ\u0010\u0010x\u001a\u00020W2\u0006\u0010y\u001a\u00020.H\u0016J\u0010\u0010z\u001a\u00020W2\u0006\u0010{\u001a\u00020|H\u0016J\u0010\u0010}\u001a\u00020W2\u0006\u0010~\u001a\u00020\u007fH\u0016J\u001a\u0010}\u001a\u00020W2\u0007\u0010\u0080\u0001\u001a\u00020D2\u0007\u0010\u0081\u0001\u001a\u00020YH\u0016J\u0013\u0010\u0082\u0001\u001a\u00020W2\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\u001d\u0010\u0085\u0001\u001a\u00020W2\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010\u0088\u0001\u001a\u00030\u0087\u0001H\u0016J\t\u0010\u0089\u0001\u001a\u00020WH\u0016J\t\u0010\u008a\u0001\u001a\u00020WH\u0002J\u0019\u0010\u008b\u0001\u001a\u00020W2\u0006\u0010P\u001a\u00020Q2\u0006\u00106\u001a\u000207H\u0016J\t\u0010\u008c\u0001\u001a\u00020WH\u0002J\u0012\u0010\u008d\u0001\u001a\u00020W2\u0007\u0010\u008e\u0001\u001a\u00020dH\u0016J\u0012\u0010\u008f\u0001\u001a\u00020W2\u0007\u0010\u0090\u0001\u001a\u00020\u0013H\u0016J\t\u0010\u0091\u0001\u001a\u00020WH\u0016J\t\u0010\u0092\u0001\u001a\u00020WH\u0002J\u001b\u0010\u0093\u0001\u001a\u00020\u00192\n\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001H\u0002¢\u0006\u0003\u0010\u0096\u0001J\u0012\u0010\u0097\u0001\u001a\u00020W2\u0007\u0010\u0098\u0001\u001a\u00020BH\u0016J\u0012\u0010\u0099\u0001\u001a\u00020W2\u0007\u0010\u009a\u0001\u001a\u00020\u0019H\u0002J\t\u0010\u009b\u0001\u001a\u00020WH\u0016J\t\u0010\u009c\u0001\u001a\u00020WH\u0016J\u0011\u0010\u009d\u0001\u001a\u00020W2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\t\u0010\u009e\u0001\u001a\u00020WH\u0016J\u0014\u0010\u009f\u0001\u001a\u00020W2\t\b\u0002\u0010 \u0001\u001a\u00020\u0019H\u0002J\t\u0010¡\u0001\u001a\u00020WH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020%X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020100X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u00103R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082.¢\u0006\u0002\n\u0000R\u001b\u00108\u001a\u0002018@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\b;\u0010<*\u0004\b9\u0010:R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010@\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010C\u001a\u0004\u0018\u00010D8F¢\u0006\u0006\u001a\u0004\bE\u0010FR+\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010G\u001a\u0002018@X\u0080\u0084\u0002¢\u0006\f\u001a\u0004\bI\u0010<*\u0004\bH\u0010:R\u001b\u0010J\u001a\u00020K8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bL\u0010MR\u0010\u0010P\u001a\u0004\u0018\u00010QX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010R\u001a\u0010\u0012\f\u0012\n U*\u0004\u0018\u00010T0T0SX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006§\u0001"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration;", "Lio/sentry/Integration;", "Ljava/io/Closeable;", "Lio/sentry/android/replay/ScreenshotRecorderCallback;", "Lio/sentry/android/replay/gestures/TouchRecorderCallback;", "Lio/sentry/ReplayController;", "Lio/sentry/IConnectionStatusProvider$IConnectionStatusObserver;", "Lio/sentry/transport/RateLimiter$IRateLimitObserver;", "Lio/sentry/android/replay/WindowCallback;", "context", "Landroid/content/Context;", "dateProvider", "Lio/sentry/transport/ICurrentDateProvider;", "(Landroid/content/Context;Lio/sentry/transport/ICurrentDateProvider;)V", "recorderProvider", "Lkotlin/Function0;", "Lio/sentry/android/replay/Recorder;", "replayCacheProvider", "Lkotlin/Function1;", "Lio/sentry/protocol/SentryId;", "Lkotlin/ParameterName;", "name", "replayId", "Lio/sentry/android/replay/ReplayCache;", "replayCaptureStrategyProvider", "", "isFullSession", "Lio/sentry/android/replay/capture/CaptureStrategy;", "mainLooperHandler", "Lio/sentry/android/replay/util/MainLooperHandler;", "gestureRecorderProvider", "Lio/sentry/android/replay/gestures/GestureRecorder;", "(Landroid/content/Context;Lio/sentry/transport/ICurrentDateProvider;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lio/sentry/android/replay/util/MainLooperHandler;Lkotlin/jvm/functions/Function0;)V", "(Landroid/content/Context;Lio/sentry/transport/ICurrentDateProvider;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "debugMaskingEnabled", "gestureRecorder", "isEnabled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled$sentry_android_replay_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isManualPause", "isManualPause$sentry_android_replay_release", "()Z", "setManualPause$sentry_android_replay_release", "(Z)V", "lastKnownConnectionStatus", "Lio/sentry/IConnectionStatusProvider$ConnectionStatus;", "lazyPersistingExecutor", "Lkotlin/Lazy;", "Lio/sentry/android/replay/util/ReplayExecutorService;", "getLazyPersistingExecutor$sentry_android_replay_release", "()Lkotlin/Lazy;", "lazyReplayExecutor", "getLazyReplayExecutor$sentry_android_replay_release", "options", "Lio/sentry/SentryOptions;", "persistingExecutor", "getPersistingExecutor$sentry_android_replay_release$delegate", "(Lio/sentry/android/replay/ReplayIntegration;)Ljava/lang/Object;", "getPersistingExecutor$sentry_android_replay_release", "()Lio/sentry/android/replay/util/ReplayExecutorService;", "random", "Ljava/lang/ThreadLocal;", "Lio/sentry/util/Random;", "recorder", "replayBreadcrumbConverter", "Lio/sentry/ReplayBreadcrumbConverter;", "replayCacheDir", "Ljava/io/File;", "getReplayCacheDir", "()Ljava/io/File;", "replayExecutor", "getReplayExecutor$sentry_android_replay_release$delegate", "getReplayExecutor$sentry_android_replay_release", "rootViewsSpy", "Lio/sentry/android/replay/RootViewsSpy;", "getRootViewsSpy$sentry_android_replay_release", "()Lio/sentry/android/replay/RootViewsSpy;", "rootViewsSpy$delegate", "Lkotlin/Lazy;", "scopes", "Lio/sentry/IScopes;", "state", "Ljava/util/concurrent/atomic/AtomicReference;", "Lio/sentry/android/replay/ReplayIntegration$ReplayState;", "kotlin.jvm.PlatformType", "captureCurrentReplay", "", "expectedGeneration", "", "expectedReplayId", "capture", "Lkotlin/Function2;", "Ljava/util/Date;", "captureReplay", "isTerminating", "(Ljava/lang/Boolean;)Lio/sentry/protocol/SentryId;", "checkCanRecord", "cleanupReplays", "unfinishedReplayId", "", "close", "closeInternal", "disableDebugMaskingOverlay", "enableDebugMaskingOverlay", "enqueueOnMainThread", "block", "finalizePreviousReplay", "flush", "getBreadcrumbConverter", "getReplayId", "isDebugMaskingOverlayEnabled", "isRecording", "onAppBackgrounded", "onAppForegrounded", "startNewSession", "onAppSessionEnded", "onConfigurationChanged", ConfigModelStoreKt.CONFIG_NAME_SPACE, "Lio/sentry/android/replay/ScreenshotRecorderConfig;", "onConnectionStatusChanged", "status", "onRateLimitChanged", "rateLimiter", "Lio/sentry/transport/RateLimiter;", "onScreenshotRecorded", "bitmap", "Landroid/graphics/Bitmap;", "screenshot", "frameTimestamp", "onTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onWindowSizeChanged", "width", "", "height", "pause", "pauseInternal", "register", "registerRootViewListeners", "registerSegmentName", "segmentName", "registerTraceId", "traceId", "resume", "resumeInternal", "sample", "rate", "", "(Ljava/lang/Double;)Z", "setBreadcrumbConverter", "converter", "shutdownExecutors", "waitForTermination", "start", "startBuffering", "startInternal", "stop", "stopInternal", "resetManualPause", "unregisterRootViewListeners", "Companion", "PreviousReplayHint", "ReplayExecutorServiceThreadFactory", "ReplayPersistingExecutorServiceThreadFactory", "ReplayState", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ReplayIntegration implements Integration, Closeable, ScreenshotRecorderCallback, TouchRecorderCallback, ReplayController, IConnectionStatusProvider.IConnectionStatusObserver, RateLimiter.IRateLimitObserver, WindowCallback {
    private final Context context;
    private final ICurrentDateProvider dateProvider;
    private boolean debugMaskingEnabled;
    private GestureRecorder gestureRecorder;
    private Function0<GestureRecorder> gestureRecorderProvider;
    private final AtomicBoolean isEnabled;
    private boolean isManualPause;
    private IConnectionStatusProvider.ConnectionStatus lastKnownConnectionStatus;
    private final Lazy<ReplayExecutorService> lazyPersistingExecutor;
    private final Lazy<ReplayExecutorService> lazyReplayExecutor;
    private MainLooperHandler mainLooperHandler;
    private SentryOptions options;
    private final ThreadLocal<Random> random;
    private Recorder recorder;
    private final Function0<Recorder> recorderProvider;
    private ReplayBreadcrumbConverter replayBreadcrumbConverter;
    private final Function1<SentryId, ReplayCache> replayCacheProvider;
    private Function1<? super Boolean, ? extends CaptureStrategy> replayCaptureStrategyProvider;

    /* renamed from: rootViewsSpy$delegate, reason: from kotlin metadata */
    private final Lazy rootViewsSpy;
    private IScopes scopes;
    private final AtomicReference<ReplayState> state;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ReplayIntegration.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$PreviousReplayHint;", "Lio/sentry/hints/Backfillable;", "()V", "shouldEnrich", "", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class PreviousReplayHint implements Backfillable {
        @Override // io.sentry.hints.Backfillable
        public boolean shouldEnrich() {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider, Function0<? extends Recorder> function0, Function1<? super SentryId, ReplayCache> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        this.context = context;
        this.dateProvider = dateProvider;
        this.recorderProvider = function0;
        this.replayCacheProvider = function1;
        this.lastKnownConnectionStatus = IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
        this.random = new ThreadLocal<>();
        this.rootViewsSpy = LazyKt.lazy(new Function0<RootViewsSpy>() { // from class: io.sentry.android.replay.ReplayIntegration$rootViewsSpy$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final RootViewsSpy invoke() {
                return RootViewsSpy.INSTANCE.install();
            }
        });
        this.lazyReplayExecutor = LazyKt.lazy(new Function0<ReplayExecutorService>() { // from class: io.sentry.android.replay.ReplayIntegration$lazyReplayExecutor$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ReplayExecutorService invoke() {
                SentryOptions sentryOptions;
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.ReplayExecutorServiceThreadFactory());
                Intrinsics.checkNotNull(newSingleThreadScheduledExecutor);
                sentryOptions = ReplayIntegration.this.options;
                if (sentryOptions == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                    sentryOptions = null;
                }
                return new ReplayExecutorService(newSingleThreadScheduledExecutor, sentryOptions);
            }
        });
        this.lazyPersistingExecutor = LazyKt.lazy(new Function0<ReplayExecutorService>() { // from class: io.sentry.android.replay.ReplayIntegration$lazyPersistingExecutor$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ReplayExecutorService invoke() {
                SentryOptions sentryOptions;
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.ReplayPersistingExecutorServiceThreadFactory());
                Intrinsics.checkNotNull(newSingleThreadScheduledExecutor);
                sentryOptions = ReplayIntegration.this.options;
                if (sentryOptions == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                    sentryOptions = null;
                }
                return new ReplayExecutorService(newSingleThreadScheduledExecutor, sentryOptions);
            }
        });
        this.isEnabled = new AtomicBoolean(false);
        NoOpReplayBreadcrumbConverter noOpReplayBreadcrumbConverter = NoOpReplayBreadcrumbConverter.getInstance();
        Intrinsics.checkNotNullExpressionValue(noOpReplayBreadcrumbConverter, "getInstance(...)");
        this.replayBreadcrumbConverter = noOpReplayBreadcrumbConverter;
        this.mainLooperHandler = new MainLooperHandler(null, 1, null);
        this.state = new AtomicReference<>(new ReplayState(0L, null, null, null, 15, null));
    }

    public /* synthetic */ ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, iCurrentDateProvider, (i & 4) != 0 ? null : function0, (i & 8) != 0 ? null : function1);
    }

    /* compiled from: ReplayIntegration.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$Companion;", "", "()V", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        SentryIntegrationPackageStorage.getInstance().addPackage("maven:io.sentry:sentry-android-replay", "8.55.0");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider) {
        this(ContextKt.appContext(context), dateProvider, null, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
    }

    public /* synthetic */ ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1, Function1 function12, MainLooperHandler mainLooperHandler, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, iCurrentDateProvider, function0, function1, (i & 16) != 0 ? null : function12, (i & 32) != 0 ? null : mainLooperHandler, (i & 64) != 0 ? null : function02);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider, Function0<? extends Recorder> function0, Function1<? super SentryId, ReplayCache> function1, Function1<? super Boolean, ? extends CaptureStrategy> function12, MainLooperHandler mainLooperHandler, Function0<GestureRecorder> function02) {
        this(ContextKt.appContext(context), dateProvider, function0, function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        this.replayCaptureStrategyProvider = function12;
        this.mainLooperHandler = mainLooperHandler == null ? new MainLooperHandler(null, 1, null) : mainLooperHandler;
        this.gestureRecorderProvider = function02;
    }

    public final RootViewsSpy getRootViewsSpy$sentry_android_replay_release() {
        return (RootViewsSpy) this.rootViewsSpy.getValue();
    }

    public final Lazy<ReplayExecutorService> getLazyReplayExecutor$sentry_android_replay_release() {
        return this.lazyReplayExecutor;
    }

    public final ReplayExecutorService getReplayExecutor$sentry_android_replay_release() {
        return this.lazyReplayExecutor.getValue();
    }

    public final Lazy<ReplayExecutorService> getLazyPersistingExecutor$sentry_android_replay_release() {
        return this.lazyPersistingExecutor;
    }

    public final ReplayExecutorService getPersistingExecutor$sentry_android_replay_release() {
        return this.lazyPersistingExecutor.getValue();
    }

    /* renamed from: isEnabled$sentry_android_replay_release, reason: from getter */
    public final AtomicBoolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: isManualPause$sentry_android_replay_release, reason: from getter */
    public final boolean getIsManualPause() {
        return this.isManualPause;
    }

    public final void setManualPause$sentry_android_replay_release(boolean z) {
        this.isManualPause = z;
    }

    public final File getReplayCacheDir() {
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            return captureStrategy.getReplayCacheDir();
        }
        return null;
    }

    @Override // io.sentry.Integration
    public void register(IScopes scopes, SentryOptions options) {
        SentryOptions sentryOptions;
        WindowRecorder windowRecorder;
        GestureRecorder gestureRecorder;
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(options, "options");
        this.options = options;
        if (Build.VERSION.SDK_INT < 26) {
            options.getLogger().log(SentryLevel.INFO, "Session replay is only supported on API 26 and above", new Object[0]);
            return;
        }
        this.scopes = scopes;
        Function0<Recorder> function0 = this.recorderProvider;
        if (function0 == null || (windowRecorder = function0.invoke()) == null) {
            sentryOptions = options;
            windowRecorder = new WindowRecorder(sentryOptions, this, this, this.mainLooperHandler, getReplayExecutor$sentry_android_replay_release());
        } else {
            sentryOptions = options;
        }
        this.recorder = windowRecorder;
        Function0<GestureRecorder> function02 = this.gestureRecorderProvider;
        if (function02 == null || (gestureRecorder = function02.invoke()) == null) {
            gestureRecorder = new GestureRecorder(sentryOptions, this);
        }
        this.gestureRecorder = gestureRecorder;
        this.isEnabled.set(true);
        sentryOptions.getConnectionStatusProvider().addConnectionStatusObserver(this);
        RateLimiter rateLimiter = scopes.getRateLimiter();
        if (rateLimiter != null) {
            rateLimiter.addRateLimitObserver(this);
        }
        IntegrationUtils.addIntegrationToSdkVersion("Replay");
        finalizePreviousReplay();
    }

    @Override // io.sentry.ReplayController
    public boolean isRecording() {
        return this.state.get().isRecording();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startInternal(boolean isFullSession) {
        SentryOptions sentryOptions;
        BufferCaptureStrategy bufferCaptureStrategy;
        CaptureStrategy captureStrategy;
        SentryOptions sentryOptions2;
        if (this.isEnabled.get()) {
            ReplayState replayState = this.state.get();
            SentryOptions sentryOptions3 = null;
            if (!ReplayLifecycleKt.isAllowed(replayState.getLifecycleState(), ReplayLifecycleState.STARTED)) {
                SentryOptions sentryOptions4 = this.options;
                if (sentryOptions4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                } else {
                    sentryOptions3 = sentryOptions4;
                }
                sentryOptions3.getLogger().log(SentryLevel.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                return;
            }
            this.isManualPause = false;
            Function1<? super Boolean, ? extends CaptureStrategy> function1 = this.replayCaptureStrategyProvider;
            if (function1 == null || (captureStrategy = function1.invoke(Boolean.valueOf(isFullSession))) == null) {
                if (isFullSession) {
                    SentryOptions sentryOptions5 = this.options;
                    if (sentryOptions5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("options");
                        sentryOptions2 = null;
                    } else {
                        sentryOptions2 = sentryOptions5;
                    }
                    bufferCaptureStrategy = new SessionCaptureStrategy(sentryOptions2, this.scopes, this.dateProvider, getReplayExecutor$sentry_android_replay_release(), getPersistingExecutor$sentry_android_replay_release(), this.replayCacheProvider);
                } else {
                    SentryOptions sentryOptions6 = this.options;
                    if (sentryOptions6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("options");
                        sentryOptions = null;
                    } else {
                        sentryOptions = sentryOptions6;
                    }
                    bufferCaptureStrategy = new BufferCaptureStrategy(sentryOptions, this.scopes, this.dateProvider, getReplayExecutor$sentry_android_replay_release(), getPersistingExecutor$sentry_android_replay_release(), this.replayCacheProvider);
                }
                captureStrategy = bufferCaptureStrategy;
            }
            CaptureStrategy captureStrategy2 = captureStrategy;
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.start();
            }
            CaptureStrategy.DefaultImpls.start$default(captureStrategy2, 0, null, null, 7, null);
            SentryId currentReplayId = captureStrategy2.getCurrentReplayId();
            AtomicReference<ReplayState> atomicReference = this.state;
            long generation = replayState.getGeneration() + 1;
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.STARTED;
            if (currentReplayId == null) {
                currentReplayId = SentryId.EMPTY_ID;
            }
            SentryId sentryId = currentReplayId;
            Intrinsics.checkNotNull(sentryId);
            atomicReference.set(new ReplayState(generation, replayLifecycleState, sentryId, captureStrategy2));
            registerRootViewListeners();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumeInternal() {
        RateLimiter rateLimiter;
        RateLimiter rateLimiter2;
        ReplayState replayState = this.state.get();
        if (!this.isEnabled.get() || !ReplayLifecycleKt.isAllowed(replayState.getLifecycleState(), ReplayLifecycleState.RESUMED) || this.isManualPause || this.lastKnownConnectionStatus == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
            return;
        }
        IScopes iScopes = this.scopes;
        if (iScopes == null || (rateLimiter2 = iScopes.getRateLimiter()) == null || !rateLimiter2.isActiveForCategory(DataCategory.All)) {
            IScopes iScopes2 = this.scopes;
            if (iScopes2 == null || (rateLimiter = iScopes2.getRateLimiter()) == null || !rateLimiter.isActiveForCategory(DataCategory.Replay)) {
                CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                if (captureStrategy != null) {
                    captureStrategy.resume();
                }
                Recorder recorder = this.recorder;
                if (recorder != null) {
                    recorder.resume();
                }
                AtomicReference<ReplayState> atomicReference = this.state;
                Intrinsics.checkNotNull(replayState);
                atomicReference.set(ReplayState.copy$default(replayState, 0L, ReplayLifecycleState.RESUMED, null, null, 13, null));
            }
        }
    }

    @Override // io.sentry.ReplayController
    public SentryId captureReplay(Boolean isTerminating) {
        final ReplayState replayState = this.state.get();
        if (!this.isEnabled.get() || !replayState.isRecording()) {
            SentryId EMPTY_ID = SentryId.EMPTY_ID;
            Intrinsics.checkNotNullExpressionValue(EMPTY_ID, "EMPTY_ID");
            return EMPTY_ID;
        }
        SentryOptions sentryOptions = null;
        if (Intrinsics.areEqual(replayState.getReplayId(), SentryId.EMPTY_ID)) {
            SentryOptions sentryOptions2 = this.options;
            if (sentryOptions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
            } else {
                sentryOptions = sentryOptions2;
            }
            sentryOptions.getLogger().log(SentryLevel.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
            SentryId EMPTY_ID2 = SentryId.EMPTY_ID;
            Intrinsics.checkNotNullExpressionValue(EMPTY_ID2, "EMPTY_ID");
            return EMPTY_ID2;
        }
        if (replayState.isBuffering()) {
            SentryOptions sentryOptions3 = this.options;
            if (sentryOptions3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
                sentryOptions3 = null;
            }
            if (!sample(sentryOptions3.getSessionReplay().getOnErrorSampleRate())) {
                SentryOptions sentryOptions4 = this.options;
                if (sentryOptions4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                } else {
                    sentryOptions = sentryOptions4;
                }
                sentryOptions.getLogger().log(SentryLevel.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
                SentryId EMPTY_ID3 = SentryId.EMPTY_ID;
                Intrinsics.checkNotNullExpressionValue(EMPTY_ID3, "EMPTY_ID");
                return EMPTY_ID3;
            }
        }
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.replay.ReplayIntegration$$ExternalSyntheticLambda2
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    ReplayIntegration.captureReplay$lambda$0(ReplayIntegration.ReplayState.this, iScope);
                }
            });
        }
        if (!Intrinsics.areEqual((Object) isTerminating, (Object) true)) {
            this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$$inlined$enqueueOnMainThread$1
                @Override // java.lang.Runnable
                public final void run() {
                    ReplayIntegration.this.captureCurrentReplay(replayState.getGeneration(), replayState.getReplayId(), new Function2<CaptureStrategy, Function1<? super Date, ? extends Unit>, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy captureStrategy, Function1<? super Date, ? extends Unit> function1) {
                            invoke2(captureStrategy, (Function1<? super Date, Unit>) function1);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(CaptureStrategy strategy, Function1<? super Date, Unit> onSegmentSent) {
                            Intrinsics.checkNotNullParameter(strategy, "strategy");
                            Intrinsics.checkNotNullParameter(onSegmentSent, "onSegmentSent");
                            strategy.captureReplay(false, onSegmentSent);
                        }
                    });
                }
            });
        } else {
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.captureReplay(true, new Function1<Date, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$2
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Date it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Date date) {
                        invoke2(date);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        return replayState.getReplayId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureReplay$lambda$0(ReplayState replayState, IScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setReplayId(replayState.getReplayId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, io.sentry.android.replay.capture.CaptureStrategy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, io.sentry.android.replay.capture.CaptureStrategy] */
    public final void captureCurrentReplay(final long expectedGeneration, final SentryId expectedReplayId, Function2<? super CaptureStrategy, ? super Function1<? super Date, Unit>, Unit> capture) {
        ReplayState replayState = this.state.get();
        ?? captureStrategy = replayState.getCaptureStrategy();
        if (!replayState.matches(expectedGeneration, expectedReplayId) || captureStrategy == 0) {
            IScopes iScopes = this.scopes;
            if (iScopes != null) {
                iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.replay.ReplayIntegration$$ExternalSyntheticLambda4
                    @Override // io.sentry.ScopeCallback
                    public final void run(IScope iScope) {
                        ReplayIntegration.captureCurrentReplay$lambda$0(SentryId.this, iScope);
                    }
                });
            }
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
                sentryOptions = null;
            }
            sentryOptions.getLogger().log(SentryLevel.INFO, "Replay was stopped or restarted before capture could run, not capturing replay", new Object[0]);
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = captureStrategy;
        capture.invoke(captureStrategy, new Function1<Date, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$captureCurrentReplay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Date date) {
                invoke2(date);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final Date newTimestamp) {
                Intrinsics.checkNotNullParameter(newTimestamp, "newTimestamp");
                final ReplayIntegration replayIntegration = ReplayIntegration.this;
                final long j = expectedGeneration;
                final SentryId sentryId = expectedReplayId;
                final Ref.ObjectRef<CaptureStrategy> objectRef2 = objectRef;
                replayIntegration.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$captureCurrentReplay$2$invoke$$inlined$enqueueOnMainThread$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicReference atomicReference;
                        atomicReference = ReplayIntegration.this.state;
                        ReplayIntegration.ReplayState replayState2 = (ReplayIntegration.ReplayState) atomicReference.get();
                        if (replayState2.matches(j, sentryId) && replayState2.getCaptureStrategy() == objectRef2.element) {
                            CaptureStrategy captureStrategy2 = (CaptureStrategy) objectRef2.element;
                            captureStrategy2.setCurrentSegment(captureStrategy2.getCurrentSegment() + 1);
                            ((CaptureStrategy) objectRef2.element).setSegmentTimestamp(newTimestamp);
                            ((CaptureStrategy) objectRef2.element).setFlushed(true);
                        }
                    }
                });
            }
        });
        objectRef.element = captureStrategy.convert();
        SentryId currentReplayId = ((CaptureStrategy) objectRef.element).getCurrentReplayId();
        AtomicReference<ReplayState> atomicReference = this.state;
        Intrinsics.checkNotNull(replayState);
        if (currentReplayId == null) {
            currentReplayId = SentryId.EMPTY_ID;
        }
        SentryId sentryId = currentReplayId;
        Intrinsics.checkNotNull(sentryId);
        atomicReference.set(ReplayState.copy$default(replayState, 0L, null, sentryId, (CaptureStrategy) objectRef.element, 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureCurrentReplay$lambda$0(SentryId sentryId, IScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getReplayId(), sentryId)) {
            it.setReplayId(SentryId.EMPTY_ID);
        }
    }

    @Override // io.sentry.ReplayController
    public SentryId getReplayId() {
        return this.state.get().getReplayId();
    }

    @Override // io.sentry.ReplayController
    public void setBreadcrumbConverter(ReplayBreadcrumbConverter converter) {
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.replayBreadcrumbConverter = converter;
    }

    @Override // io.sentry.ReplayController
    /* renamed from: getBreadcrumbConverter, reason: from getter */
    public ReplayBreadcrumbConverter getReplayBreadcrumbConverter() {
        return this.replayBreadcrumbConverter;
    }

    @Override // io.sentry.IReplayApi
    public void enableDebugMaskingOverlay() {
        this.debugMaskingEnabled = true;
    }

    @Override // io.sentry.IReplayApi
    public void disableDebugMaskingOverlay() {
        this.debugMaskingEnabled = false;
    }

    @Override // io.sentry.ReplayController
    /* renamed from: isDebugMaskingOverlayEnabled, reason: from getter */
    public boolean getDebugMaskingEnabled() {
        return this.debugMaskingEnabled;
    }

    @Override // io.sentry.ReplayController
    public void registerTraceId(SentryId traceId) {
        CaptureStrategy captureStrategy;
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.registerTraceId(traceId);
        }
    }

    @Override // io.sentry.ReplayController
    public void registerSegmentName(String segmentName) {
        CaptureStrategy captureStrategy;
        Intrinsics.checkNotNullParameter(segmentName, "segmentName");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.registerSegmentName(segmentName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseInternal() {
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && ReplayLifecycleKt.isAllowed(replayState.getLifecycleState(), ReplayLifecycleState.PAUSED)) {
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.pause();
            }
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.pause();
            }
            AtomicReference<ReplayState> atomicReference = this.state;
            Intrinsics.checkNotNull(replayState);
            atomicReference.set(ReplayState.copy$default(replayState, 0L, ReplayLifecycleState.PAUSED, null, null, 13, null));
        }
    }

    static /* synthetic */ void stopInternal$default(ReplayIntegration replayIntegration, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        replayIntegration.stopInternal(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopInternal(boolean resetManualPause) {
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && ReplayLifecycleKt.isAllowed(replayState.getLifecycleState(), ReplayLifecycleState.STOPPED)) {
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
                gestureRecorder.stop();
            }
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.stop();
            }
            if (resetManualPause) {
                this.isManualPause = false;
            }
            AtomicReference<ReplayState> atomicReference = this.state;
            Intrinsics.checkNotNull(replayState);
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.STOPPED;
            SentryId EMPTY_ID = SentryId.EMPTY_ID;
            Intrinsics.checkNotNullExpressionValue(EMPTY_ID, "EMPTY_ID");
            atomicReference.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, EMPTY_ID, null, 1, null));
        }
    }

    @Override // io.sentry.android.replay.ScreenshotRecorderCallback
    public void onScreenshotRecorded(final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.replay.ReplayIntegration$$ExternalSyntheticLambda5
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    ReplayIntegration.onScreenshotRecorded$lambda$0(Ref.ObjectRef.this, iScope);
                }
            });
        }
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            captureStrategy.onScreenshotRecorded(bitmap, new Function2<ReplayCache, Long, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ReplayCache replayCache, Long l) {
                    invoke(replayCache, l.longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ReplayCache onScreenshotRecorded, long j) {
                    SentryOptions sentryOptions;
                    SentryOptions sentryOptions2;
                    Intrinsics.checkNotNullParameter(onScreenshotRecorded, "$this$onScreenshotRecorded");
                    sentryOptions = ReplayIntegration.this.options;
                    SentryOptions sentryOptions3 = null;
                    if (sentryOptions == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("options");
                        sentryOptions = null;
                    }
                    SentryReplayOptions.ReplayFrameObserver frameObserver = sentryOptions.getSessionReplay().getFrameObserver();
                    if (frameObserver != null) {
                        Bitmap bitmap2 = bitmap;
                        Bitmap.Config config = bitmap2.getConfig();
                        Intrinsics.checkNotNull(config);
                        Bitmap copy = bitmap2.copy(config, false);
                        if (copy != null) {
                            try {
                                Hint hint = new Hint();
                                hint.set(TypeCheckHint.REPLAY_FRAME_BITMAP, copy);
                                frameObserver.onMaskedFrameCaptured(hint, j, objectRef.element);
                            } catch (Throwable th) {
                                sentryOptions2 = ReplayIntegration.this.options;
                                if (sentryOptions2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("options");
                                } else {
                                    sentryOptions3 = sentryOptions2;
                                }
                                sentryOptions3.getLogger().log(SentryLevel.ERROR, "Error in ReplayFrameObserver", th);
                                copy.recycle();
                            }
                        }
                    }
                    onScreenshotRecorded.addFrame$sentry_android_replay_release(bitmap, j, objectRef.element);
                }
            });
        }
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.checkCanRecord();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScreenshotRecorded$lambda$0(Ref.ObjectRef objectRef, IScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String screen = it.getScreen();
        objectRef.element = screen != null ? StringsKt.substringAfterLast$default(screen, FilenameUtils.EXTENSION_SEPARATOR, (String) null, 2, (Object) null) : 0;
    }

    @Override // io.sentry.android.replay.ScreenshotRecorderCallback
    public void onScreenshotRecorded(final File screenshot, final long frameTimestamp) {
        Intrinsics.checkNotNullParameter(screenshot, "screenshot");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.replay.ReplayIntegration$$ExternalSyntheticLambda3
                @Override // io.sentry.ScopeCallback
                public final void run(IScope iScope) {
                    ReplayIntegration.onScreenshotRecorded$lambda$2(Ref.ObjectRef.this, iScope);
                }
            });
        }
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            CaptureStrategy.DefaultImpls.onScreenshotRecorded$default(captureStrategy, null, new Function2<ReplayCache, Long, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(ReplayCache replayCache, Long l) {
                    invoke(replayCache, l.longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ReplayCache onScreenshotRecorded, long j) {
                    SentryOptions sentryOptions;
                    Bitmap decodeFile;
                    SentryOptions sentryOptions2;
                    Intrinsics.checkNotNullParameter(onScreenshotRecorded, "$this$onScreenshotRecorded");
                    sentryOptions = ReplayIntegration.this.options;
                    SentryOptions sentryOptions3 = null;
                    if (sentryOptions == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("options");
                        sentryOptions = null;
                    }
                    SentryReplayOptions.ReplayFrameObserver frameObserver = sentryOptions.getSessionReplay().getFrameObserver();
                    if (frameObserver != null && (decodeFile = BitmapFactory.decodeFile(screenshot.getAbsolutePath())) != null) {
                        try {
                            Hint hint = new Hint();
                            hint.set(TypeCheckHint.REPLAY_FRAME_BITMAP, decodeFile);
                            frameObserver.onMaskedFrameCaptured(hint, frameTimestamp, objectRef.element);
                        } catch (Throwable th) {
                            sentryOptions2 = ReplayIntegration.this.options;
                            if (sentryOptions2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("options");
                            } else {
                                sentryOptions3 = sentryOptions2;
                            }
                            sentryOptions3.getLogger().log(SentryLevel.ERROR, "Error in ReplayFrameObserver", th);
                            decodeFile.recycle();
                        }
                    }
                    onScreenshotRecorded.addFrame(screenshot, frameTimestamp, objectRef.element);
                }
            }, 1, null);
        }
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$$inlined$enqueueOnMainThread$2
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.checkCanRecord();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScreenshotRecorded$lambda$2(Ref.ObjectRef objectRef, IScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String screen = it.getScreen();
        objectRef.element = screen != null ? StringsKt.substringAfterLast$default(screen, FilenameUtils.EXTENSION_SEPARATOR, (String) null, 2, (Object) null) : 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.isEnabled.get()) {
            SentryOptions sentryOptions = this.options;
            SentryOptions sentryOptions2 = null;
            if (sentryOptions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
                sentryOptions = null;
            }
            if (sentryOptions.getThreadChecker().isMainThread()) {
                closeInternal();
                shutdownExecutors(false);
                return;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            if (this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    ReplayIntegration.close$lambda$0(ReplayIntegration.this, countDownLatch);
                }
            })) {
                try {
                    SentryOptions sentryOptions3 = this.options;
                    if (sentryOptions3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("options");
                    } else {
                        sentryOptions2 = sentryOptions3;
                    }
                    if (countDownLatch.await(sentryOptions2.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                        shutdownExecutors(true);
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$0(ReplayIntegration replayIntegration, CountDownLatch countDownLatch) {
        try {
            replayIntegration.closeInternal();
        } finally {
            replayIntegration.shutdownExecutors(false);
            countDownLatch.countDown();
        }
    }

    private final void shutdownExecutors(boolean waitForTermination) {
        if (this.lazyReplayExecutor.isInitialized()) {
            if (waitForTermination) {
                getReplayExecutor$sentry_android_replay_release().shutdown();
            } else {
                getReplayExecutor$sentry_android_replay_release().gracefulShutdown();
            }
        }
        if (this.lazyPersistingExecutor.isInitialized()) {
            if (waitForTermination) {
                getPersistingExecutor$sentry_android_replay_release().shutdown();
            } else {
                getPersistingExecutor$sentry_android_replay_release().gracefulShutdown();
            }
        }
    }

    private final void closeInternal() {
        RateLimiter rateLimiter;
        if (ReplayLifecycleKt.isAllowed(this.state.get().getLifecycleState(), ReplayLifecycleState.CLOSED)) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
                sentryOptions = null;
            }
            sentryOptions.getConnectionStatusProvider().removeConnectionStatusObserver(this);
            IScopes iScopes = this.scopes;
            if (iScopes != null && (rateLimiter = iScopes.getRateLimiter()) != null) {
                rateLimiter.removeRateLimitObserver(this);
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
            Intrinsics.checkNotNullExpressionValue(replayState, "get(...)");
            atomicReference.set(ReplayState.copy$default(replayState, 0L, ReplayLifecycleState.CLOSED, null, null, 13, null));
        }
    }

    @Override // io.sentry.android.replay.gestures.TouchRecorderCallback
    public void onTouchEvent(MotionEvent event) {
        CaptureStrategy captureStrategy;
        Intrinsics.checkNotNullParameter(event, "event");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isTouchRecordingAllowed() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.onTouchEvent(event);
        }
    }

    private final void enqueueOnMainThread(final Function0<Unit> block) {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCanRecord() {
        IScopes iScopes;
        IScopes iScopes2;
        RateLimiter rateLimiter;
        RateLimiter rateLimiter2;
        if (this.state.get().getCaptureStrategy() instanceof SessionCaptureStrategy) {
            if (this.lastKnownConnectionStatus == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED || !(((iScopes = this.scopes) == null || (rateLimiter2 = iScopes.getRateLimiter()) == null || !rateLimiter2.isActiveForCategory(DataCategory.All)) && ((iScopes2 = this.scopes) == null || (rateLimiter = iScopes2.getRateLimiter()) == null || !rateLimiter.isActiveForCategory(DataCategory.Replay)))) {
                pauseInternal();
            }
        }
    }

    private final void registerRootViewListeners() {
        if (this.recorder instanceof OnRootViewsChangedListener) {
            CopyOnWriteArrayList<OnRootViewsChangedListener> listeners = getRootViewsSpy$sentry_android_replay_release().getListeners();
            Recorder recorder = this.recorder;
            Intrinsics.checkNotNull(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            listeners.add((OnRootViewsChangedListener) recorder);
        }
        getRootViewsSpy$sentry_android_replay_release().getListeners().add(this.gestureRecorder);
    }

    private final void unregisterRootViewListeners() {
        if (this.recorder instanceof OnRootViewsChangedListener) {
            CopyOnWriteArrayList<OnRootViewsChangedListener> listeners = getRootViewsSpy$sentry_android_replay_release().getListeners();
            Recorder recorder = this.recorder;
            Intrinsics.checkNotNull(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            listeners.remove((OnRootViewsChangedListener) recorder);
        }
        getRootViewsSpy$sentry_android_replay_release().getListeners().remove(this.gestureRecorder);
    }

    static /* synthetic */ void cleanupReplays$default(ReplayIntegration replayIntegration, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        replayIntegration.cleanupReplays(str);
    }

    private final void cleanupReplays(String unfinishedReplayId) {
        File[] listFiles;
        SentryOptions sentryOptions = this.options;
        if (sentryOptions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("options");
            sentryOptions = null;
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null || (listFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        Intrinsics.checkNotNull(listFiles);
        for (File file : listFiles) {
            String name = file.getName();
            Intrinsics.checkNotNull(name);
            if (StringsKt.startsWith$default(name, "replay_", false, 2, (Object) null)) {
                String str = name;
                String sentryId = getReplayId().toString();
                Intrinsics.checkNotNullExpressionValue(sentryId, "toString(...)");
                if (!StringsKt.contains$default((CharSequence) str, (CharSequence) sentryId, false, 2, (Object) null)) {
                    String str2 = unfinishedReplayId;
                    if (StringsKt.isBlank(str2) || !StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                        FileUtils.deleteRecursively(file);
                    }
                }
            }
        }
    }

    private final void finalizePreviousReplay() {
        SentryOptions sentryOptions = this.options;
        SentryOptions sentryOptions2 = null;
        if (sentryOptions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("options");
            sentryOptions = null;
        }
        ISentryExecutorService executorService = sentryOptions.getExecutorService();
        Intrinsics.checkNotNullExpressionValue(executorService, "getExecutorService(...)");
        SentryOptions sentryOptions3 = this.options;
        if (sentryOptions3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("options");
        } else {
            sentryOptions2 = sentryOptions3;
        }
        ExecutorsKt.submitSafely(executorService, sentryOptions2, "ReplayIntegration.finalize_previous_replay", new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.finalizePreviousReplay$lambda$0(ReplayIntegration.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finalizePreviousReplay$lambda$0(ReplayIntegration replayIntegration) {
        SentryOptions sentryOptions;
        CaptureStrategy.ReplaySegment createSegment;
        SentryOptions sentryOptions2 = replayIntegration.options;
        if (sentryOptions2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("options");
            sentryOptions2 = null;
        }
        PersistingScopeObserver findPersistingScopeObserver = sentryOptions2.findPersistingScopeObserver();
        if (findPersistingScopeObserver != null) {
            SentryOptions sentryOptions3 = replayIntegration.options;
            if (sentryOptions3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
                sentryOptions3 = null;
            }
            String str = (String) findPersistingScopeObserver.read(sentryOptions3, PersistingScopeObserver.REPLAY_FILENAME, String.class);
            if (str != null) {
                SentryId sentryId = new SentryId(str);
                if (Intrinsics.areEqual(sentryId, SentryId.EMPTY_ID)) {
                    cleanupReplays$default(replayIntegration, null, 1, null);
                    return;
                }
                ReplayCache.Companion companion = ReplayCache.INSTANCE;
                SentryOptions sentryOptions4 = replayIntegration.options;
                if (sentryOptions4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                    sentryOptions4 = null;
                }
                LastSegmentData fromDisk$sentry_android_replay_release = companion.fromDisk$sentry_android_replay_release(sentryOptions4, sentryId, replayIntegration.replayCacheProvider);
                if (fromDisk$sentry_android_replay_release == null) {
                    cleanupReplays$default(replayIntegration, null, 1, null);
                    return;
                }
                SentryOptions sentryOptions5 = replayIntegration.options;
                if (sentryOptions5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                    sentryOptions5 = null;
                }
                Object read = findPersistingScopeObserver.read(sentryOptions5, PersistingScopeObserver.BREADCRUMBS_FILENAME, List.class);
                List list = read instanceof List ? (List) read : null;
                CaptureStrategy.Companion companion2 = CaptureStrategy.INSTANCE;
                IScopes iScopes = replayIntegration.scopes;
                SentryOptions sentryOptions6 = replayIntegration.options;
                if (sentryOptions6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                    sentryOptions = null;
                } else {
                    sentryOptions = sentryOptions6;
                }
                createSegment = companion2.createSegment(iScopes, sentryOptions, fromDisk$sentry_android_replay_release.getDuration(), fromDisk$sentry_android_replay_release.getTimestamp(), sentryId, fromDisk$sentry_android_replay_release.getId(), fromDisk$sentry_android_replay_release.getRecorderConfig().getRecordingHeight(), fromDisk$sentry_android_replay_release.getRecorderConfig().getRecordingWidth(), fromDisk$sentry_android_replay_release.getReplayType(), fromDisk$sentry_android_replay_release.getCache(), fromDisk$sentry_android_replay_release.getRecorderConfig().getFrameRate(), fromDisk$sentry_android_replay_release.getRecorderConfig().getBitRate(), fromDisk$sentry_android_replay_release.getScreenAtStart(), list, new LinkedList(fromDisk$sentry_android_replay_release.getEvents()), (r39 & 32768) != 0 ? CollectionsKt.emptyList() : null, (r39 & 65536) != 0 ? CollectionsKt.emptyList() : null);
                if (createSegment instanceof CaptureStrategy.ReplaySegment.Created) {
                    Hint createWithTypeCheckHint = HintUtils.createWithTypeCheckHint(new PreviousReplayHint());
                    IScopes iScopes2 = replayIntegration.scopes;
                    Intrinsics.checkNotNull(createWithTypeCheckHint);
                    ((CaptureStrategy.ReplaySegment.Created) createSegment).capture(iScopes2, createWithTypeCheckHint);
                }
                replayIntegration.cleanupReplays(str);
                return;
            }
        }
        cleanupReplays$default(replayIntegration, null, 1, null);
    }

    @Override // io.sentry.android.replay.WindowCallback
    public void onWindowSizeChanged(int width, int height) {
        if (this.isEnabled.get() && this.state.get().isRecording()) {
            SentryOptions sentryOptions = this.options;
            SentryOptions sentryOptions2 = null;
            if (sentryOptions == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
                sentryOptions = null;
            }
            if (sentryOptions.getSessionReplay().isTrackConfiguration()) {
                ScreenshotRecorderConfig.Companion companion = ScreenshotRecorderConfig.INSTANCE;
                Context context = this.context;
                SentryOptions sentryOptions3 = this.options;
                if (sentryOptions3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("options");
                } else {
                    sentryOptions2 = sentryOptions3;
                }
                SentryReplayOptions sessionReplay = sentryOptions2.getSessionReplay();
                Intrinsics.checkNotNullExpressionValue(sessionReplay, "getSessionReplay(...)");
                onConfigurationChanged(companion.fromSize(context, sessionReplay, width, height));
            }
        }
    }

    public final void onConfigurationChanged(ScreenshotRecorderConfig config) {
        Recorder recorder;
        Intrinsics.checkNotNullParameter(config, "config");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording()) {
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.onConfigurationChanged(config);
            }
            Recorder recorder2 = this.recorder;
            if (recorder2 != null) {
                recorder2.onConfigurationChanged(config);
            }
            if (replayState.getLifecycleState() != ReplayLifecycleState.PAUSED || (recorder = this.recorder) == null) {
                return;
            }
            recorder.pause();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sample(Double rate) {
        Random random = this.random.get();
        if (random == null) {
            random = new Random();
            this.random.set(random);
        }
        return SamplingKt.sample(random, rate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ReplayIntegration.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0016\u0010!\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$ReplayState;", "", "generation", "", "lifecycleState", "Lio/sentry/android/replay/ReplayLifecycleState;", "replayId", "Lio/sentry/protocol/SentryId;", "captureStrategy", "Lio/sentry/android/replay/capture/CaptureStrategy;", "(JLio/sentry/android/replay/ReplayLifecycleState;Lio/sentry/protocol/SentryId;Lio/sentry/android/replay/capture/CaptureStrategy;)V", "getCaptureStrategy", "()Lio/sentry/android/replay/capture/CaptureStrategy;", "getGeneration", "()J", "isBuffering", "", "()Z", "isRecording", "isTouchRecordingAllowed", "getLifecycleState", "()Lio/sentry/android/replay/ReplayLifecycleState;", "getReplayId", "()Lio/sentry/protocol/SentryId;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "matches", InAppPurchaseConstants.METHOD_TO_STRING, "", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final /* data */ class ReplayState {
        private final CaptureStrategy captureStrategy;
        private final long generation;
        private final ReplayLifecycleState lifecycleState;
        private final SentryId replayId;

        public ReplayState() {
            this(0L, null, null, null, 15, null);
        }

        public static /* synthetic */ ReplayState copy$default(ReplayState replayState, long j, ReplayLifecycleState replayLifecycleState, SentryId sentryId, CaptureStrategy captureStrategy, int i, Object obj) {
            if ((i & 1) != 0) {
                j = replayState.generation;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                replayLifecycleState = replayState.lifecycleState;
            }
            ReplayLifecycleState replayLifecycleState2 = replayLifecycleState;
            if ((i & 4) != 0) {
                sentryId = replayState.replayId;
            }
            SentryId sentryId2 = sentryId;
            if ((i & 8) != 0) {
                captureStrategy = replayState.captureStrategy;
            }
            return replayState.copy(j2, replayLifecycleState2, sentryId2, captureStrategy);
        }

        /* renamed from: component1, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* renamed from: component2, reason: from getter */
        public final ReplayLifecycleState getLifecycleState() {
            return this.lifecycleState;
        }

        /* renamed from: component3, reason: from getter */
        public final SentryId getReplayId() {
            return this.replayId;
        }

        /* renamed from: component4, reason: from getter */
        public final CaptureStrategy getCaptureStrategy() {
            return this.captureStrategy;
        }

        public final ReplayState copy(long generation, ReplayLifecycleState lifecycleState, SentryId replayId, CaptureStrategy captureStrategy) {
            Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
            Intrinsics.checkNotNullParameter(replayId, "replayId");
            return new ReplayState(generation, lifecycleState, replayId, captureStrategy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReplayState)) {
                return false;
            }
            ReplayState replayState = (ReplayState) other;
            return this.generation == replayState.generation && this.lifecycleState == replayState.lifecycleState && Intrinsics.areEqual(this.replayId, replayState.replayId) && Intrinsics.areEqual(this.captureStrategy, replayState.captureStrategy);
        }

        public int hashCode() {
            int hashCode = ((((Long.hashCode(this.generation) * 31) + this.lifecycleState.hashCode()) * 31) + this.replayId.hashCode()) * 31;
            CaptureStrategy captureStrategy = this.captureStrategy;
            return hashCode + (captureStrategy == null ? 0 : captureStrategy.hashCode());
        }

        public String toString() {
            return "ReplayState(generation=" + this.generation + ", lifecycleState=" + this.lifecycleState + ", replayId=" + this.replayId + ", captureStrategy=" + this.captureStrategy + ')';
        }

        public ReplayState(long j, ReplayLifecycleState lifecycleState, SentryId replayId, CaptureStrategy captureStrategy) {
            Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
            Intrinsics.checkNotNullParameter(replayId, "replayId");
            this.generation = j;
            this.lifecycleState = lifecycleState;
            this.replayId = replayId;
            this.captureStrategy = captureStrategy;
        }

        public final long getGeneration() {
            return this.generation;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ ReplayState(long r7, io.sentry.android.replay.ReplayLifecycleState r9, io.sentry.protocol.SentryId r10, io.sentry.android.replay.capture.CaptureStrategy r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            /*
                r6 = this;
                r13 = r12 & 1
                if (r13 == 0) goto L6
                r7 = 0
            L6:
                r1 = r7
                r7 = r12 & 2
                if (r7 == 0) goto Ld
                io.sentry.android.replay.ReplayLifecycleState r9 = io.sentry.android.replay.ReplayLifecycleState.INITIAL
            Ld:
                r3 = r9
                r7 = r12 & 4
                if (r7 == 0) goto L19
                io.sentry.protocol.SentryId r10 = io.sentry.protocol.SentryId.EMPTY_ID
                java.lang.String r7 = "EMPTY_ID"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r7)
            L19:
                r4 = r10
                r7 = r12 & 8
                if (r7 == 0) goto L1f
                r11 = 0
            L1f:
                r0 = r6
                r5 = r11
                r0.<init>(r1, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.ReplayIntegration.ReplayState.<init>(long, io.sentry.android.replay.ReplayLifecycleState, io.sentry.protocol.SentryId, io.sentry.android.replay.capture.CaptureStrategy, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }

        public final ReplayLifecycleState getLifecycleState() {
            return this.lifecycleState;
        }

        public final SentryId getReplayId() {
            return this.replayId;
        }

        public final CaptureStrategy getCaptureStrategy() {
            return this.captureStrategy;
        }

        public final boolean isBuffering() {
            return this.captureStrategy instanceof BufferCaptureStrategy;
        }

        public final boolean isRecording() {
            return this.lifecycleState.compareTo(ReplayLifecycleState.STARTED) >= 0 && this.lifecycleState.compareTo(ReplayLifecycleState.STOPPED) < 0;
        }

        public final boolean isTouchRecordingAllowed() {
            return this.lifecycleState == ReplayLifecycleState.STARTED || this.lifecycleState == ReplayLifecycleState.RESUMED;
        }

        public final boolean matches(long generation, SentryId replayId) {
            Intrinsics.checkNotNullParameter(replayId, "replayId");
            return isRecording() && this.generation == generation && Intrinsics.areEqual(this.replayId, replayId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ReplayIntegration.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$ReplayExecutorServiceThreadFactory;", "Ljava/util/concurrent/ThreadFactory;", "()V", "cnt", "", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class ReplayExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r) {
            Intrinsics.checkNotNullParameter(r, "r");
            StringBuilder sb = new StringBuilder("SentryReplayIntegration-");
            int i = this.cnt;
            this.cnt = i + 1;
            Thread thread = new Thread(r, sb.append(i).toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ReplayIntegration.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$ReplayPersistingExecutorServiceThreadFactory;", "Ljava/util/concurrent/ThreadFactory;", "()V", "cnt", "", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class ReplayPersistingExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r) {
            Intrinsics.checkNotNullParameter(r, "r");
            StringBuilder sb = new StringBuilder("SentryReplayPersister-");
            int i = this.cnt;
            this.cnt = i + 1;
            Thread thread = new Thread(r, sb.append(i).toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    @Override // io.sentry.IReplayApi
    public void start() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$start$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.startInternal(true);
            }
        });
    }

    @Override // io.sentry.IReplayApi
    public void startBuffering() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$startBuffering$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.startInternal(false);
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void onAppForegrounded(final boolean startNewSession) {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppForegrounded$$inlined$enqueueOnMainThread$1
            /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r6 = this;
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    java.util.concurrent.atomic.AtomicBoolean r0 = r0.getIsEnabled()
                    boolean r0 = r0.get()
                    if (r0 != 0) goto Ld
                    return
                Ld:
                    boolean r0 = r2
                    if (r0 == 0) goto L7d
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    boolean r0 = r0.getIsManualPause()
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    r2 = 1
                    r3 = 0
                    r4 = 0
                    io.sentry.android.replay.ReplayIntegration.stopInternal$default(r1, r3, r2, r4)
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.SentryOptions r2 = io.sentry.android.replay.ReplayIntegration.access$getOptions$p(r1)
                    java.lang.String r5 = "options"
                    if (r2 != 0) goto L2d
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                    r2 = r4
                L2d:
                    io.sentry.SentryReplayOptions r2 = r2.getSessionReplay()
                    java.lang.Double r2 = r2.getSessionSampleRate()
                    boolean r1 = io.sentry.android.replay.ReplayIntegration.access$sample(r1, r2)
                    if (r1 != 0) goto L6c
                    io.sentry.android.replay.ReplayIntegration r2 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.SentryOptions r2 = io.sentry.android.replay.ReplayIntegration.access$getOptions$p(r2)
                    if (r2 != 0) goto L47
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                    r2 = r4
                L47:
                    io.sentry.SentryReplayOptions r2 = r2.getSessionReplay()
                    boolean r2 = r2.isSessionReplayForErrorsEnabled()
                    if (r2 != 0) goto L6c
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.SentryOptions r1 = io.sentry.android.replay.ReplayIntegration.access$getOptions$p(r1)
                    if (r1 != 0) goto L5d
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                    goto L5e
                L5d:
                    r4 = r1
                L5e:
                    io.sentry.ILogger r1 = r4.getLogger()
                    io.sentry.SentryLevel r2 = io.sentry.SentryLevel.INFO
                    java.lang.String r4 = "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified"
                    java.lang.Object[] r3 = new java.lang.Object[r3]
                    r1.log(r2, r4, r3)
                    goto L71
                L6c:
                    io.sentry.android.replay.ReplayIntegration r2 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.android.replay.ReplayIntegration.access$startInternal(r2, r1)
                L71:
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    r1.setManualPause$sentry_android_replay_release(r0)
                    if (r0 == 0) goto L7d
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.android.replay.ReplayIntegration.access$pauseInternal(r0)
                L7d:
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.android.replay.ReplayIntegration.access$resumeInternal(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.ReplayIntegration$onAppForegrounded$$inlined$enqueueOnMainThread$1.run():void");
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void onAppBackgrounded() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppBackgrounded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.pauseInternal();
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void onAppSessionEnded() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppSessionEnded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.stopInternal(false);
            }
        });
    }

    @Override // io.sentry.IReplayApi
    public void resume() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$resume$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.setManualPause$sentry_android_replay_release(false);
                ReplayIntegration.this.resumeInternal();
            }
        });
    }

    @Override // io.sentry.IReplayApi
    public void flush() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$flush$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                atomicReference = ReplayIntegration.this.state;
                ReplayIntegration.ReplayState replayState = (ReplayIntegration.ReplayState) atomicReference.get();
                if (!replayState.isRecording()) {
                    ReplayIntegration.this.startInternal(true);
                } else {
                    ReplayIntegration.this.captureCurrentReplay(replayState.getGeneration(), replayState.getReplayId(), new Function2<CaptureStrategy, Function1<? super Date, ? extends Unit>, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$flush$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(CaptureStrategy captureStrategy, Function1<? super Date, ? extends Unit> function1) {
                            invoke2(captureStrategy, (Function1<? super Date, Unit>) function1);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(CaptureStrategy strategy, Function1<? super Date, Unit> onSegmentSent) {
                            Intrinsics.checkNotNullParameter(strategy, "strategy");
                            Intrinsics.checkNotNullParameter(onSegmentSent, "onSegmentSent");
                            strategy.flush(onSegmentSent);
                        }
                    });
                }
            }
        });
    }

    @Override // io.sentry.IReplayApi
    public void pause() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$pause$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.setManualPause$sentry_android_replay_release(true);
                ReplayIntegration.this.pauseInternal();
            }
        });
    }

    @Override // io.sentry.IReplayApi
    public void stop() {
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$stop$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.stopInternal$default(ReplayIntegration.this, false, 1, null);
            }
        });
    }

    @Override // io.sentry.IConnectionStatusProvider.IConnectionStatusObserver
    public void onConnectionStatusChanged(final IConnectionStatusProvider.ConnectionStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onConnectionStatusChanged$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                ReplayIntegration.this.lastKnownConnectionStatus = status;
                atomicReference = ReplayIntegration.this.state;
                if (((ReplayIntegration.ReplayState) atomicReference.get()).getCaptureStrategy() instanceof SessionCaptureStrategy) {
                    if (status == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                        ReplayIntegration.this.pauseInternal();
                    } else {
                        ReplayIntegration.this.resumeInternal();
                    }
                }
            }
        });
    }

    @Override // io.sentry.transport.RateLimiter.IRateLimitObserver
    public void onRateLimitChanged(final RateLimiter rateLimiter) {
        Intrinsics.checkNotNullParameter(rateLimiter, "rateLimiter");
        this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onRateLimitChanged$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                atomicReference = ReplayIntegration.this.state;
                if (((ReplayIntegration.ReplayState) atomicReference.get()).getCaptureStrategy() instanceof SessionCaptureStrategy) {
                    if (rateLimiter.isActiveForCategory(DataCategory.All) || rateLimiter.isActiveForCategory(DataCategory.Replay)) {
                        ReplayIntegration.this.pauseInternal();
                    } else {
                        ReplayIntegration.this.resumeInternal();
                    }
                }
            }
        });
    }
}
