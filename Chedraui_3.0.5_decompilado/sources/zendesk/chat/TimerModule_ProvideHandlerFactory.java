package zendesk.chat;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class TimerModule_ProvideHandlerFactory implements Factory<Handler> {
    private static final TimerModule_ProvideHandlerFactory INSTANCE = new TimerModule_ProvideHandlerFactory();

    @Override // javax.inject.Provider
    public Handler get() {
        return provideHandler();
    }

    public static TimerModule_ProvideHandlerFactory create() {
        return INSTANCE;
    }

    public static Handler provideHandler() {
        return (Handler) Preconditions.checkNotNull(TimerModule.provideHandler(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
