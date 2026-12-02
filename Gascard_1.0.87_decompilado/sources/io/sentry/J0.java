package io.sentry;

import io.sentry.android.core.InternalSentrySdk;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class J0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f8570H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ SentryOptions f8571L;

    public /* synthetic */ J0(SentryOptions sentryOptions, int i6) {
        this.f8570H = i6;
        this.f8571L = sentryOptions;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8570H) {
            case 0:
                Sentry.lambda$handleAppStartProfilingConfig$3(this.f8571L);
                return;
            case 1:
                Sentry.lambda$notifyOptionsObservers$4(this.f8571L);
                return;
            case 2:
                this.f8571L.loadLazyFields();
                return;
            default:
                InternalSentrySdk.deleteCurrentSessionFile(this.f8571L);
                return;
        }
    }
}
