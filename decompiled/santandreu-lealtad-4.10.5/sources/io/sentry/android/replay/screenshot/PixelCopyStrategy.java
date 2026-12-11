package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import com.onesignal.core.internal.config.ConfigModelStoreKt;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.replay.ExecutorProvider;
import io.sentry.android.replay.ScreenshotRecorderCallback;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.WindowsKt;
import io.sentry.android.replay.util.DebugOverlayDrawable;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.MaskRenderer;
import io.sentry.android.replay.util.ReplayRunnable;
import io.sentry.android.replay.util.ViewsKt;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PixelCopyStrategy.kt */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u0000 S2\u00020\u0001:\u0002STB?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ \u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010=\u001a\u00020\u000e2\u0006\u00107\u001a\u000208H\u0017J.\u0010>\u001a\u00020\u000e2\u0006\u00107\u001a\u0002082\f\u0010?\u001a\b\u0012\u0004\u0012\u00020A0@2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<H\u0003J\b\u0010B\u001a\u00020\u000eH\u0002J\b\u0010C\u001a\u00020\u000eH\u0016JE\u0010D\u001a\u00020\u000e2\u0006\u00107\u001a\u0002082\u000e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0F2\u0006\u00109\u001a\u00020:2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020I2\u0006\u0010;\u001a\u00020<H\u0002¢\u0006\u0002\u0010KJ\b\u0010L\u001a\u00020\u000eH\u0016J\b\u0010M\u001a\u00020\u000eH\u0002J\b\u0010\u001c\u001a\u00020<H\u0016J\b\u0010N\u001a\u00020\u000eH\u0016J\u001d\u0010O\u001a\u00020\u000e2\u000e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G0FH\u0002¢\u0006\u0002\u0010PJ\b\u0010Q\u001a\u00020\u000eH\u0002J\b\u0010R\u001a\u00020<H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u0017\u001a\u0004\b#\u0010$R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0017\u001a\u0004\b*\u0010+R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lio/sentry/android/replay/screenshot/PixelCopyStrategy;", "Lio/sentry/android/replay/screenshot/ScreenshotStrategy;", "executorProvider", "Lio/sentry/android/replay/ExecutorProvider;", "screenshotRecorderCallback", "Lio/sentry/android/replay/ScreenshotRecorderCallback;", "options", "Lio/sentry/SentryOptions;", ConfigModelStoreKt.CONFIG_NAME_SPACE, "Lio/sentry/android/replay/ScreenshotRecorderConfig;", "debugOverlayDrawable", "Lio/sentry/android/replay/util/DebugOverlayDrawable;", "markContentChanged", "Lkotlin/Function0;", "", "(Lio/sentry/android/replay/ExecutorProvider;Lio/sentry/android/replay/ScreenshotRecorderCallback;Lio/sentry/SentryOptions;Lio/sentry/android/replay/ScreenshotRecorderConfig;Lio/sentry/android/replay/util/DebugOverlayDrawable;Lkotlin/jvm/functions/Function0;)V", "contentChanged", "Ljava/util/concurrent/atomic/AtomicBoolean;", "dstOverPaint", "Landroid/graphics/Paint;", "getDstOverPaint", "()Landroid/graphics/Paint;", "dstOverPaint$delegate", "Lkotlin/Lazy;", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "frameInFlight", "isClosed", "lastCaptureSuccessful", "mainLooperHandler", "Lio/sentry/android/replay/util/MainLooperHandler;", "maskRenderer", "Lio/sentry/android/replay/util/MaskRenderer;", "prescaledMatrix", "Landroid/graphics/Matrix;", "getPrescaledMatrix", "()Landroid/graphics/Matrix;", "prescaledMatrix$delegate", "screenshot", "Landroid/graphics/Bitmap;", "screenshotCanvas", "Landroid/graphics/Canvas;", "getScreenshotCanvas", "()Landroid/graphics/Canvas;", "screenshotCanvas$delegate", "svLocation", "", "tmpDstRect", "Landroid/graphics/RectF;", "tmpSrcRect", "Landroid/graphics/Rect;", "unstableCaptures", "Ljava/util/concurrent/atomic/AtomicInteger;", "windowLocation", "applyMaskingAndNotify", "root", "Landroid/view/View;", "viewHierarchy", "Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;", "resetUnstableCaptures", "", "capture", "captureSurfaceViews", "surfaceViewNodes", "", "Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode$SurfaceViewHierarchyNode;", "cleanUpIfIdle", "close", "compositeSurfaceViewsAndMask", "captures", "", "Lio/sentry/android/replay/screenshot/PixelCopyStrategy$SurfaceViewCapture;", "windowX", "", "windowY", "(Landroid/view/View;[Lio/sentry/android/replay/screenshot/PixelCopyStrategy$SurfaceViewCapture;Lio/sentry/android/replay/viewhierarchy/ViewHierarchyNode;IIZ)V", "emitLastScreenshot", "finishFrame", "onContentChanged", "recycleCaptures", "([Lio/sentry/android/replay/screenshot/PixelCopyStrategy$SurfaceViewCapture;)V", "scheduleCleanup", "shouldSkipUnstableCapture", "Companion", "SurfaceViewCapture", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PixelCopyStrategy implements ScreenshotStrategy {

    @Deprecated
    public static final int MAX_UNSTABLE_CAPTURES_TO_SKIP = 1;
    private final ScreenshotRecorderConfig config;
    private final AtomicBoolean contentChanged;
    private final DebugOverlayDrawable debugOverlayDrawable;

    /* renamed from: dstOverPaint$delegate, reason: from kotlin metadata */
    private final Lazy dstOverPaint;
    private final ScheduledExecutorService executor;
    private final AtomicBoolean frameInFlight;
    private final AtomicBoolean isClosed;
    private final AtomicBoolean lastCaptureSuccessful;
    private final MainLooperHandler mainLooperHandler;
    private final Function0<Unit> markContentChanged;
    private final MaskRenderer maskRenderer;
    private final SentryOptions options;

    /* renamed from: prescaledMatrix$delegate, reason: from kotlin metadata */
    private final Lazy prescaledMatrix;
    private final Bitmap screenshot;

    /* renamed from: screenshotCanvas$delegate, reason: from kotlin metadata */
    private final Lazy screenshotCanvas;
    private final ScreenshotRecorderCallback screenshotRecorderCallback;
    private final int[] svLocation;
    private final RectF tmpDstRect;
    private final Rect tmpSrcRect;
    private final AtomicInteger unstableCaptures;
    private final int[] windowLocation;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public PixelCopyStrategy(ExecutorProvider executorProvider, ScreenshotRecorderCallback screenshotRecorderCallback, SentryOptions options, ScreenshotRecorderConfig config, DebugOverlayDrawable debugOverlayDrawable, Function0<Unit> markContentChanged) {
        Bitmap.Config config2;
        Intrinsics.checkNotNullParameter(executorProvider, "executorProvider");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(debugOverlayDrawable, "debugOverlayDrawable");
        Intrinsics.checkNotNullParameter(markContentChanged, "markContentChanged");
        this.screenshotRecorderCallback = screenshotRecorderCallback;
        this.options = options;
        this.config = config;
        this.debugOverlayDrawable = debugOverlayDrawable;
        this.markContentChanged = markContentChanged;
        this.executor = executorProvider.getExecutor();
        this.mainLooperHandler = executorProvider.getMainLooperHandler();
        int recordingWidth = config.getRecordingWidth();
        int recordingHeight = config.getRecordingHeight();
        if (options.getSessionReplay().isCaptureSurfaceViews()) {
            config2 = Bitmap.Config.ARGB_8888;
        } else {
            config2 = Bitmap.Config.RGB_565;
        }
        Bitmap createBitmap = Bitmap.createBitmap(recordingWidth, recordingHeight, config2);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        this.screenshot = createBitmap;
        this.prescaledMatrix = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Matrix>() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$prescaledMatrix$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Matrix invoke() {
                ScreenshotRecorderConfig screenshotRecorderConfig;
                ScreenshotRecorderConfig screenshotRecorderConfig2;
                Matrix matrix = new Matrix();
                PixelCopyStrategy pixelCopyStrategy = PixelCopyStrategy.this;
                screenshotRecorderConfig = pixelCopyStrategy.config;
                float scaleFactorX = screenshotRecorderConfig.getScaleFactorX();
                screenshotRecorderConfig2 = pixelCopyStrategy.config;
                matrix.preScale(scaleFactorX, screenshotRecorderConfig2.getScaleFactorY());
                return matrix;
            }
        });
        this.lastCaptureSuccessful = new AtomicBoolean(false);
        this.maskRenderer = new MaskRenderer();
        this.contentChanged = new AtomicBoolean(false);
        this.unstableCaptures = new AtomicInteger(0);
        this.isClosed = new AtomicBoolean(false);
        this.frameInFlight = new AtomicBoolean(false);
        this.dstOverPaint = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Paint>() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$dstOverPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Paint invoke() {
                Paint paint = new Paint();
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
                return paint;
            }
        });
        this.screenshotCanvas = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Canvas>() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$screenshotCanvas$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Canvas invoke() {
                Bitmap bitmap;
                bitmap = PixelCopyStrategy.this.screenshot;
                return new Canvas(bitmap);
            }
        });
        this.tmpSrcRect = new Rect();
        this.tmpDstRect = new RectF();
        this.windowLocation = new int[2];
        this.svLocation = new int[2];
    }

    public /* synthetic */ PixelCopyStrategy(ExecutorProvider executorProvider, ScreenshotRecorderCallback screenshotRecorderCallback, SentryOptions sentryOptions, ScreenshotRecorderConfig screenshotRecorderConfig, DebugOverlayDrawable debugOverlayDrawable, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(executorProvider, screenshotRecorderCallback, sentryOptions, screenshotRecorderConfig, debugOverlayDrawable, (i & 32) != 0 ? new Function0<Unit>() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy.1
            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        } : anonymousClass1);
    }

    /* compiled from: PixelCopyStrategy.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lio/sentry/android/replay/screenshot/PixelCopyStrategy$Companion;", "", "()V", "MAX_UNSTABLE_CAPTURES_TO_SKIP", "", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final Matrix getPrescaledMatrix() {
        return (Matrix) this.prescaledMatrix.getValue();
    }

    private final Paint getDstOverPaint() {
        return (Paint) this.dstOverPaint.getValue();
    }

    private final Canvas getScreenshotCanvas() {
        return (Canvas) this.screenshotCanvas.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PixelCopyStrategy.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lio/sentry/android/replay/screenshot/PixelCopyStrategy$SurfaceViewCapture;", "", "bitmap", "Landroid/graphics/Bitmap;", "x", "", "y", "(Landroid/graphics/Bitmap;II)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getX", "()I", "getY", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    static final class SurfaceViewCapture {
        private final Bitmap bitmap;
        private final int x;
        private final int y;

        public SurfaceViewCapture(Bitmap bitmap, int i, int i2) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.bitmap = bitmap;
            this.x = i;
            this.y = i2;
        }

        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public final int getX() {
            return this.x;
        }

        public final int getY() {
            return this.y;
        }
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void capture(final View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        Window phoneWindow = WindowsKt.getPhoneWindow(root);
        if (phoneWindow == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (!this.frameInFlight.compareAndSet(false, true)) {
            this.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy capture is already in flight, skipping", new Object[0]);
            this.markContentChanged.invoke();
            return;
        }
        if (this.isClosed.get()) {
            this.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", new Object[0]);
            finishFrame();
            return;
        }
        try {
            this.contentChanged.set(false);
            PixelCopy.request(phoneWindow, this.screenshot, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$$ExternalSyntheticLambda0
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i) {
                    PixelCopyStrategy.capture$lambda$0(PixelCopyStrategy.this, root, i);
                }
            }, this.mainLooperHandler.getHandler());
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.WARNING, "Failed to capture replay recording", th);
            this.unstableCaptures.set(0);
            this.lastCaptureSuccessful.set(false);
            finishFrame();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void capture$lambda$0(final PixelCopyStrategy pixelCopyStrategy, final View view, int i) {
        if (pixelCopyStrategy.isClosed.get()) {
            pixelCopyStrategy.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", new Object[0]);
            pixelCopyStrategy.finishFrame();
            return;
        }
        if (i != 0) {
            pixelCopyStrategy.options.getLogger().log(SentryLevel.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i));
            pixelCopyStrategy.unstableCaptures.set(0);
            pixelCopyStrategy.lastCaptureSuccessful.set(false);
            pixelCopyStrategy.finishFrame();
            return;
        }
        final boolean z = pixelCopyStrategy.contentChanged.get();
        if (z && pixelCopyStrategy.shouldSkipUnstableCapture()) {
            pixelCopyStrategy.finishFrame();
            return;
        }
        try {
            ViewHierarchyNode.Companion companion = ViewHierarchyNode.INSTANCE;
            SentryReplayOptions sessionReplay = pixelCopyStrategy.options.getSessionReplay();
            Intrinsics.checkNotNullExpressionValue(sessionReplay, "getSessionReplay(...)");
            final ViewHierarchyNode fromView = companion.fromView(view, null, 0, sessionReplay);
            ArrayList arrayList = pixelCopyStrategy.options.getSessionReplay().isCaptureSurfaceViews() ? new ArrayList() : null;
            SentryReplayOptions sessionReplay2 = pixelCopyStrategy.options.getSessionReplay();
            Intrinsics.checkNotNullExpressionValue(sessionReplay2, "getSessionReplay(...)");
            ILogger logger = pixelCopyStrategy.options.getLogger();
            Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
            ViewsKt.traverse(view, fromView, sessionReplay2, logger, arrayList);
            ArrayList arrayList2 = arrayList;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                pixelCopyStrategy.markContentChanged.invoke();
                pixelCopyStrategy.captureSurfaceViews(view, arrayList, fromView, !z);
                return;
            }
            if (pixelCopyStrategy.executor.submit(new ReplayRunnable("screenshot_recorder.mask", new Runnable() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    PixelCopyStrategy.capture$lambda$0$0(PixelCopyStrategy.this, view, fromView, z);
                }
            })) == null) {
                pixelCopyStrategy.finishFrame();
            }
        } catch (RuntimeException e) {
            pixelCopyStrategy.options.getLogger().log(SentryLevel.WARNING, "Failed to process replay frame", e);
            pixelCopyStrategy.finishFrame();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void capture$lambda$0$0(PixelCopyStrategy pixelCopyStrategy, View view, ViewHierarchyNode viewHierarchyNode, boolean z) {
        try {
            pixelCopyStrategy.applyMaskingAndNotify(view, viewHierarchyNode, !z);
        } finally {
            pixelCopyStrategy.finishFrame();
        }
    }

    private final boolean shouldSkipUnstableCapture() {
        if (this.unstableCaptures.incrementAndGet() > 1) {
            return false;
        }
        this.options.getLogger().log(SentryLevel.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
        this.lastCaptureSuccessful.set(false);
        return true;
    }

    private final void applyMaskingAndNotify(final View root, ViewHierarchyNode viewHierarchy, boolean resetUnstableCaptures) {
        if (this.isClosed.get() || this.screenshot.isRecycled()) {
            this.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping masking", new Object[0]);
            return;
        }
        final List<Rect> renderMasks = this.maskRenderer.renderMasks(this.screenshot, viewHierarchy, getPrescaledMatrix());
        if (this.options.getReplayController().isDebugMaskingOverlayEnabled()) {
            this.mainLooperHandler.post(new Runnable() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    PixelCopyStrategy.applyMaskingAndNotify$lambda$0(PixelCopyStrategy.this, root, renderMasks);
                }
            });
        }
        ScreenshotRecorderCallback screenshotRecorderCallback = this.screenshotRecorderCallback;
        if (screenshotRecorderCallback != null) {
            screenshotRecorderCallback.onScreenshotRecorded(this.screenshot);
        }
        this.lastCaptureSuccessful.set(true);
        this.contentChanged.set(false);
        if (resetUnstableCaptures) {
            this.unstableCaptures.set(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyMaskingAndNotify$lambda$0(PixelCopyStrategy pixelCopyStrategy, View view, List list) {
        if (pixelCopyStrategy.debugOverlayDrawable.getCallback() == null) {
            view.getOverlay().add(pixelCopyStrategy.debugOverlayDrawable);
        }
        pixelCopyStrategy.debugOverlayDrawable.updateMasks(list);
        view.postInvalidate();
    }

    private final void captureSurfaceViews(final View root, List<ViewHierarchyNode.SurfaceViewHierarchyNode> surfaceViewNodes, final ViewHierarchyNode viewHierarchy, final boolean resetUnstableCaptures) {
        SurfaceViewCapture[] surfaceViewCaptureArr;
        AtomicInteger atomicInteger;
        final PixelCopyStrategy pixelCopyStrategy;
        SurfaceHolder holder;
        PixelCopyStrategy pixelCopyStrategy2 = this;
        root.getLocationOnScreen(pixelCopyStrategy2.windowLocation);
        int[] iArr = pixelCopyStrategy2.windowLocation;
        char c = 0;
        int i = iArr[0];
        int i2 = iArr[1];
        SurfaceViewCapture[] surfaceViewCaptureArr2 = new SurfaceViewCapture[surfaceViewNodes.size()];
        AtomicInteger atomicInteger2 = new AtomicInteger(surfaceViewNodes.size());
        Iterator<T> it = surfaceViewNodes.iterator();
        final SurfaceViewCapture[] surfaceViewCaptureArr3 = surfaceViewCaptureArr2;
        final int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            SurfaceView surfaceView = ((ViewHierarchyNode.SurfaceViewHierarchyNode) it.next()).getSurfaceViewRef().get();
            final Bitmap bitmap = null;
            Surface surface = (surfaceView == null || (holder = surfaceView.getHolder()) == null) ? null : holder.getSurface();
            if (surfaceView == null || surface == null) {
                pixelCopyStrategy2 = this;
            } else if (surface.isValid()) {
                try {
                    bitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                    try {
                        surfaceView.getLocationOnScreen(pixelCopyStrategy2.svLocation);
                        int[] iArr2 = pixelCopyStrategy2.svLocation;
                        try {
                            final int i5 = iArr2[c];
                            final int i6 = iArr2[1];
                            final int i7 = i;
                            final int i8 = i2;
                            final AtomicInteger atomicInteger3 = atomicInteger2;
                            pixelCopyStrategy = this;
                            try {
                                PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$$ExternalSyntheticLambda2
                                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                    public final void onPixelCopyFinished(int i9) {
                                        PixelCopyStrategy.captureSurfaceViews$lambda$0(PixelCopyStrategy.this, bitmap, surfaceViewCaptureArr3, i3, i5, i6, atomicInteger3, root, viewHierarchy, i7, i8, resetUnstableCaptures, i9);
                                    }
                                };
                                atomicInteger = atomicInteger3;
                                i = i7;
                                i2 = i8;
                                try {
                                    PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, pixelCopyStrategy.mainLooperHandler.getHandler());
                                    atomicInteger2 = atomicInteger;
                                } catch (Throwable th) {
                                    th = th;
                                    bitmap = bitmap;
                                    pixelCopyStrategy.options.getLogger().log(SentryLevel.WARNING, "Failed to capture SurfaceView", th);
                                    if (bitmap != null) {
                                        bitmap.recycle();
                                    }
                                    PixelCopyStrategy pixelCopyStrategy3 = pixelCopyStrategy;
                                    atomicInteger2 = atomicInteger;
                                    surfaceViewCaptureArr = surfaceViewCaptureArr3;
                                    captureSurfaceViews$onCaptureComplete(atomicInteger2, pixelCopyStrategy3, root, surfaceViewCaptureArr, viewHierarchy, i, i2, resetUnstableCaptures);
                                    surfaceViewCaptureArr3 = surfaceViewCaptureArr;
                                    c = 0;
                                    pixelCopyStrategy2 = this;
                                    i3 = i4;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                atomicInteger = atomicInteger3;
                                i = i7;
                                i2 = i8;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            atomicInteger = atomicInteger2;
                            pixelCopyStrategy = this;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        atomicInteger = atomicInteger2;
                        pixelCopyStrategy = pixelCopyStrategy2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    atomicInteger = atomicInteger2;
                    pixelCopyStrategy = pixelCopyStrategy2;
                }
                c = 0;
                pixelCopyStrategy2 = this;
                i3 = i4;
            }
            surfaceViewCaptureArr = surfaceViewCaptureArr3;
            captureSurfaceViews$onCaptureComplete(atomicInteger2, pixelCopyStrategy2, root, surfaceViewCaptureArr, viewHierarchy, i, i2, resetUnstableCaptures);
            surfaceViewCaptureArr3 = surfaceViewCaptureArr;
            c = 0;
            pixelCopyStrategy2 = this;
            i3 = i4;
        }
    }

    private static final void captureSurfaceViews$onCaptureComplete(AtomicInteger atomicInteger, PixelCopyStrategy pixelCopyStrategy, View view, SurfaceViewCapture[] surfaceViewCaptureArr, ViewHierarchyNode viewHierarchyNode, int i, int i2, boolean z) {
        if (atomicInteger.decrementAndGet() == 0) {
            pixelCopyStrategy.compositeSurfaceViewsAndMask(view, surfaceViewCaptureArr, viewHierarchyNode, i, i2, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureSurfaceViews$lambda$0(PixelCopyStrategy pixelCopyStrategy, Bitmap bitmap, SurfaceViewCapture[] surfaceViewCaptureArr, int i, int i2, int i3, AtomicInteger atomicInteger, View view, ViewHierarchyNode viewHierarchyNode, int i4, int i5, boolean z, int i6) {
        if (pixelCopyStrategy.isClosed.get()) {
            bitmap.recycle();
            captureSurfaceViews$onCaptureComplete(atomicInteger, pixelCopyStrategy, view, surfaceViewCaptureArr, viewHierarchyNode, i4, i5, z);
            return;
        }
        if (i6 == 0) {
            surfaceViewCaptureArr[i] = new SurfaceViewCapture(bitmap, i2, i3);
        } else {
            bitmap.recycle();
            pixelCopyStrategy.options.getLogger().log(SentryLevel.INFO, "Failed to capture SurfaceView: %d", Integer.valueOf(i6));
        }
        captureSurfaceViews$onCaptureComplete(atomicInteger, pixelCopyStrategy, view, surfaceViewCaptureArr, viewHierarchyNode, i4, i5, z);
    }

    private final void compositeSurfaceViewsAndMask(final View root, final SurfaceViewCapture[] captures, final ViewHierarchyNode viewHierarchy, final int windowX, final int windowY, final boolean resetUnstableCaptures) {
        if (this.executor.submit(new ReplayRunnable("screenshot_recorder.composite", new Runnable() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PixelCopyStrategy.compositeSurfaceViewsAndMask$lambda$0(PixelCopyStrategy.this, captures, windowX, windowY, root, viewHierarchy, resetUnstableCaptures);
            }
        })) == null) {
            recycleCaptures(captures);
            finishFrame();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void compositeSurfaceViewsAndMask$lambda$0(PixelCopyStrategy pixelCopyStrategy, SurfaceViewCapture[] surfaceViewCaptureArr, int i, int i2, View view, ViewHierarchyNode viewHierarchyNode, boolean z) {
        try {
            if (!pixelCopyStrategy.isClosed.get() && !pixelCopyStrategy.screenshot.isRecycled()) {
                for (SurfaceViewCapture surfaceViewCapture : surfaceViewCaptureArr) {
                    if (surfaceViewCapture != null && !surfaceViewCapture.getBitmap().isRecycled()) {
                        PixelCopyStrategyKt.compositeSurfaceViewInto(pixelCopyStrategy.getScreenshotCanvas(), pixelCopyStrategy.getDstOverPaint(), pixelCopyStrategy.tmpSrcRect, pixelCopyStrategy.tmpDstRect, surfaceViewCapture.getBitmap(), surfaceViewCapture.getX(), surfaceViewCapture.getY(), i, i2, pixelCopyStrategy.config.getScaleFactorX(), pixelCopyStrategy.config.getScaleFactorY());
                        surfaceViewCapture.getBitmap().recycle();
                    }
                }
                pixelCopyStrategy.applyMaskingAndNotify(view, viewHierarchyNode, z);
                return;
            }
            pixelCopyStrategy.options.getLogger().log(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping compositing", new Object[0]);
            pixelCopyStrategy.recycleCaptures(surfaceViewCaptureArr);
        } finally {
            pixelCopyStrategy.finishFrame();
        }
    }

    private final void recycleCaptures(SurfaceViewCapture[] captures) {
        for (SurfaceViewCapture surfaceViewCapture : captures) {
            if (surfaceViewCapture != null && !surfaceViewCapture.getBitmap().isRecycled()) {
                surfaceViewCapture.getBitmap().recycle();
            }
        }
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void onContentChanged() {
        this.contentChanged.set(true);
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public boolean lastCaptureSuccessful() {
        return this.lastCaptureSuccessful.get();
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void emitLastScreenshot() {
        if (this.frameInFlight.compareAndSet(false, true)) {
            if (!lastCaptureSuccessful() || this.screenshot.isRecycled()) {
                finishFrame();
            } else if (this.executor.submit(new ReplayRunnable("PixelCopyStrategy.emit", new Runnable() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    PixelCopyStrategy.emitLastScreenshot$lambda$0(PixelCopyStrategy.this);
                }
            })) == null) {
                finishFrame();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void emitLastScreenshot$lambda$0(PixelCopyStrategy pixelCopyStrategy) {
        try {
            ScreenshotRecorderCallback screenshotRecorderCallback = pixelCopyStrategy.screenshotRecorderCallback;
            if (screenshotRecorderCallback != null) {
                screenshotRecorderCallback.onScreenshotRecorded(pixelCopyStrategy.screenshot);
            }
        } finally {
            pixelCopyStrategy.finishFrame();
        }
    }

    @Override // io.sentry.android.replay.screenshot.ScreenshotStrategy
    public void close() {
        this.isClosed.set(true);
        this.unstableCaptures.set(0);
        cleanUpIfIdle();
    }

    private final void finishFrame() {
        this.frameInFlight.set(false);
        if (this.isClosed.get()) {
            cleanUpIfIdle();
        }
    }

    private final void cleanUpIfIdle() {
        if (this.frameInFlight.compareAndSet(false, true)) {
            scheduleCleanup();
        }
    }

    private final void scheduleCleanup() {
        ReplayRunnable replayRunnable = new ReplayRunnable("PixelCopyStrategy.close", new Runnable() { // from class: io.sentry.android.replay.screenshot.PixelCopyStrategy$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                PixelCopyStrategy.scheduleCleanup$lambda$0(PixelCopyStrategy.this);
            }
        });
        if (this.executor.submit(replayRunnable) == null) {
            replayRunnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleCleanup$lambda$0(PixelCopyStrategy pixelCopyStrategy) {
        if (!pixelCopyStrategy.screenshot.isRecycled()) {
            synchronized (pixelCopyStrategy.screenshot) {
                if (!pixelCopyStrategy.screenshot.isRecycled()) {
                    pixelCopyStrategy.screenshot.recycle();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
        pixelCopyStrategy.maskRenderer.close();
    }
}
