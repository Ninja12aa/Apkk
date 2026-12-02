package io.sentry.android.replay;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.io.File;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration$onScreenshotRecorded$5 extends G5.j implements Function2 {
    final /* synthetic */ long $frameTimestamp;
    final /* synthetic */ Ref$ObjectRef $screen;
    final /* synthetic */ File $screenshot;
    final /* synthetic */ ReplayIntegration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration$onScreenshotRecorded$5(ReplayIntegration replayIntegration, File file, long j, Ref$ObjectRef ref$ObjectRef) {
        super(2);
        this.this$0 = replayIntegration;
        this.$screenshot = file;
        this.$frameTimestamp = j;
        this.$screen = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((ReplayCache) obj, ((Number) obj2).longValue());
        return C1686n.f12852a;
    }

    public final void invoke(ReplayCache replayCache, long j) {
        SentryOptions sentryOptions;
        Bitmap decodeFile;
        SentryOptions sentryOptions2;
        G5.i.f("$this$onScreenshotRecorded", replayCache);
        sentryOptions = this.this$0.options;
        if (sentryOptions != null) {
            SentryReplayOptions.ReplayFrameObserver frameObserver = sentryOptions.getSessionReplay().getFrameObserver();
            if (frameObserver != null && (decodeFile = BitmapFactory.decodeFile(this.$screenshot.getAbsolutePath())) != null) {
                try {
                    Hint hint = new Hint();
                    hint.set("replay:frameBitmap", decodeFile);
                    frameObserver.onMaskedFrameCaptured(hint, this.$frameTimestamp, (String) this.$screen.f11428H);
                } catch (Throwable th) {
                    sentryOptions2 = this.this$0.options;
                    if (sentryOptions2 != null) {
                        sentryOptions2.getLogger().E(SentryLevel.ERROR, "Error in ReplayFrameObserver", th);
                        decodeFile.recycle();
                    } else {
                        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
                        throw null;
                    }
                }
            }
            replayCache.a(this.$screenshot, this.$frameTimestamp, (String) this.$screen.f11428H);
            return;
        }
        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }
}
