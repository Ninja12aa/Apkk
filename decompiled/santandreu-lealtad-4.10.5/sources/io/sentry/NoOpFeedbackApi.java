package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public final class NoOpFeedbackApi implements IFeedbackApi {
    private static final NoOpFeedbackApi instance = new NoOpFeedbackApi();

    @Override // io.sentry.IFeedbackApi
    public void disableOnShake() {
    }

    @Override // io.sentry.IFeedbackApi
    public void enableOnShake() {
    }

    @Override // io.sentry.IFeedbackApi
    public boolean isOnShakeEnabled() {
        return false;
    }

    @Override // io.sentry.IFeedbackApi
    public void show() {
    }

    @Override // io.sentry.IFeedbackApi
    public void show(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
    }

    @Override // io.sentry.IFeedbackApi
    public void show(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
    }

    private NoOpFeedbackApi() {
    }

    public static NoOpFeedbackApi getInstance() {
        return instance;
    }

    @Override // io.sentry.IFeedbackApi
    public SentryId capture(Feedback feedback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IFeedbackApi
    public SentryId capture(Feedback feedback, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IFeedbackApi
    public SentryId capture(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return SentryId.EMPTY_ID;
    }
}
