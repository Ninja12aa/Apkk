package com.mastercard.gateway.android.sdk;

import okhttp3.Interceptor;
import okhttp3.Response;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        return ServiceProvider.buildHttpClient$lambda$0(chain);
    }
}
