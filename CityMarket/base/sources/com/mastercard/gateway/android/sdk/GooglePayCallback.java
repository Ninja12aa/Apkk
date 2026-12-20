package com.mastercard.gateway.android.sdk;

import com.google.android.gms.common.api.Status;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: GooglePay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/mastercard/gateway/android/sdk/GooglePayCallback;", "", "onCancelled", "", "onError", "status", "Lcom/google/android/gms/common/api/Status;", "onSuccess", "paymentData", "Lorg/json/JSONObject;", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface GooglePayCallback {
    void onCancelled();

    void onError(@NotNull Status status);

    void onSuccess(@NotNull JSONObject paymentData);
}
