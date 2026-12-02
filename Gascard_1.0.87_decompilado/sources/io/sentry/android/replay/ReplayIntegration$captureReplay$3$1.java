package io.sentry.android.replay;

import io.sentry.android.replay.capture.CaptureStrategy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration$captureReplay$3$1 extends G5.j implements Function2 {
    public static final ReplayIntegration$captureReplay$3$1 INSTANCE = new ReplayIntegration$captureReplay$3$1();

    public ReplayIntegration$captureReplay$3$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((CaptureStrategy) obj, (Function1) obj2);
        return C1686n.f12852a;
    }

    public final void invoke(CaptureStrategy captureStrategy, Function1 function1) {
        G5.i.f("strategy", captureStrategy);
        G5.i.f("onSegmentSent", function1);
        captureStrategy.i(false, function1);
    }
}
