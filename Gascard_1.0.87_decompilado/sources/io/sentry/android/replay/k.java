package io.sentry.android.replay;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import java.io.File;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends G5.j implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9615H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ long f9616L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f9617M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Serializable f9618Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(long j, Object obj, Serializable serializable, int i6) {
        super(1);
        this.f9615H = i6;
        this.f9616L = j;
        this.f9617M = obj;
        this.f9618Q = serializable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f9615H) {
            case 0:
                l lVar = (l) obj;
                G5.i.f("it", lVar);
                if (lVar.f9620b < this.f9616L) {
                    ((ReplayCache) this.f9617M).b(lVar.f9619a);
                    return Boolean.TRUE;
                }
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f9618Q;
                if (ref$ObjectRef.f11428H == null) {
                    ref$ObjectRef.f11428H = lVar.f9621c;
                }
                return Boolean.FALSE;
            default:
                io.sentry.android.replay.capture.j jVar = (io.sentry.android.replay.capture.j) obj;
                io.sentry.android.replay.capture.g gVar = (io.sentry.android.replay.capture.g) this.f9617M;
                G5.i.f("it", jVar);
                SentryReplayEvent sentryReplayEvent = jVar.f9565a;
                if (sentryReplayEvent.getTimestamp().getTime() < this.f9616L) {
                    gVar.a(gVar.d() - 1);
                    File videoFile = sentryReplayEvent.getVideoFile();
                    SentryOptions sentryOptions = gVar.f9559w;
                    if (videoFile != null) {
                        try {
                            if (!videoFile.delete()) {
                                sentryOptions.getLogger().r(SentryLevel.ERROR, "Failed to delete replay segment: %s", videoFile.getAbsolutePath());
                            }
                        } catch (Throwable th) {
                            sentryOptions.getLogger().C(SentryLevel.ERROR, th, "Failed to delete replay segment: %s", videoFile.getAbsolutePath());
                        }
                    }
                    ((G5.o) this.f9618Q).f1130H = true;
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
        }
    }
}
