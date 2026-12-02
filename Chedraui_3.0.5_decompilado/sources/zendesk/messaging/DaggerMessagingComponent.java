package zendesk.messaging;

import android.content.Context;
import android.content.res.Resources;
import com.squareup.picasso.Picasso;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import java.util.List;
import javax.inject.Provider;
import zendesk.belvedere.Belvedere;
import zendesk.messaging.MessagingComponent;

/* loaded from: classes3.dex */
final class DaggerMessagingComponent implements MessagingComponent {
    private Provider<Context> appContextProvider;
    private Provider<BelvedereMediaHolder> belvedereMediaHolderProvider;
    private Provider<Belvedere> belvedereProvider;
    private Provider<List<Engine>> enginesProvider;
    private final MessagingConfiguration messagingConfiguration;
    private Provider<MessagingConfiguration> messagingConfigurationProvider;
    private Provider<MessagingConversationLog> messagingConversationLogProvider;
    private Provider<MessagingEventSerializer> messagingEventSerializerProvider;
    private Provider<MessagingModel> messagingModelProvider;
    private Provider<MessagingViewModel> messagingViewModelProvider;
    private Provider<Picasso> picassoProvider;
    private Provider<Resources> resourcesProvider;
    private Provider<TimestampFactory> timestampFactoryProvider;

    private DaggerMessagingComponent(Context context, List<Engine> list, MessagingConfiguration messagingConfiguration) {
        this.messagingConfiguration = messagingConfiguration;
        initialize(context, list, messagingConfiguration);
    }

    public static MessagingComponent.Builder builder() {
        return new Builder();
    }

    private void initialize(Context context, List<Engine> list, MessagingConfiguration messagingConfiguration) {
        Factory create = InstanceFactory.create(context);
        this.appContextProvider = create;
        this.picassoProvider = DoubleCheck.provider(MessagingModule_PicassoFactory.create(create));
        this.resourcesProvider = DoubleCheck.provider(MessagingModule_ResourcesFactory.create(this.appContextProvider));
        this.enginesProvider = InstanceFactory.create(list);
        this.messagingConfigurationProvider = InstanceFactory.create(messagingConfiguration);
        TimestampFactory_Factory create2 = TimestampFactory_Factory.create(this.appContextProvider);
        this.timestampFactoryProvider = create2;
        Provider<MessagingEventSerializer> provider = DoubleCheck.provider(MessagingEventSerializer_Factory.create(this.appContextProvider, create2));
        this.messagingEventSerializerProvider = provider;
        Provider<MessagingConversationLog> provider2 = DoubleCheck.provider(MessagingConversationLog_Factory.create(provider));
        this.messagingConversationLogProvider = provider2;
        Provider<MessagingModel> provider3 = DoubleCheck.provider(MessagingModel_Factory.create(this.resourcesProvider, this.enginesProvider, this.messagingConfigurationProvider, provider2));
        this.messagingModelProvider = provider3;
        this.messagingViewModelProvider = DoubleCheck.provider(MessagingViewModel_Factory.create(provider3));
        this.belvedereProvider = DoubleCheck.provider(MessagingModule_BelvedereFactory.create(this.appContextProvider));
        this.belvedereMediaHolderProvider = DoubleCheck.provider(BelvedereMediaHolder_Factory.create());
    }

    @Override // zendesk.messaging.MessagingComponent
    public MessagingConfiguration messagingConfiguration() {
        return this.messagingConfiguration;
    }

    @Override // zendesk.messaging.MessagingComponent
    public Picasso picasso() {
        return this.picassoProvider.get();
    }

    @Override // zendesk.messaging.MessagingComponent
    public Resources resources() {
        return this.resourcesProvider.get();
    }

    @Override // zendesk.messaging.MessagingComponent
    public MessagingViewModel messagingViewModel() {
        return this.messagingViewModelProvider.get();
    }

    @Override // zendesk.messaging.MessagingComponent
    public Belvedere belvedere() {
        return this.belvedereProvider.get();
    }

    @Override // zendesk.messaging.MessagingComponent
    public BelvedereMediaHolder belvedereMediaHolder() {
        return this.belvedereMediaHolderProvider.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static final class Builder implements MessagingComponent.Builder {
        private Context appContext;
        private List<Engine> engines;
        private MessagingConfiguration messagingConfiguration;

        private Builder() {
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public /* bridge */ /* synthetic */ MessagingComponent.Builder engines(List list) {
            return engines((List<Engine>) list);
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public Builder appContext(Context context) {
            this.appContext = (Context) Preconditions.checkNotNull(context);
            return this;
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public Builder engines(List<Engine> list) {
            this.engines = (List) Preconditions.checkNotNull(list);
            return this;
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public Builder messagingConfiguration(MessagingConfiguration messagingConfiguration) {
            this.messagingConfiguration = (MessagingConfiguration) Preconditions.checkNotNull(messagingConfiguration);
            return this;
        }

        @Override // zendesk.messaging.MessagingComponent.Builder
        public MessagingComponent build() {
            Preconditions.checkBuilderRequirement(this.appContext, Context.class);
            Preconditions.checkBuilderRequirement(this.engines, List.class);
            Preconditions.checkBuilderRequirement(this.messagingConfiguration, MessagingConfiguration.class);
            return new DaggerMessagingComponent(this.appContext, this.engines, this.messagingConfiguration);
        }
    }
}
