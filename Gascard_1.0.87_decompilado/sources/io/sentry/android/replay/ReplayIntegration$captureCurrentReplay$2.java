package io.sentry.android.replay;

import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.protocol.SentryId;
import java.util.Date;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration$captureCurrentReplay$2 extends G5.j implements Function1 {
    final /* synthetic */ Ref$ObjectRef $activeStrategy;
    final /* synthetic */ long $expectedGeneration;
    final /* synthetic */ SentryId $expectedReplayId;
    final /* synthetic */ ReplayIntegration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration$captureCurrentReplay$2(ReplayIntegration replayIntegration, long j, SentryId sentryId, Ref$ObjectRef ref$ObjectRef) {
        super(1);
        this.this$0 = replayIntegration;
        this.$expectedGeneration = j;
        this.$expectedReplayId = sentryId;
        this.$activeStrategy = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Date) obj);
        return C1686n.f12852a;
    }

    public final void invoke(final Date date) {
        G5.i.f("newTimestamp", date);
        final ReplayIntegration replayIntegration = this.this$0;
        final long j = this.$expectedGeneration;
        final SentryId sentryId = this.$expectedReplayId;
        final Ref$ObjectRef ref$ObjectRef = this.$activeStrategy;
        replayIntegration.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$captureCurrentReplay$2$invoke$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                atomicReference = ReplayIntegration.this.state;
                ReplayIntegration.ReplayState replayState = (ReplayIntegration.ReplayState) atomicReference.get();
                if (replayState.matches(j, sentryId)) {
                    CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                    Object obj = ref$ObjectRef.f11428H;
                    if (captureStrategy == obj) {
                        CaptureStrategy captureStrategy2 = (CaptureStrategy) obj;
                        captureStrategy2.a(captureStrategy2.d() + 1);
                        ((CaptureStrategy) ref$ObjectRef.f11428H).k(date);
                        ((CaptureStrategy) ref$ObjectRef.f11428H).j();
                    }
                }
            }
        });
    }
}
