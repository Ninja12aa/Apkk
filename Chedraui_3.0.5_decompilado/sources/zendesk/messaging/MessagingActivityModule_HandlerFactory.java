package zendesk.messaging;

import android.os.Handler;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class MessagingActivityModule_HandlerFactory implements Factory<Handler> {
    private static final MessagingActivityModule_HandlerFactory INSTANCE = new MessagingActivityModule_HandlerFactory();

    @Override // javax.inject.Provider
    public Handler get() {
        return handler();
    }

    public static MessagingActivityModule_HandlerFactory create() {
        return INSTANCE;
    }

    public static Handler handler() {
        return (Handler) Preconditions.checkNotNull(MessagingActivityModule.handler(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
