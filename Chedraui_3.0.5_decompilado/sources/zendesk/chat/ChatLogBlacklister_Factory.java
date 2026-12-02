package zendesk.chat;

import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class ChatLogBlacklister_Factory implements Factory<ChatLogBlacklister> {
    private final Provider<BaseStorage> baseStorageProvider;

    public ChatLogBlacklister_Factory(Provider<BaseStorage> provider) {
        this.baseStorageProvider = provider;
    }

    @Override // javax.inject.Provider
    public ChatLogBlacklister get() {
        return new ChatLogBlacklister(this.baseStorageProvider.get());
    }

    public static ChatLogBlacklister_Factory create(Provider<BaseStorage> provider) {
        return new ChatLogBlacklister_Factory(provider);
    }

    public static ChatLogBlacklister newInstance(Object obj) {
        return new ChatLogBlacklister((BaseStorage) obj);
    }
}
