package com.mastercard.gateway.android.sdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mastercard/gateway/android/sdk/AuthenticationCallback;", "", "onComplete", "", "response", "Lcom/mastercard/gateway/android/sdk/AuthenticationResponse;", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AuthenticationCallback {
    void onComplete(@NotNull AuthenticationResponse response);
}
