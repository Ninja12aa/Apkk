package zendesk.chat;

import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class ZendeskConnectionProvider_Factory implements Factory<ZendeskConnectionProvider> {
    private final Provider<ChatSessionManager> chatSessionManagerProvider;
    private final Provider<MainThreadPoster> mainThreadPosterProvider;

    public ZendeskConnectionProvider_Factory(Provider<ChatSessionManager> provider, Provider<MainThreadPoster> provider2) {
        this.chatSessionManagerProvider = provider;
        this.mainThreadPosterProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ZendeskConnectionProvider get() {
        return new ZendeskConnectionProvider(this.chatSessionManagerProvider.get(), this.mainThreadPosterProvider.get());
    }

    public static ZendeskConnectionProvider_Factory create(Provider<ChatSessionManager> provider, Provider<MainThreadPoster> provider2) {
        return new ZendeskConnectionProvider_Factory(provider, provider2);
    }

    public static ZendeskConnectionProvider newInstance(Object obj, Object obj2) {
        return new ZendeskConnectionProvider((ChatSessionManager) obj, (MainThreadPoster) obj2);
    }
}
