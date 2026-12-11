package io.sentry.android.core;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.android.core.internal.util.AndroidCurrentDateProvider;
import io.sentry.android.core.internal.util.Debouncer;
import io.sentry.android.core.internal.util.ScreenshotUtils;
import io.sentry.android.replay.util.ViewsKt;
import io.sentry.android.replay.viewhierarchy.ViewHierarchyNode;
import io.sentry.protocol.SentryTransaction;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public final class ScreenshotEventProcessor implements EventProcessor {
    private static final int DEBOUNCE_MAX_EXECUTIONS = 3;
    private static final long DEBOUNCE_WAIT_TIME_MS = 2000;
    private static final long MASKING_TIMEOUT_MS = 2000;
    private final BuildInfoProvider buildInfoProvider;
    private final boolean isReplayAvailable;
    private final SentryAndroidOptions options;
    private final AtomicBoolean isReplayModuleAbsenceLogged = new AtomicBoolean(false);
    private final Debouncer debouncer = new Debouncer(AndroidCurrentDateProvider.getInstance(), 2000, 3);

    @Override // io.sentry.EventProcessor
    public SentryTransaction process(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, BuildInfoProvider buildInfoProvider, boolean z) {
        this.options = (SentryAndroidOptions) Objects.requireNonNull(sentryAndroidOptions, "SentryAndroidOptions is required");
        this.buildInfoProvider = (BuildInfoProvider) Objects.requireNonNull(buildInfoProvider, "BuildInfoProvider is required");
        this.isReplayAvailable = z;
        if (sentryAndroidOptions.isAttachScreenshot()) {
            IntegrationUtils.addIntegrationToSdkVersion("Screenshot");
        }
    }

    private boolean isMaskingEnabled() {
        return !this.options.getScreenshot().getMaskViewClasses().isEmpty() && this.isReplayAvailable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a0, code lost:
    
        if (r2 == null) goto L42;
     */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.SentryEvent process(io.sentry.SentryEvent r6, io.sentry.Hint r7) {
        /*
            r5 = this;
            boolean r0 = r6.isErrored()
            if (r0 != 0) goto L8
            goto Lb8
        L8:
            io.sentry.android.core.SentryAndroidOptions r0 = r5.options
            boolean r0 = r0.isAttachScreenshot()
            r1 = 0
            if (r0 != 0) goto L21
            io.sentry.android.core.SentryAndroidOptions r7 = r5.options
            io.sentry.ILogger r7 = r7.getLogger()
            io.sentry.SentryLevel r0 = io.sentry.SentryLevel.DEBUG
            java.lang.String r2 = "attachScreenshot is disabled."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r7.log(r0, r2, r1)
            return r6
        L21:
            boolean r0 = r5.isReplayAvailable
            if (r0 != 0) goto L4e
            io.sentry.android.core.SentryAndroidOptions r0 = r5.options
            io.sentry.android.core.SentryScreenshotOptions r0 = r0.getScreenshot()
            java.util.Set r0 = r0.getMaskViewClasses()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4e
            java.util.concurrent.atomic.AtomicBoolean r7 = r5.isReplayModuleAbsenceLogged
            r0 = 1
            boolean r7 = r7.getAndSet(r0)
            if (r7 != 0) goto Lb8
            io.sentry.android.core.SentryAndroidOptions r7 = r5.options
            io.sentry.ILogger r7 = r7.getLogger()
            io.sentry.SentryLevel r0 = io.sentry.SentryLevel.WARNING
            java.lang.String r2 = "Screenshot masking requires sentry-android-replay module"
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r7.log(r0, r2, r1)
            return r6
        L4e:
            io.sentry.android.core.CurrentActivityHolder r0 = io.sentry.android.core.CurrentActivityHolder.getInstance()
            android.app.Activity r0 = r0.getActivity()
            if (r0 == 0) goto Lb8
            boolean r2 = io.sentry.util.HintUtils.isFromHybridSdk(r7)
            if (r2 == 0) goto L5f
            goto Lb8
        L5f:
            io.sentry.android.core.internal.util.Debouncer r2 = r5.debouncer
            boolean r2 = r2.checkForDebounce()
            io.sentry.android.core.SentryAndroidOptions r3 = r5.options
            io.sentry.android.core.SentryAndroidOptions$BeforeCaptureCallback r3 = r3.getBeforeScreenshotCaptureCallback()
            if (r3 == 0) goto L74
            boolean r2 = r3.execute(r6, r7, r2)
            if (r2 != 0) goto L77
            goto Lb8
        L74:
            if (r2 == 0) goto L77
            goto Lb8
        L77:
            io.sentry.android.core.SentryAndroidOptions r2 = r5.options
            io.sentry.util.thread.IThreadChecker r2 = r2.getThreadChecker()
            io.sentry.android.core.SentryAndroidOptions r3 = r5.options
            io.sentry.ILogger r3 = r3.getLogger()
            io.sentry.android.core.BuildInfoProvider r4 = r5.buildInfoProvider
            android.graphics.Bitmap r2 = io.sentry.android.core.internal.util.ScreenshotUtils.captureScreenshot(r0, r2, r3, r4)
            if (r2 != 0) goto L8c
            goto Lb8
        L8c:
            boolean r3 = r5.isMaskingEnabled()
            if (r3 == 0) goto La3
            io.sentry.android.replay.viewhierarchy.ViewHierarchyNode r3 = r5.captureViewHierarchy(r0)
            if (r3 != 0) goto L9c
            r2.recycle()
            return r6
        L9c:
            android.graphics.Bitmap r2 = r5.applyMasking(r2, r3)
            if (r2 != 0) goto La3
            goto Lb8
        La3:
            io.sentry.android.core.ScreenshotEventProcessor$$ExternalSyntheticLambda1 r3 = new io.sentry.android.core.ScreenshotEventProcessor$$ExternalSyntheticLambda1
            r3.<init>()
            java.lang.String r2 = "screenshot.png"
            java.lang.String r4 = "image/png"
            io.sentry.Attachment r1 = io.sentry.Attachment.fromByteProvider(r3, r2, r4, r1)
            r7.setScreenshot(r1)
            java.lang.String r1 = "android:activity"
            r7.set(r1, r0)
        Lb8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ScreenshotEventProcessor.process(io.sentry.SentryEvent, io.sentry.Hint):io.sentry.SentryEvent");
    }

    /* renamed from: lambda$process$0$io-sentry-android-core-ScreenshotEventProcessor, reason: not valid java name */
    /* synthetic */ byte[] m1783lambda$process$0$iosentryandroidcoreScreenshotEventProcessor(Bitmap bitmap) throws Exception {
        return ScreenshotUtils.compressBitmapToPng(bitmap, this.options.getLogger());
    }

    private ViewHierarchyNode captureViewHierarchy(final Activity activity) {
        if (this.options.getThreadChecker().isMainThread()) {
            return buildViewHierarchy(activity);
        }
        final AtomicReference atomicReference = new AtomicReference(null);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        try {
            activity.runOnUiThread(new Runnable() { // from class: io.sentry.android.core.ScreenshotEventProcessor$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ScreenshotEventProcessor.this.m1782xb3ea7df7(atomicReference, activity, countDownLatch);
                }
            });
            if (!countDownLatch.await(2000L, TimeUnit.MILLISECONDS)) {
                this.options.getLogger().log(SentryLevel.WARNING, "Timed out waiting for view hierarchy capture on main thread", new Object[0]);
                return null;
            }
            return (ViewHierarchyNode) atomicReference.get();
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to capture view hierarchy", th);
            return null;
        }
    }

    /* renamed from: lambda$captureViewHierarchy$1$io-sentry-android-core-ScreenshotEventProcessor, reason: not valid java name */
    /* synthetic */ void m1782xb3ea7df7(AtomicReference atomicReference, Activity activity, CountDownLatch countDownLatch) {
        try {
            atomicReference.set(buildViewHierarchy(activity));
        } finally {
            countDownLatch.countDown();
        }
    }

    private ViewHierarchyNode buildViewHierarchy(Activity activity) {
        try {
            View rootView = (activity.getWindow() == null || activity.getWindow().peekDecorView() == null || activity.getWindow().peekDecorView().getRootView() == null) ? null : activity.getWindow().peekDecorView().getRootView();
            if (rootView == null) {
                return null;
            }
            ViewHierarchyNode fromView = ViewHierarchyNode.INSTANCE.fromView(rootView, null, 0, this.options.getScreenshot());
            ViewsKt.traverse(rootView, fromView, this.options.getScreenshot(), this.options.getLogger(), null);
            return fromView;
        } catch (Throwable th) {
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to build view hierarchy", th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0061  */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Bitmap applyMasking(android.graphics.Bitmap r7, io.sentry.android.replay.viewhierarchy.ViewHierarchyNode r8) {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            io.sentry.android.replay.util.MaskRenderer r2 = new io.sentry.android.replay.util.MaskRenderer     // Catch: java.lang.Throwable -> L41
            r2.<init>()     // Catch: java.lang.Throwable -> L41
            boolean r3 = r7.isMutable()     // Catch: java.lang.Throwable -> L34
            if (r3 != 0) goto L1f
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.RGB_565     // Catch: java.lang.Throwable -> L34
            r4 = 1
            android.graphics.Bitmap r3 = r7.copy(r3, r4)     // Catch: java.lang.Throwable -> L34
            if (r3 != 0) goto L1d
            r7.recycle()     // Catch: java.lang.Throwable -> L32
            r2.close()     // Catch: java.lang.Throwable -> L3f
            return r0
        L1d:
            r1 = r4
            goto L20
        L1f:
            r3 = r7
        L20:
            r2.renderMasks(r3, r8, r0)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L2e
            boolean r8 = r7.isRecycled()     // Catch: java.lang.Throwable -> L32
            if (r8 != 0) goto L2e
            r7.recycle()     // Catch: java.lang.Throwable -> L32
        L2e:
            r2.close()     // Catch: java.lang.Throwable -> L3f
            return r3
        L32:
            r8 = move-exception
            goto L36
        L34:
            r8 = move-exception
            r3 = r7
        L36:
            r2.close()     // Catch: java.lang.Throwable -> L3a
            goto L3e
        L3a:
            r2 = move-exception
            r8.addSuppressed(r2)     // Catch: java.lang.Throwable -> L3f
        L3e:
            throw r8     // Catch: java.lang.Throwable -> L3f
        L3f:
            r8 = move-exception
            goto L43
        L41:
            r8 = move-exception
            r3 = r7
        L43:
            io.sentry.android.core.SentryAndroidOptions r2 = r6.options
            io.sentry.ILogger r2 = r2.getLogger()
            io.sentry.SentryLevel r4 = io.sentry.SentryLevel.ERROR
            java.lang.String r5 = "Failed to mask screenshot"
            r2.log(r4, r5, r8)
            if (r1 == 0) goto L5b
            boolean r8 = r3.isRecycled()
            if (r8 != 0) goto L5b
            r3.recycle()
        L5b:
            boolean r8 = r7.isRecycled()
            if (r8 != 0) goto L64
            r7.recycle()
        L64:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ScreenshotEventProcessor.applyMasking(android.graphics.Bitmap, io.sentry.android.replay.viewhierarchy.ViewHierarchyNode):android.graphics.Bitmap");
    }

    @Override // io.sentry.EventProcessor
    public Long getOrder() {
        return 10000L;
    }
}
