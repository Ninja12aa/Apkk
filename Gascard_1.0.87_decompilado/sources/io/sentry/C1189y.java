package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1189y implements IFeedbackApi {

    /* renamed from: a, reason: collision with root package name */
    public final H0 f10481a;

    public C1189y(H0 h0) {
        this.f10481a = h0;
    }

    @Override // io.sentry.IFeedbackApi
    public final void a() {
        f(null, null);
    }

    @Override // io.sentry.IFeedbackApi
    public final void b(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        f(null, optionsConfigurator);
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId c(Feedback feedback) {
        return this.f10481a.captureFeedback(feedback, null);
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId d(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return this.f10481a.captureFeedback(feedback, hint, scopeCallback);
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId e(Feedback feedback, Hint hint) {
        return this.f10481a.captureFeedback(feedback, hint, null);
    }

    @Override // io.sentry.IFeedbackApi
    public final void f(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        this.f10481a.getOptions().getFeedbackOptions().f8688w.showForm(sentryId, optionsConfigurator);
    }
}
