package io.sentry.android.replay;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.SentryId;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9612H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ ReplayCache f9613L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(ReplayCache replayCache, int i6) {
        super(0);
        this.f9612H = i6;
        this.f9613L = replayCache;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f9612H) {
            case 0:
                ReplayCache replayCache = this.f9613L;
                if (replayCache.c() == null) {
                    return null;
                }
                File file = new File(replayCache.c(), ".ongoing_segment");
                if (!file.exists()) {
                    file.createNewFile();
                }
                return file;
            default:
                ReplayCache replayCache2 = this.f9613L;
                SentryOptions sentryOptions = replayCache2.f9497H;
                SentryId sentryId = replayCache2.f9498L;
                G5.i.f(RRWebOptionsEvent.EVENT_TAG, sentryOptions);
                G5.i.f("replayId", sentryId);
                String cacheDirPath = sentryOptions.getCacheDirPath();
                if (cacheDirPath != null && cacheDirPath.length() != 0) {
                    String cacheDirPath2 = sentryOptions.getCacheDirPath();
                    G5.i.c(cacheDirPath2);
                    File file2 = new File(cacheDirPath2, "replay_" + sentryId);
                    file2.mkdirs();
                    return file2;
                }
                sentryOptions.getLogger().r(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                return null;
        }
    }
}
