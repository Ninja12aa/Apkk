package zendesk.messaging;

import androidx.appcompat.app.AppCompatActivity;
import dagger.internal.Factory;
import javax.inject.Provider;
import zendesk.messaging.components.DateProvider;

/* loaded from: classes3.dex */
public final class MessagingDialog_Factory implements Factory<MessagingDialog> {
    private final Provider<AppCompatActivity> appCompatActivityProvider;
    private final Provider<DateProvider> dateProvider;
    private final Provider<MessagingViewModel> messagingViewModelProvider;

    public MessagingDialog_Factory(Provider<AppCompatActivity> provider, Provider<MessagingViewModel> provider2, Provider<DateProvider> provider3) {
        this.appCompatActivityProvider = provider;
        this.messagingViewModelProvider = provider2;
        this.dateProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MessagingDialog get() {
        return new MessagingDialog(this.appCompatActivityProvider.get(), this.messagingViewModelProvider.get(), this.dateProvider.get());
    }

    public static MessagingDialog_Factory create(Provider<AppCompatActivity> provider, Provider<MessagingViewModel> provider2, Provider<DateProvider> provider3) {
        return new MessagingDialog_Factory(provider, provider2, provider3);
    }

    public static MessagingDialog newInstance(AppCompatActivity appCompatActivity, MessagingViewModel messagingViewModel, DateProvider dateProvider) {
        return new MessagingDialog(appCompatActivity, messagingViewModel, dateProvider);
    }
}
