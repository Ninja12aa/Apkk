package zendesk.messaging;

import android.content.Context;
import android.content.res.Resources;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class MessagingModule_ResourcesFactory implements Factory<Resources> {
    private final Provider<Context> contextProvider;

    public MessagingModule_ResourcesFactory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public Resources get() {
        return resources(this.contextProvider.get());
    }

    public static MessagingModule_ResourcesFactory create(Provider<Context> provider) {
        return new MessagingModule_ResourcesFactory(provider);
    }

    public static Resources resources(Context context) {
        return (Resources) Preconditions.checkNotNull(MessagingModule.resources(context), "Cannot return null from a non-@Nullable @Provides method");
    }
}
