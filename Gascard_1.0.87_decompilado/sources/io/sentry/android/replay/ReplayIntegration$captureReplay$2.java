package io.sentry.android.replay;

import java.util.Date;
import kotlin.jvm.functions.Function1;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ReplayIntegration$captureReplay$2 extends G5.j implements Function1 {
    public static final ReplayIntegration$captureReplay$2 INSTANCE = new ReplayIntegration$captureReplay$2();

    public ReplayIntegration$captureReplay$2() {
        super(1);
    }

    public final void invoke(Date date) {
        G5.i.f("it", date);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Date) obj);
        return C1686n.f12852a;
    }
}
