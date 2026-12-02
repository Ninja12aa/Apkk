package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface IFeedbackApi {
    void a();

    void b(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator);

    SentryId c(Feedback feedback);

    SentryId d(Feedback feedback, Hint hint, ScopeCallback scopeCallback);

    SentryId e(Feedback feedback, Hint hint);

    void f(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator);
}
