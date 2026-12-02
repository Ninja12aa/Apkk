package zendesk.messaging.ui;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class MessagingCellPropsFactory_Factory implements Factory<MessagingCellPropsFactory> {
    private final Provider<Resources> resourcesProvider;

    public MessagingCellPropsFactory_Factory(Provider<Resources> provider) {
        this.resourcesProvider = provider;
    }

    @Override // javax.inject.Provider
    public MessagingCellPropsFactory get() {
        return new MessagingCellPropsFactory(this.resourcesProvider.get());
    }

    public static MessagingCellPropsFactory_Factory create(Provider<Resources> provider) {
        return new MessagingCellPropsFactory_Factory(provider);
    }

    public static MessagingCellPropsFactory newInstance(Resources resources) {
        return new MessagingCellPropsFactory(resources);
    }
}
