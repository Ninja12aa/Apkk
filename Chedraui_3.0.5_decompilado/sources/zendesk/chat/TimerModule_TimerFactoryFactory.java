package zendesk.chat;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import zendesk.messaging.components.Timer;

/* loaded from: classes3.dex */
public final class TimerModule_TimerFactoryFactory implements Factory<Timer.Factory> {
    private final Provider<Handler> handlerProvider;

    public TimerModule_TimerFactoryFactory(Provider<Handler> provider) {
        this.handlerProvider = provider;
    }

    @Override // javax.inject.Provider
    public Timer.Factory get() {
        return timerFactory(this.handlerProvider.get());
    }

    public static TimerModule_TimerFactoryFactory create(Provider<Handler> provider) {
        return new TimerModule_TimerFactoryFactory(provider);
    }

    public static Timer.Factory timerFactory(Handler handler) {
        return (Timer.Factory) Preconditions.checkNotNull(TimerModule.timerFactory(handler), "Cannot return null from a non-@Nullable @Provides method");
    }
}
