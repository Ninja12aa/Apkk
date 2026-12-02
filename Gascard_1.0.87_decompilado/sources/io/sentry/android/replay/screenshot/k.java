package io.sentry.android.replay.screenshot;

import B0.RunnableC0042e;
import O2.I7;
import O2.Y6;
import O2.Z6;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.B;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import s5.EnumC1676d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements l {

    /* renamed from: a, reason: collision with root package name */
    public final ReplayIntegration f9680a;

    /* renamed from: b, reason: collision with root package name */
    public final SentryOptions f9681b;

    /* renamed from: c, reason: collision with root package name */
    public final ScreenshotRecorderConfig f9682c;

    /* renamed from: d, reason: collision with root package name */
    public final io.sentry.android.replay.util.c f9683d;

    /* renamed from: e, reason: collision with root package name */
    public final T0.j f9684e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f9685f;

    /* renamed from: g, reason: collision with root package name */
    public final MainLooperHandler f9686g;

    /* renamed from: h, reason: collision with root package name */
    public final Bitmap f9687h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f9688i;
    public final AtomicBoolean j;

    /* renamed from: k, reason: collision with root package name */
    public final io.sentry.android.replay.util.g f9689k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicBoolean f9690l;

    /* renamed from: m, reason: collision with root package name */
    public final AtomicInteger f9691m;

    /* renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f9692n;

    /* renamed from: o, reason: collision with root package name */
    public final AtomicBoolean f9693o;

    /* renamed from: p, reason: collision with root package name */
    public final Object f9694p;

    /* renamed from: q, reason: collision with root package name */
    public final Object f9695q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f9696r;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f9697s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f9698t;

    /* renamed from: u, reason: collision with root package name */
    public final int[] f9699u;

    public k(B b6, ReplayIntegration replayIntegration, SentryOptions sentryOptions, ScreenshotRecorderConfig screenshotRecorderConfig, io.sentry.android.replay.util.c cVar, T0.j jVar) {
        Bitmap.Config config;
        G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
        this.f9680a = replayIntegration;
        this.f9681b = sentryOptions;
        this.f9682c = screenshotRecorderConfig;
        this.f9683d = cVar;
        this.f9684e = jVar;
        this.f9685f = b6.f9485X;
        this.f9686g = b6.f9484Q;
        int recordingWidth = screenshotRecorderConfig.getRecordingWidth();
        int recordingHeight = screenshotRecorderConfig.getRecordingHeight();
        if (sentryOptions.getSessionReplay().isCaptureSurfaceViews()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        Bitmap createBitmap = Bitmap.createBitmap(recordingWidth, recordingHeight, config);
        G5.i.e("createBitmap(...)", createBitmap);
        this.f9687h = createBitmap;
        EnumC1676d enumC1676d = EnumC1676d.NONE;
        this.f9688i = I7.a(enumC1676d, new j(this, 0));
        this.j = new AtomicBoolean(false);
        this.f9689k = new io.sentry.android.replay.util.g();
        this.f9690l = new AtomicBoolean(false);
        this.f9691m = new AtomicInteger(0);
        this.f9692n = new AtomicBoolean(false);
        this.f9693o = new AtomicBoolean(false);
        this.f9694p = I7.a(enumC1676d, i.f9677H);
        this.f9695q = I7.a(enumC1676d, new j(this, 1));
        this.f9696r = new Rect();
        this.f9697s = new RectF();
        this.f9698t = new int[2];
        this.f9699u = new int[2];
    }

    public static final void f(AtomicInteger atomicInteger, final k kVar, final View view, final K4.b[] bVarArr, final io.sentry.android.replay.viewhierarchy.h hVar, final int i6, final int i7, final boolean z3) {
        if (atomicInteger.decrementAndGet() == 0 && kVar.f9685f.submit(new io.sentry.android.replay.util.i(new Runnable() { // from class: io.sentry.android.replay.screenshot.h
            /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, kotlin.Lazy] */
            /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, kotlin.Lazy] */
            @Override // java.lang.Runnable
            public final void run() {
                int i8;
                ScreenshotRecorderConfig screenshotRecorderConfig;
                K4.b[] bVarArr2;
                int i9;
                k kVar2 = k.this;
                int i10 = i6;
                int i11 = i7;
                View view2 = view;
                io.sentry.android.replay.viewhierarchy.h hVar2 = hVar;
                boolean z4 = z3;
                try {
                    AtomicBoolean atomicBoolean = kVar2.f9692n;
                    ScreenshotRecorderConfig screenshotRecorderConfig2 = kVar2.f9682c;
                    boolean z6 = atomicBoolean.get();
                    K4.b[] bVarArr3 = bVarArr;
                    int i12 = 0;
                    if (!z6 && !kVar2.f9687h.isRecycled()) {
                        int length = bVarArr3.length;
                        while (i12 < length) {
                            K4.b bVar = bVarArr3[i12];
                            if (bVar != null) {
                                Bitmap bitmap = (Bitmap) bVar.f1687Q;
                                if (!bitmap.isRecycled()) {
                                    i8 = length;
                                    i9 = i12;
                                    bVarArr2 = bVarArr3;
                                    screenshotRecorderConfig = screenshotRecorderConfig2;
                                    Z6.a((Canvas) kVar2.f9695q.getValue(), (Paint) kVar2.f9694p.getValue(), kVar2.f9696r, kVar2.f9697s, (Bitmap) bVar.f1687Q, bVar.f1685L, bVar.f1686M, i10, i11, screenshotRecorderConfig2.getScaleFactorX(), screenshotRecorderConfig2.getScaleFactorY());
                                    bitmap.recycle();
                                    i12 = i9 + 1;
                                    bVarArr3 = bVarArr2;
                                    length = i8;
                                    screenshotRecorderConfig2 = screenshotRecorderConfig;
                                }
                            }
                            i8 = length;
                            screenshotRecorderConfig = screenshotRecorderConfig2;
                            bVarArr2 = bVarArr3;
                            i9 = i12;
                            i12 = i9 + 1;
                            bVarArr3 = bVarArr2;
                            length = i8;
                            screenshotRecorderConfig2 = screenshotRecorderConfig;
                        }
                        kVar2.d(view2, hVar2, z4);
                        kVar2.h();
                        return;
                    }
                    kVar2.f9681b.getLogger().r(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping compositing", new Object[0]);
                    int length2 = bVarArr3.length;
                    while (i12 < length2) {
                        K4.b bVar2 = bVarArr3[i12];
                        if (bVar2 != null) {
                            Bitmap bitmap2 = (Bitmap) bVar2.f1687Q;
                            if (!bitmap2.isRecycled()) {
                                bitmap2.recycle();
                            }
                        }
                        i12++;
                    }
                    kVar2.h();
                } catch (Throwable th) {
                    kVar2.h();
                    throw th;
                }
            }
        }, "screenshot_recorder.composite")) == null) {
            for (K4.b bVar : bVarArr) {
                if (bVar != null) {
                    Bitmap bitmap = (Bitmap) bVar.f1687Q;
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                }
            }
            kVar.h();
        }
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final boolean a() {
        return this.j.get();
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final void b(View view) {
        Window a6 = Y6.a(view);
        SentryOptions sentryOptions = this.f9681b;
        if (a6 == null) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (!this.f9693o.compareAndSet(false, true)) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "PixelCopyStrategy capture is already in flight, skipping", new Object[0]);
            this.f9684e.invoke();
            return;
        }
        if (this.f9692n.get()) {
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", new Object[0]);
            h();
            return;
        }
        try {
            this.f9690l.set(false);
            PixelCopy.request(a6, this.f9687h, new io.sentry.android.core.internal.util.k(this, 1, view), this.f9686g.f9709a);
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.WARNING, "Failed to capture replay recording", th);
            this.f9691m.set(0);
            this.j.set(false);
            h();
        }
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final void c() {
        if (this.f9693o.compareAndSet(false, true)) {
            if (this.j.get() && !this.f9687h.isRecycled()) {
                if (this.f9685f.submit(new io.sentry.android.replay.util.i(new e(this, 1), "PixelCopyStrategy.emit")) == null) {
                    h();
                    return;
                }
                return;
            }
            h();
        }
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final void close() {
        this.f9692n.set(true);
        this.f9691m.set(0);
        g();
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, kotlin.Lazy] */
    public final void d(View view, io.sentry.android.replay.viewhierarchy.h hVar, boolean z3) {
        boolean z4 = this.f9692n.get();
        SentryOptions sentryOptions = this.f9681b;
        if (!z4) {
            Bitmap bitmap = this.f9687h;
            if (!bitmap.isRecycled()) {
                List a6 = this.f9689k.a(bitmap, hVar, (Matrix) this.f9688i.getValue());
                if (sentryOptions.getReplayController().isDebugMaskingOverlayEnabled()) {
                    this.f9686g.a(new RunnableC0042e(this, view, a6, 16));
                }
                this.f9680a.onScreenshotRecorded(bitmap);
                this.j.set(true);
                this.f9690l.set(false);
                if (z3) {
                    this.f9691m.set(0);
                    return;
                }
                return;
            }
        }
        sentryOptions.getLogger().r(SentryLevel.DEBUG, "PixelCopyStrategy is closed, skipping masking", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(final View view, ArrayList arrayList, final io.sentry.android.replay.viewhierarchy.h hVar, final boolean z3) {
        Surface surface;
        K4.b[] bVarArr;
        AtomicInteger atomicInteger;
        final k kVar;
        final int i6;
        final int i7;
        SurfaceHolder holder;
        k kVar2 = this;
        int[] iArr = kVar2.f9699u;
        int[] iArr2 = kVar2.f9698t;
        view.getLocationOnScreen(iArr2);
        char c6 = 0;
        int i8 = iArr2[0];
        int i9 = iArr2[1];
        K4.b[] bVarArr2 = new K4.b[arrayList.size()];
        AtomicInteger atomicInteger2 = new AtomicInteger(arrayList.size());
        Iterator it = arrayList.iterator();
        final K4.b[] bVarArr3 = bVarArr2;
        final int i10 = 0;
        while (it.hasNext()) {
            int i11 = i10 + 1;
            SurfaceView surfaceView = (SurfaceView) ((io.sentry.android.replay.viewhierarchy.f) it.next()).f9762h.get();
            final Bitmap bitmap = null;
            if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
                surface = holder.getSurface();
            } else {
                surface = null;
            }
            if (surfaceView != null && surface != null) {
                if (surface.isValid()) {
                    try {
                        bitmap = Bitmap.createBitmap(surfaceView.getWidth(), surfaceView.getHeight(), Bitmap.Config.ARGB_8888);
                        try {
                            surfaceView.getLocationOnScreen(iArr);
                            try {
                                i6 = iArr[c6];
                                i7 = i8;
                            } catch (Throwable th) {
                                th = th;
                                atomicInteger = atomicInteger2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            atomicInteger = atomicInteger2;
                            kVar = kVar2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        atomicInteger = atomicInteger2;
                        kVar = kVar2;
                    }
                    try {
                        final int i12 = iArr[1];
                        final int i13 = i9;
                        final AtomicInteger atomicInteger3 = atomicInteger2;
                        kVar = this;
                        try {
                            PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.g
                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                public final void onPixelCopyFinished(int i14) {
                                    k kVar3 = k.this;
                                    boolean z4 = kVar3.f9692n.get();
                                    Bitmap bitmap2 = bitmap;
                                    K4.b[] bVarArr4 = bVarArr3;
                                    AtomicInteger atomicInteger4 = atomicInteger3;
                                    View view2 = view;
                                    io.sentry.android.replay.viewhierarchy.h hVar2 = hVar;
                                    int i15 = i7;
                                    int i16 = i13;
                                    boolean z6 = z3;
                                    if (z4) {
                                        bitmap2.recycle();
                                        k.f(atomicInteger4, kVar3, view2, bVarArr4, hVar2, i15, i16, z6);
                                        return;
                                    }
                                    if (i14 == 0) {
                                        bVarArr4[i10] = new K4.b(bitmap2, i6, i12);
                                    } else {
                                        bitmap2.recycle();
                                        kVar3.f9681b.getLogger().r(SentryLevel.INFO, "Failed to capture SurfaceView: %d", Integer.valueOf(i14));
                                    }
                                    k.f(atomicInteger4, kVar3, view2, bVarArr4, hVar2, i15, i16, z6);
                                }
                            };
                            atomicInteger = atomicInteger3;
                            i8 = i7;
                            i9 = i13;
                            try {
                                PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, kVar.f9686g.f9709a);
                                atomicInteger2 = atomicInteger;
                            } catch (Throwable th4) {
                                th = th4;
                                bitmap = bitmap;
                                kVar.f9681b.getLogger().E(SentryLevel.WARNING, "Failed to capture SurfaceView", th);
                                if (bitmap != null) {
                                    bitmap.recycle();
                                }
                                k kVar3 = kVar;
                                atomicInteger2 = atomicInteger;
                                bVarArr = bVarArr3;
                                f(atomicInteger2, kVar3, view, bVarArr, hVar, i8, i9, z3);
                                bVarArr3 = bVarArr;
                                c6 = 0;
                                kVar2 = this;
                                i10 = i11;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            atomicInteger = atomicInteger3;
                            i8 = i7;
                            i9 = i13;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        atomicInteger = atomicInteger2;
                        i8 = i7;
                        kVar = this;
                        bitmap = bitmap;
                        kVar.f9681b.getLogger().E(SentryLevel.WARNING, "Failed to capture SurfaceView", th);
                        if (bitmap != null) {
                        }
                        k kVar32 = kVar;
                        atomicInteger2 = atomicInteger;
                        bVarArr = bVarArr3;
                        f(atomicInteger2, kVar32, view, bVarArr, hVar, i8, i9, z3);
                        bVarArr3 = bVarArr;
                        c6 = 0;
                        kVar2 = this;
                        i10 = i11;
                    }
                    c6 = 0;
                    kVar2 = this;
                    i10 = i11;
                }
            } else {
                kVar2 = this;
            }
            bVarArr = bVarArr3;
            f(atomicInteger2, kVar2, view, bVarArr, hVar, i8, i9, z3);
            bVarArr3 = bVarArr;
            c6 = 0;
            kVar2 = this;
            i10 = i11;
        }
    }

    public final void g() {
        if (this.f9693o.compareAndSet(false, true)) {
            io.sentry.android.replay.util.i iVar = new io.sentry.android.replay.util.i(new e(this, 0), "PixelCopyStrategy.close");
            if (this.f9685f.submit(iVar) == null) {
                iVar.run();
            }
        }
    }

    public final void h() {
        this.f9693o.set(false);
        if (this.f9692n.get()) {
            g();
        }
    }

    @Override // io.sentry.android.replay.screenshot.l
    public final void onContentChanged() {
        this.f9690l.set(true);
    }
}
