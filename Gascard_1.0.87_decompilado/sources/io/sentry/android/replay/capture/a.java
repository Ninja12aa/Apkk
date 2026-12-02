package io.sentry.android.replay.capture;

import O2.R6;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import java.util.Date;
import kotlin.jvm.functions.Function0;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9519H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9520L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f9521M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ d f9522Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Object obj2, d dVar, int i6) {
        super(0);
        this.f9519H = i6;
        this.f9520L = obj;
        this.f9521M = obj2;
        this.f9522Q = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String d6;
        switch (this.f9519H) {
            case 0:
                ReplayCache replayCache = this.f9522Q.f9539i;
                if (replayCache != null) {
                    replayCache.o("replay.id", String.valueOf(this.f9521M));
                }
                return C1686n.f12852a;
            case 1:
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f9521M;
                if (screenshotRecorderConfig != null) {
                    d dVar = this.f9522Q;
                    ReplayCache replayCache2 = dVar.f9539i;
                    if (replayCache2 != null) {
                        replayCache2.o("config.height", String.valueOf(screenshotRecorderConfig.getRecordingHeight()));
                    }
                    ReplayCache replayCache3 = dVar.f9539i;
                    if (replayCache3 != null) {
                        replayCache3.o("config.width", String.valueOf(screenshotRecorderConfig.getRecordingWidth()));
                    }
                    ReplayCache replayCache4 = dVar.f9539i;
                    if (replayCache4 != null) {
                        replayCache4.o("config.frame-rate", String.valueOf(screenshotRecorderConfig.getFrameRate()));
                    }
                    ReplayCache replayCache5 = dVar.f9539i;
                    if (replayCache5 != null) {
                        replayCache5.o("config.bit-rate", String.valueOf(screenshotRecorderConfig.getBitRate()));
                    }
                }
                return C1686n.f12852a;
            case 2:
                Date date = (Date) this.f9521M;
                ReplayCache replayCache6 = this.f9522Q.f9539i;
                if (replayCache6 != null) {
                    if (date == null) {
                        d6 = null;
                    } else {
                        d6 = R6.d(date.getTime());
                    }
                    replayCache6.o("segment.timestamp", d6);
                }
                return C1686n.f12852a;
            default:
                ReplayCache replayCache7 = this.f9522Q.f9539i;
                if (replayCache7 != null) {
                    replayCache7.o("replay.screen-at-start", String.valueOf(this.f9521M));
                }
                return C1686n.f12852a;
        }
    }
}
