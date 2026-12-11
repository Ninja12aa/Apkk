package io.sentry.android.core;

import android.content.Context;
import io.sentry.SentryFeedbackOptions;
import io.sentry.android.core.SentryUserFeedbackForm;
import io.sentry.protocol.SentryId;

@Deprecated
/* loaded from: classes4.dex */
public final class SentryUserFeedbackDialog extends SentryUserFeedbackForm {

    @Deprecated
    public interface OptionsConfiguration extends SentryUserFeedbackForm.OptionsConfiguration {
    }

    SentryUserFeedbackDialog(Context context, int i, SentryId sentryId, SentryUserFeedbackForm.OptionsConfiguration optionsConfiguration, SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
        super(context, i, sentryId, optionsConfiguration, optionsConfigurator);
    }

    @Deprecated
    public static class Builder extends SentryUserFeedbackForm.Builder {
        @Deprecated
        public Builder(Context context) {
            super(context);
        }

        @Deprecated
        public Builder(Context context, int i) {
            super(context, i);
        }

        @Deprecated
        public Builder(Context context, OptionsConfiguration optionsConfiguration) {
            super(context, optionsConfiguration);
        }

        @Deprecated
        public Builder(Context context, int i, OptionsConfiguration optionsConfiguration) {
            super(context, i, optionsConfiguration);
        }

        @Override // io.sentry.android.core.SentryUserFeedbackForm.Builder
        @Deprecated
        public Builder configurator(SentryFeedbackOptions.OptionsConfigurator optionsConfigurator) {
            super.configurator(optionsConfigurator);
            return this;
        }

        @Override // io.sentry.android.core.SentryUserFeedbackForm.Builder
        @Deprecated
        public Builder associatedEventId(SentryId sentryId) {
            super.associatedEventId(sentryId);
            return this;
        }

        @Override // io.sentry.android.core.SentryUserFeedbackForm.Builder
        @Deprecated
        public SentryUserFeedbackDialog create() {
            return new SentryUserFeedbackDialog(this.context, this.themeResId, this.associatedEventId, this.configuration, this.configurator);
        }
    }
}
