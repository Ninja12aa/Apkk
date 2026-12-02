package zendesk.chat;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* loaded from: classes3.dex */
public final class BaseModule_RetrofitFactory implements Factory<Retrofit> {
    private final Provider<ChatConfig> chatConfigProvider;
    private final Provider<Gson> gsonProvider;
    private final Provider<OkHttpClient> okHttpClientProvider;

    public BaseModule_RetrofitFactory(Provider<ChatConfig> provider, Provider<Gson> provider2, Provider<OkHttpClient> provider3) {
        this.chatConfigProvider = provider;
        this.gsonProvider = provider2;
        this.okHttpClientProvider = provider3;
    }

    @Override // javax.inject.Provider
    public Retrofit get() {
        return retrofit(this.chatConfigProvider.get(), this.gsonProvider.get(), this.okHttpClientProvider.get());
    }

    public static BaseModule_RetrofitFactory create(Provider<ChatConfig> provider, Provider<Gson> provider2, Provider<OkHttpClient> provider3) {
        return new BaseModule_RetrofitFactory(provider, provider2, provider3);
    }

    public static Retrofit retrofit(Object obj, Gson gson, OkHttpClient okHttpClient) {
        return (Retrofit) Preconditions.checkNotNull(BaseModule.retrofit((ChatConfig) obj, gson, okHttpClient), "Cannot return null from a non-@Nullable @Provides method");
    }
}
