package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class o1 implements io.sentry.util.f, Z0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9988H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ SentryOptions f9989L;

    public /* synthetic */ o1(SentryOptions sentryOptions, int i6) {
        this.f9988H = i6;
        this.f9989L = sentryOptions;
    }

    @Override // io.sentry.util.f
    public Object f() {
        Dsn lambda$new$0;
        ISerializer lambda$new$1;
        IEnvelopeReader lambda$new$2;
        switch (this.f9988H) {
            case 0:
                lambda$new$0 = this.f9989L.lambda$new$0();
                return lambda$new$0;
            case 1:
                lambda$new$1 = this.f9989L.lambda$new$1();
                return lambda$new$1;
            default:
                lambda$new$2 = this.f9989L.lambda$new$2();
                return lambda$new$2;
        }
    }

    @Override // io.sentry.Z0
    public void showForm(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        this.f9989L.lambda$new$4(sentryId, optionsConfigurator);
    }
}
