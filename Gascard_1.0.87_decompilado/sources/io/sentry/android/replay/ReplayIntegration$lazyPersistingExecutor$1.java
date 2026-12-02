package io.sentry.android.replay;

import io.sentry.SentryOptions;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration$lazyPersistingExecutor$1 extends G5.j implements Function0 {
    final /* synthetic */ ReplayIntegration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayIntegration$lazyPersistingExecutor$1(ReplayIntegration replayIntegration) {
        super(0);
        this.this$0 = replayIntegration;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ReplayExecutorService invoke() {
        SentryOptions sentryOptions;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.ReplayPersistingExecutorServiceThreadFactory());
        G5.i.c(newSingleThreadScheduledExecutor);
        sentryOptions = this.this$0.options;
        if (sentryOptions != null) {
            return new ReplayExecutorService(newSingleThreadScheduledExecutor, sentryOptions);
        }
        G5.i.i(RRWebOptionsEvent.EVENT_TAG);
        throw null;
    }
}
