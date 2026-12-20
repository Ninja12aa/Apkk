package com.mastercard.gateway.android.sdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: compiled from: API.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/mastercard/gateway/android/sdk/ChallengeCompleteService;", "", "", "url", "challengeComplete", "(Ljava/lang/String;Lcd/b;)Ljava/lang/Object;", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ChallengeCompleteService {
    @POST
    @Nullable
    Object challengeComplete(@Url @NotNull String str, @NotNull b<? super String> bVar);
}
