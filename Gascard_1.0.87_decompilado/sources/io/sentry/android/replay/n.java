package io.sentry.android.replay;

import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements ScopeCallback {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9624H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9625L;

    public /* synthetic */ n(int i6, Object obj) {
        this.f9624H = i6;
        this.f9625L = obj;
    }

    @Override // io.sentry.ScopeCallback
    public final void run(IScope iScope) {
        switch (this.f9624H) {
            case 0:
                ReplayIntegration.captureReplay$lambda$0((ReplayIntegration.ReplayState) this.f9625L, iScope);
                return;
            default:
                ReplayIntegration.captureCurrentReplay$lambda$0((SentryId) this.f9625L, iScope);
                return;
        }
    }
}
