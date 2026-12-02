package zendesk.chat;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes3.dex */
public final class BaseModule_ScheduledExecutorServiceFactory implements Factory<ScheduledExecutorService> {
    private static final BaseModule_ScheduledExecutorServiceFactory INSTANCE = new BaseModule_ScheduledExecutorServiceFactory();

    @Override // javax.inject.Provider
    public ScheduledExecutorService get() {
        return scheduledExecutorService();
    }

    public static BaseModule_ScheduledExecutorServiceFactory create() {
        return INSTANCE;
    }

    public static ScheduledExecutorService scheduledExecutorService() {
        return (ScheduledExecutorService) Preconditions.checkNotNull(BaseModule.scheduledExecutorService(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
