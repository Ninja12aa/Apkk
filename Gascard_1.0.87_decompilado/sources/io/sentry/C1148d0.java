package io.sentry;

import io.sentry.SentryFeedbackOptions;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryId;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1148d0 implements IFeedbackApi {

    /* renamed from: a, reason: collision with root package name */
    public static final C1148d0 f9866a = new Object();

    @Override // io.sentry.IFeedbackApi
    public final SentryId c(Feedback feedback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId d(Feedback feedback, Hint hint, ScopeCallback scopeCallback) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IFeedbackApi
    public final SentryId e(Feedback feedback, Hint hint) {
        return SentryId.EMPTY_ID;
    }

    @Override // io.sentry.IFeedbackApi
    public final void a() {
    }

    @Override // io.sentry.IFeedbackApi
    public final void b(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
    }

    @Override // io.sentry.IFeedbackApi
    public final void f(SentryId sentryId, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
    }
}
