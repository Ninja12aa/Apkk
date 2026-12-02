package zendesk.chat;

import android.os.Handler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* loaded from: classes3.dex */
public final class MainThreadPoster_Factory implements Factory<MainThreadPoster> {
    private final Provider<Handler> mainHandlerProvider;

    public MainThreadPoster_Factory(Provider<Handler> provider) {
        this.mainHandlerProvider = provider;
    }

    @Override // javax.inject.Provider
    public MainThreadPoster get() {
        return new MainThreadPoster(this.mainHandlerProvider.get());
    }

    public static MainThreadPoster_Factory create(Provider<Handler> provider) {
        return new MainThreadPoster_Factory(provider);
    }

    public static MainThreadPoster newInstance(Handler handler) {
        return new MainThreadPoster(handler);
    }
}
