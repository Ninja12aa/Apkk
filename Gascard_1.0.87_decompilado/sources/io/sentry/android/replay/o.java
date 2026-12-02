package io.sentry.android.replay;

import io.sentry.IScope;
import io.sentry.ScopeCallback;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements ScopeCallback {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9626H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f9627L;

    public /* synthetic */ o(Ref$ObjectRef ref$ObjectRef, int i6) {
        this.f9626H = i6;
        this.f9627L = ref$ObjectRef;
    }

    @Override // io.sentry.ScopeCallback
    public final void run(IScope iScope) {
        switch (this.f9626H) {
            case 0:
                ReplayIntegration.onScreenshotRecorded$lambda$2(this.f9627L, iScope);
                return;
            default:
                ReplayIntegration.onScreenshotRecorded$lambda$0(this.f9627L, iScope);
                return;
        }
    }
}
