package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
final class FeedbackApi implements IFeedbackApi {
    private final IScopes scopes;

    FeedbackApi(IScopes iScopes) {
        this.scopes = iScopes;
    }

    @Override // io.sentry.IFeedbackApi
    public void show() {
        show(null, null);
    }

    @Override // io.sentry.IFeedbackApi
    public void show(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        show(null, optionsConfigurator);
    }

    @Override // io.sentry.IFeedbackApi
    public void show(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        this.scopes.getOptions().getFeedbackOptions().getFormHandler().showForm(sentryId, optionsConfigurator);
    }

    @Override // io.sentry.IFeedbackApi
    public void enableOnShake() {
        this.scopes.getOptions().getFeedbackOptions().getShakeController().enableOnShake();
    }

    @Override // io.sentry.IFeedbackApi
    public void disableOnShake() {
        this.scopes.getOptions().getFeedbackOptions().getShakeController().disableOnShake();
    }

    @Override // io.sentry.IFeedbackApi
    public boolean isOnShakeEnabled() {
        return this.scopes.getOptions().getFeedbackOptions().getShakeController().isOnShakeEnabled();
    }

    @Override // io.sentry.IFeedbackApi
    public SentryId capture(Feedback feedback) {
        return this.scopes.captureFeedback(feedback);
    }

    @Override // io.sentry.IFeedbackApi
    public SentryId capture(Feedback feedback, Hint hint) {
        return this.scopes.captureFeedback(feedback, hint);
    }

    @Override // io.sentry.IFeedbackApi
    public SentryId capture(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return this.scopes.captureFeedback(feedback, hint, scopeCallback);
    }
}
