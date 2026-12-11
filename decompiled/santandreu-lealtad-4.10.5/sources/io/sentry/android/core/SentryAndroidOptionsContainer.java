package io.sentry.android.core;

import io.sentry.OptionsContainer;

/* loaded from: classes4.dex */
final class SentryAndroidOptionsContainer extends OptionsContainer<SentryAndroidOptions> {
    SentryAndroidOptionsContainer() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.sentry.OptionsContainer
    public SentryAndroidOptions createInstance() {
        return new SentryAndroidOptions();
    }
}
