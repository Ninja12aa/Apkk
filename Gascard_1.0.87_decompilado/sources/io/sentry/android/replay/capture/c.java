package io.sentry.android.replay.capture;

import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import kotlin.jvm.functions.Function0;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9526H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9527L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ d f9528M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f9529Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Object obj2, d dVar, int i6) {
        super(0);
        this.f9526H = i6;
        this.f9527L = obj;
        this.f9529Q = obj2;
        this.f9528M = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f9526H) {
            case 0:
                Integer num = (Integer) this.f9529Q;
                ReplayCache replayCache = this.f9528M.f9539i;
                if (replayCache != null) {
                    replayCache.o("segment.id", String.valueOf(num));
                }
                return C1686n.f12852a;
            case 1:
                SentryReplayEvent.ReplayType replayType = (SentryReplayEvent.ReplayType) this.f9529Q;
                ReplayCache replayCache2 = this.f9528M.f9539i;
                if (replayCache2 != null) {
                    replayCache2.o("replay.type", String.valueOf(replayType));
                }
                return C1686n.f12852a;
            default:
                Boolean bool = (Boolean) this.f9529Q;
                ReplayCache replayCache3 = this.f9528M.f9539i;
                if (replayCache3 != null) {
                    replayCache3.o("replay.flushed", String.valueOf(bool));
                }
                return C1686n.f12852a;
        }
    }
}
