package com.easytrip.user.core.network;

import com.google.gson.GsonBuilder;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: ApiService.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"httpClient", "Lokhttp3/OkHttpClient;", "kotlin.jvm.PlatformType", "httpClientBuilder", "Lokhttp3/OkHttpClient$Builder;", "retrofit", "Lretrofit2/Retrofit;", "app_googleRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ApiServiceKt {
    private static final OkHttpClient httpClient;
    private static final OkHttpClient.Builder httpClientBuilder;
    private static final Retrofit retrofit;

    public static final /* synthetic */ Retrofit access$getRetrofit$p() {
        return retrofit;
    }

    static {
        OkHttpClient.Builder writeTimeout = new OkHttpClient.Builder().connectTimeout(45L, TimeUnit.SECONDS).readTimeout(45L, TimeUnit.SECONDS).writeTimeout(45L, TimeUnit.SECONDS);
        httpClientBuilder = writeTimeout;
        OkHttpClient build = writeTimeout.build();
        httpClient = build;
        retrofit = new Retrofit.Builder().baseUrl("https://easytrip.com.mx/").addConverterFactory(GsonConverterFactory.create(new GsonBuilder().create())).client(build).build();
    }
}
