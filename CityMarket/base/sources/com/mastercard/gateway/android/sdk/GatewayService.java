package com.mastercard.gateway.android.sdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: compiled from: API.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b`\u0018\u00002\u00020\u0001JB\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\nJL\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/mastercard/gateway/android/sdk/GatewayService;", "", "", "apiVersion", "merchantId", "sessionId", "authHeader", "Lcom/mastercard/gateway/android/sdk/GatewayMap;", "payload", "updateSession", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "orderId", "transactionId", "authentication", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mastercard/gateway/android/sdk/GatewayMap;Lcd/b;)Ljava/lang/Object;", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface GatewayService {
    @Headers({"TNSI_TOGGLES_ON: Enable new 3DS API"})
    @PUT("version/{apiVersion}/merchant/{merchantId}/order/{orderId}/transaction/{transactionId}")
    @Nullable
    Object authentication(@Path("apiVersion") @NotNull String str, @Path("merchantId") @NotNull String str2, @Path("orderId") @NotNull String str3, @Path("transactionId") @NotNull String str4, @Header("Authorization") @NotNull String str5, @Body @NotNull GatewayMap gatewayMap, @NotNull b<? super GatewayMap> bVar);

    @PUT("version/{apiVersion}/merchant/{merchantId}/session/{sessionId}")
    @Nullable
    Object updateSession(@Path("apiVersion") @NotNull String str, @Path("merchantId") @NotNull String str2, @Path("sessionId") @NotNull String str3, @Header("Authorization") @NotNull String str4, @Body @NotNull GatewayMap gatewayMap, @NotNull b<? super GatewayMap> bVar);
}
