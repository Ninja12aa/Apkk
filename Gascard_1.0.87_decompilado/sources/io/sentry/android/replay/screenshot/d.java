package io.sentry.android.replay.screenshot;

import O2.I7;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.B;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.rrweb.RRWebOptionsEvent;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import s5.EnumC1676d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements l {

    /* renamed from: a, reason: collision with root package name */
    public final B f9640a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayIntegration f9641b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f9642c;

    /* renamed from: d, reason: collision with root package name */
    public final ScreenshotRecorderConfig f9643d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Bitmap f9644e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f9645f;

    /* renamed from: g, reason: collision with root package name */
    public final AutoClosableReentrantLock f9646g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f9647h;

    /* renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f9648i;
    public final m j;

    /* renamed from: k, reason: collision with root package name */
    public final AtomicBoolean f9649k;

    /* renamed from: l, reason: collision with root package name */
    public final SurfaceTexture f9650l;

    /* renamed from: m, reason: collision with root package name */
    public final Surface f9651m;

    /* renamed from: n, reason: collision with root package name */
    public final b f9652n;

    /* JADX WARN: Type inference failed for: r2v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public d(SentryOptions sentryOptions, ReplayIntegration replayIntegration, ScreenshotRecorderConfig screenshotRecorderConfig, B b6) {
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        this.f9640a = b6;
        this.f9641b = replayIntegration;
        this.f9642c = sentryOptions;
        this.f9643d = screenshotRecorderConfig;
        this.f9645f = new AtomicReference(null);
        this.f9646g = new Object();
        this.f9647h = I7.a(EnumC1676d.NONE, new T0.j(3, this));
        this.f9648i = new AtomicBoolean(false);
        this.j = new m();
        this.f9649k = new AtomicBoolean(false);
        SurfaceTexture a6 = a.a();
        a6.setDefaultBufferSize(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight());
        this.f9650l = a6;
        this.f9651m = new Surface(a6);
        io.sentry.util.a.a("ReplayCanvasStrategy");
        this.f9652n = new b(this, 0);
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final boolean a() {
        return this.f9648i.get();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, kotlin.Lazy] */
    @Override // io.sentry.android.replay.screenshot.l
    public final void b(View view) {
        AtomicBoolean atomicBoolean = this.f9649k;
        if (!atomicBoolean.get()) {
            Picture picture = new Picture();
            ScreenshotRecorderConfig screenshotRecorderConfig = this.f9643d;
            Canvas beginRecording = picture.beginRecording(screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getRecordingHeight());
            G5.i.e("beginRecording(...)", beginRecording);
            m mVar = this.j;
            mVar.getClass();
            mVar.f9700a = beginRecording;
            mVar.setMatrix((Matrix) this.f9647h.getValue());
            view.draw(mVar);
            picture.endRecording();
            if (!atomicBoolean.get()) {
                this.f9645f.set(picture);
                d(this.f9640a.c(), new io.sentry.android.replay.util.i(this.f9652n, "screenshot_recorder.canvas"));
            }
        }
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final void c() {
        Bitmap bitmap;
        if (this.f9648i.get() && (bitmap = this.f9644e) != null && !bitmap.isRecycled()) {
            this.f9641b.onScreenshotRecorded(bitmap);
        }
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final void close() {
        this.f9649k.set(true);
        d(this.f9640a.c(), new io.sentry.android.replay.util.i(new b(this, 1), "CanvasStrategy.close"));
        this.f9645f.getAndSet(null);
    }

    public final void d(Handler handler, io.sentry.android.replay.util.i iVar) {
        try {
            handler.post(iVar);
        } catch (Throwable th) {
            this.f9642c.getLogger().E(SentryLevel.ERROR, "Canvas Strategy: failed to post runnable " + iVar.f9731H, th);
        }
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final void onContentChanged() {
    }
}
