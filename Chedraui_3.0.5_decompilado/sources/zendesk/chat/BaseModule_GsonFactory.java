package zendesk.chat;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* loaded from: classes3.dex */
public final class BaseModule_GsonFactory implements Factory<Gson> {
    private static final BaseModule_GsonFactory INSTANCE = new BaseModule_GsonFactory();

    @Override // javax.inject.Provider
    public Gson get() {
        return gson();
    }

    public static BaseModule_GsonFactory create() {
        return INSTANCE;
    }

    public static Gson gson() {
        return (Gson) Preconditions.checkNotNull(BaseModule.gson(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
