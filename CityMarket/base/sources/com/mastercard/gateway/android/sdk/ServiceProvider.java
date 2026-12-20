package com.mastercard.gateway.android.sdk;

import B.l;
import android.os.Build;
import java.util.concurrent.TimeUnit;
import okhttp3.CertificatePinner;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.scalars.ScalarsConverterFactory;

/* JADX INFO: compiled from: API.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\t\u001a\u00020\nH\u0002¨\u0006\u000b"}, d2 = {"Lcom/mastercard/gateway/android/sdk/ServiceProvider;", "", "()V", "buildChallengeCompleteApi", "Lcom/mastercard/gateway/android/sdk/ChallengeCompleteService;", "region", "Lcom/mastercard/gateway/android/sdk/GatewayRegion;", "buildGatewayService", "Lcom/mastercard/gateway/android/sdk/GatewayService;", "buildHttpClient", "Lokhttp3/OkHttpClient;", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ServiceProvider {

    @NotNull
    public static final ServiceProvider INSTANCE = new ServiceProvider();

    private ServiceProvider() {
    }

    private final OkHttpClient buildHttpClient() {
        a aVar = new a();
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(null, 1, null);
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient.Builder builderConnectTimeout = new OkHttpClient.Builder().addInterceptor(aVar).addInterceptor(httpLoggingInterceptor).certificatePinner(new CertificatePinner.Builder().add(BuildConfig.CERTIFICATE_HOSTNAME, BuildConfig.ROOT_CA_FINGERPRINT).add(BuildConfig.CERTIFICATE_HOSTNAME, BuildConfig.ROOT_BACKUP_CA_FINGERPRINT).build()).connectTimeout(1L, TimeUnit.MINUTES);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builderConnectTimeout.readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response buildHttpClient$lambda$0(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        String str = Build.VERSION.RELEASE;
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        StringBuilder sbM = l.m("Gateway-Android-SDK/2.0.14 ", str, ", ", str2, " ");
        sbM.append(str3);
        return chain.proceed(builderNewBuilder.addHeader("User-Agent", sbM.toString()).build());
    }

    @NotNull
    public final ChallengeCompleteService buildChallengeCompleteApi(@NotNull GatewayRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        Object objCreate = new Retrofit.Builder().baseUrl(region.getBaseUrl()).addConverterFactory(ScalarsConverterFactory.create()).client(buildHttpClient()).build().create(ChallengeCompleteService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (ChallengeCompleteService) objCreate;
    }

    @NotNull
    public final GatewayService buildGatewayService(@NotNull GatewayRegion region) {
        Intrinsics.checkNotNullParameter(region, "region");
        Object objCreate = new Retrofit.Builder().baseUrl(region.getApiBaseUrl()).addConverterFactory(GsonConverterFactory.create()).client(buildHttpClient()).build().create(GatewayService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (GatewayService) objCreate;
    }
}
