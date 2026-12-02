package io.sentry.android.core;

import O2.AbstractC0162a7;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import io.sentry.Attachment;
import io.sentry.EventProcessor;
import io.sentry.Hint;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SentryTransaction;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ScreenshotEventProcessor implements EventProcessor {

    /* renamed from: H, reason: collision with root package name */
    public final SentryAndroidOptions f8968H;

    /* renamed from: L, reason: collision with root package name */
    public final Q f8969L;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f8971Q;

    /* renamed from: X, reason: collision with root package name */
    public final AtomicBoolean f8972X = new AtomicBoolean(false);

    /* renamed from: M, reason: collision with root package name */
    public final io.sentry.android.core.internal.util.g f8970M = new io.sentry.android.core.internal.util.g(2000, 3);

    public ScreenshotEventProcessor(SentryAndroidOptions sentryAndroidOptions, Q q6, boolean z3) {
        this.f8968H = sentryAndroidOptions;
        this.f8969L = q6;
        this.f8971Q = z3;
        if (sentryAndroidOptions.isAttachScreenshot()) {
            io.sentry.util.a.a("Screenshot");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0157, code lost:
    
        if (r11 == null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0153  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // io.sentry.EventProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SentryEvent c(SentryEvent sentryEvent, Hint hint) {
        io.sentry.android.replay.viewhierarchy.h hVar;
        Bitmap bitmap;
        io.sentry.android.replay.util.g gVar;
        Throwable th;
        Bitmap bitmap2;
        Bitmap bitmap3;
        if (sentryEvent.isErrored()) {
            SentryAndroidOptions sentryAndroidOptions = this.f8968H;
            boolean z3 = false;
            if (!sentryAndroidOptions.isAttachScreenshot()) {
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "attachScreenshot is disabled.", new Object[0]);
                return sentryEvent;
            }
            boolean z4 = this.f8971Q;
            if (!z4 && !sentryAndroidOptions.getScreenshot().getMaskViewClasses().isEmpty()) {
                if (!this.f8972X.getAndSet(true)) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Screenshot masking requires sentry-android-replay module", new Object[0]);
                    return sentryEvent;
                }
            } else {
                Activity a6 = Q.f8966b.a();
                if (a6 != null && !io.sentry.util.a.m(hint)) {
                    boolean a7 = this.f8970M.a();
                    SentryAndroidOptions.BeforeCaptureCallback beforeScreenshotCaptureCallback = sentryAndroidOptions.getBeforeScreenshotCaptureCallback();
                    if (beforeScreenshotCaptureCallback == null ? !a7 : beforeScreenshotCaptureCallback.execute(sentryEvent, hint, a7)) {
                        Bitmap a8 = E2.a.a(a6, sentryAndroidOptions.getThreadChecker(), sentryAndroidOptions.getLogger(), this.f8969L);
                        if (a8 != null) {
                            if (!sentryAndroidOptions.getScreenshot().getMaskViewClasses().isEmpty() && z4) {
                                if (sentryAndroidOptions.getThreadChecker().c()) {
                                    hVar = d(a6);
                                } else {
                                    AtomicReference atomicReference = new AtomicReference(null);
                                    CountDownLatch countDownLatch = new CountDownLatch(1);
                                    try {
                                        a6.runOnUiThread(new E1.i(this, atomicReference, a6, countDownLatch, 6));
                                    } catch (Throwable th2) {
                                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to capture view hierarchy", th2);
                                    }
                                    if (!countDownLatch.await(2000L, TimeUnit.MILLISECONDS)) {
                                        sentryAndroidOptions.getLogger().r(SentryLevel.WARNING, "Timed out waiting for view hierarchy capture on main thread", new Object[0]);
                                        hVar = null;
                                    } else {
                                        hVar = (io.sentry.android.replay.viewhierarchy.h) atomicReference.get();
                                    }
                                }
                                if (hVar == null) {
                                    a8.recycle();
                                    return sentryEvent;
                                }
                                try {
                                    gVar = new io.sentry.android.replay.util.g();
                                    try {
                                        bitmap = a8.isMutable();
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bitmap2 = a8;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    bitmap = a8;
                                }
                                try {
                                    try {
                                    } catch (Throwable th5) {
                                        th = th5;
                                        sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to mask screenshot", th);
                                        if (0 != 0) {
                                            bitmap.recycle();
                                        }
                                        if (!a8.isRecycled()) {
                                        }
                                        a8 = null;
                                    }
                                    if (bitmap == 0) {
                                        bitmap3 = a8.copy(Bitmap.Config.RGB_565, true);
                                        if (bitmap3 == null) {
                                            a8.recycle();
                                            gVar.close();
                                            a8 = null;
                                        } else {
                                            z3 = true;
                                        }
                                    } else {
                                        bitmap3 = a8;
                                    }
                                    gVar.a(bitmap3, hVar, null);
                                    if (z3 && !a8.isRecycled()) {
                                        a8.recycle();
                                    }
                                    gVar.close();
                                    a8 = bitmap3;
                                } catch (Throwable th6) {
                                    bitmap2 = bitmap;
                                    th = th6;
                                    try {
                                        try {
                                            gVar.close();
                                            throw th;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            bitmap = bitmap2;
                                            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to mask screenshot", th);
                                            if (0 != 0 && !bitmap.isRecycled()) {
                                                bitmap.recycle();
                                            }
                                            if (!a8.isRecycled()) {
                                                a8.recycle();
                                            }
                                            a8 = null;
                                        }
                                    } catch (Throwable th8) {
                                        th.addSuppressed(th8);
                                        throw th;
                                    }
                                }
                            }
                            hint.setScreenshot(new Attachment(new M1.G(this, 10, a8), "screenshot.png", "image/png"));
                            hint.set("android:activity", a6);
                        }
                    }
                }
            }
        }
        return sentryEvent;
    }

    public final io.sentry.android.replay.viewhierarchy.h d(Activity activity) {
        View view;
        SentryAndroidOptions sentryAndroidOptions = this.f8968H;
        try {
            if (activity.getWindow() != null && activity.getWindow().peekDecorView() != null && activity.getWindow().peekDecorView().getRootView() != null) {
                view = activity.getWindow().peekDecorView().getRootView();
            } else {
                view = null;
            }
            if (view == null) {
                return null;
            }
            io.sentry.android.replay.viewhierarchy.h a6 = AbstractC0162a7.a(view, null, sentryAndroidOptions.getScreenshot());
            O3.u.m(view, a6, sentryAndroidOptions.getScreenshot(), sentryAndroidOptions.getLogger(), null);
            return a6;
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to build view hierarchy", th);
            return null;
        }
    }

    @Override // io.sentry.EventProcessor
    public final Long getOrder() {
        return 10000L;
    }

    @Override // io.sentry.EventProcessor
    public final SentryTransaction b(SentryTransaction sentryTransaction, Hint hint) {
        return sentryTransaction;
    }
}
