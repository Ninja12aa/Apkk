package zendesk.messaging;

import androidx.appcompat.app.AppCompatActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import zendesk.belvedere.ImageStream;

/* loaded from: classes3.dex */
public final class MessagingActivityModule_BelvedereUiFactory implements Factory<ImageStream> {
    private final Provider<AppCompatActivity> activityProvider;

    public MessagingActivityModule_BelvedereUiFactory(Provider<AppCompatActivity> provider) {
        this.activityProvider = provider;
    }

    @Override // javax.inject.Provider
    public ImageStream get() {
        return belvedereUi(this.activityProvider.get());
    }

    public static MessagingActivityModule_BelvedereUiFactory create(Provider<AppCompatActivity> provider) {
        return new MessagingActivityModule_BelvedereUiFactory(provider);
    }

    public static ImageStream belvedereUi(AppCompatActivity appCompatActivity) {
        return (ImageStream) Preconditions.checkNotNull(MessagingActivityModule.belvedereUi(appCompatActivity), "Cannot return null from a non-@Nullable @Provides method");
    }
}
