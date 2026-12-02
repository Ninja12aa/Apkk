package io.sentry.android.replay;

import android.graphics.Bitmap;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration$onScreenshotRecorded$2 extends G5.j implements Function2 {
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Ref$ObjectRef $screen;
    final /* synthetic */ ReplayIntegration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration$onScreenshotRecorded$2(ReplayIntegration replayIntegration, Bitmap bitmap, Ref$ObjectRef ref$ObjectRef) {
        super(2);
        this.this$0 = replayIntegration;
        this.$bitmap = bitmap;
        this.$screen = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((ReplayCache) obj, ((Number) obj2).longValue());
        return C1686n.f12852a;
    }

    public final void invoke(ReplayCache replayCache, long j) {
        SentryOptions sentryOptions;
        SentryOptions sentryOptions2;
        G5.i.f("$this$onScreenshotRecorded", replayCache);
        sentryOptions = this.this$0.options;
        if (sentryOptions != null) {
            SentryReplayOptions.ReplayFrameObserver frameObserver = sentryOptions.getSessionReplay().getFrameObserver();
            if (frameObserver != null) {
                Bitmap bitmap = this.$bitmap;
                Bitmap.Config config = bitmap.getConfig();
                G5.i.c(config);
                Bitmap copy = bitmap.copy(config, false);
                if (copy != null) {
                    try {
                        Hint hint = new Hint();
                        hint.set("replay:frameBitmap", copy);
                        frameObserver.onMaskedFrameCaptured(hint, j, (String) this.$screen.f11428H);
                    } catch (Throwable th) {
                        sentryOptions2 = this.this$0.options;
                        if (sentryOptions2 != null) {
                            sentryOptions2.getLogger().E(SentryLevel.ERROR, "Error in ReplayFrameObserver", th);
                            copy.recycle();
                        } else {
                            G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                            throw null;
                        }
                    }
                }
            }
            Bitmap bitmap2 = this.$bitmap;
            String str = (String) this.$screen.f11428H;
            G5.i.f("bitmap", bitmap2);
            if (replayCache.c() == null || bitmap2.isRecycled()) {
                return;
            }
            File c6 = replayCache.c();
            if (c6 != null) {
                c6.mkdirs();
            }
            File file = new File(replayCache.c(), j + ".jpg");
            file.createNewFile();
            synchronized (bitmap2) {
                if (!bitmap2.isRecycled()) {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmap2.compress(Bitmap.CompressFormat.JPEG, replayCache.f9497H.getSessionReplay().getQuality().screenshotQuality, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        replayCache.a(file, j, str);
                    } finally {
                    }
                }
            }
            return;
        }
        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }
}
