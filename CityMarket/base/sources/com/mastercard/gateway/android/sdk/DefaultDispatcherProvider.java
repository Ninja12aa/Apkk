package com.mastercard.gateway.android.sdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p316te.C;

/* JADX INFO: compiled from: Coroutines.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/mastercard/gateway/android/sdk/DefaultDispatcherProvider;", "Lcom/mastercard/gateway/android/sdk/DispatcherProvider;", "()V", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DefaultDispatcherProvider implements DispatcherProvider {
    @Override // com.mastercard.gateway.android.sdk.DispatcherProvider
    @NotNull
    /* JADX INFO: renamed from: default, reason: not valid java name */
    public C mo2default() {
        return DispatcherProvider.DefaultImpls.m3default(this);
    }

    @Override // com.mastercard.gateway.android.sdk.DispatcherProvider
    @NotNull
    public C io() {
        return DispatcherProvider.DefaultImpls.io(this);
    }

    @Override // com.mastercard.gateway.android.sdk.DispatcherProvider
    @NotNull
    public C main() {
        return DispatcherProvider.DefaultImpls.main(this);
    }

    @Override // com.mastercard.gateway.android.sdk.DispatcherProvider
    @NotNull
    public C unconfined() {
        return DispatcherProvider.DefaultImpls.unconfined(this);
    }
}
