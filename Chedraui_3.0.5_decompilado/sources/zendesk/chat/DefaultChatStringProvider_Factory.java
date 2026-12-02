package zendesk.chat;

import android.content.Context;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class DefaultChatStringProvider_Factory implements Factory<DefaultChatStringProvider> {
    private final Provider<Context> contextProvider;

    public DefaultChatStringProvider_Factory(Provider<Context> provider) {
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public DefaultChatStringProvider get() {
        return new DefaultChatStringProvider(this.contextProvider.get());
    }

    public static DefaultChatStringProvider_Factory create(Provider<Context> provider) {
        return new DefaultChatStringProvider_Factory(provider);
    }

    public static DefaultChatStringProvider newInstance(Context context) {
        return new DefaultChatStringProvider(context);
    }
}
