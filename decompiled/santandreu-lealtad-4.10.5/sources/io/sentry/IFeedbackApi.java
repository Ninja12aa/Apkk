package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public interface IFeedbackApi {
    SentryId capture(Feedback feedback);

    SentryId capture(Feedback feedback, Hint hint);

    SentryId capture(Feedback feedback, Hint hint, ScopeCallback scopeCallback);

    void disableOnShake();

    void enableOnShake();

    boolean isOnShakeEnabled();

    void show();

    void show(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator);

    void show(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator);
}
