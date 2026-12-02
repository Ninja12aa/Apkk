package io.sentry.android.replay.screenshot;

import B.AbstractC0025m0;
import N2.s;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.view.PixelCopy;
import android.view.Surface;
import io.sentry.SentryLevel;
import io.sentry.util.AutoClosableReentrantLock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9637H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ d f9638L;

    public /* synthetic */ b(d dVar, int i6) {
        this.f9637H = i6;
        this.f9638L = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9637H) {
            case 0:
                final d dVar = this.f9638L;
                if (dVar.f9649k.get()) {
                    dVar.f9642c.getLogger().r(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping picture render", new Object[0]);
                    return;
                }
                Picture picture = (Picture) dVar.f9645f.getAndSet(null);
                if (picture != null) {
                    try {
                        Canvas lockHardwareCanvas = dVar.f9651m.lockHardwareCanvas();
                        try {
                            lockHardwareCanvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
                            picture.draw(lockHardwareCanvas);
                            dVar.f9651m.unlockCanvasAndPost(lockHardwareCanvas);
                            if (dVar.f9644e == null) {
                                AutoClosableReentrantLock autoClosableReentrantLock = dVar.f9646g;
                                autoClosableReentrantLock.a();
                                try {
                                    if (dVar.f9644e == null) {
                                        dVar.f9644e = Bitmap.createBitmap(dVar.f9643d.getRecordingWidth(), dVar.f9643d.getRecordingHeight(), Bitmap.Config.RGB_565);
                                    }
                                    s.a(autoClosableReentrantLock, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        s.a(autoClosableReentrantLock, th);
                                        throw th2;
                                    }
                                }
                            }
                            if (dVar.f9649k.get()) {
                                dVar.f9642c.getLogger().r(SentryLevel.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", new Object[0]);
                                return;
                            }
                            Surface surface = dVar.f9651m;
                            Bitmap bitmap = dVar.f9644e;
                            G5.i.c(bitmap);
                            PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.c
                                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                                public final void onPixelCopyFinished(int i6) {
                                    d dVar2 = d.this;
                                    if (dVar2.f9649k.get()) {
                                        dVar2.f9642c.getLogger().r(SentryLevel.DEBUG, "CanvasStrategy is closed, ignoring capture result", new Object[0]);
                                        return;
                                    }
                                    if (i6 == 0) {
                                        dVar2.f9648i.set(true);
                                        Bitmap bitmap2 = dVar2.f9644e;
                                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                                            dVar2.f9641b.onScreenshotRecorded(bitmap2);
                                            return;
                                        }
                                        return;
                                    }
                                    dVar2.f9642c.getLogger().r(SentryLevel.ERROR, AbstractC0025m0.i(i6, "Canvas Strategy: PixelCopy failed with code "), new Object[0]);
                                    dVar2.f9648i.set(false);
                                }
                            }, dVar.f9640a.c());
                            return;
                        } catch (Throwable th3) {
                            dVar.f9651m.unlockCanvasAndPost(lockHardwareCanvas);
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        dVar.f9642c.getLogger().E(SentryLevel.ERROR, "Canvas Strategy: picture render failed", th4);
                        dVar.f9648i.set(false);
                        return;
                    }
                }
                return;
            default:
                d dVar2 = this.f9638L;
                Bitmap bitmap2 = dVar2.f9644e;
                if (bitmap2 != null) {
                    synchronized (bitmap2) {
                        if (!bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                    }
                }
                dVar2.f9651m.release();
                dVar2.f9650l.release();
                return;
        }
    }
}
