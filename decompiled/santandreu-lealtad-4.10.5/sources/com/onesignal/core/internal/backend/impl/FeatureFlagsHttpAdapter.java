package com.onesignal.core.internal.backend.impl;

import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.http.IHttpClient;
import com.onesignal.features.IFeatureFlagsHttp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureFlagsBackendService.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/onesignal/core/internal/backend/impl/FeatureFlagsHttpAdapter;", "Lcom/onesignal/features/IFeatureFlagsHttp;", "http", "Lcom/onesignal/core/internal/http/IHttpClient;", "(Lcom/onesignal/core/internal/http/IHttpClient;)V", "get", "Lcom/onesignal/features/FeatureFlagsHttpResponse;", "relativePath", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
final class FeatureFlagsHttpAdapter implements IFeatureFlagsHttp {
    private final IHttpClient http;

    public FeatureFlagsHttpAdapter(IHttpClient http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.http = http;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.features.IFeatureFlagsHttp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object get(java.lang.String r5, kotlin.coroutines.Continuation<? super com.onesignal.features.FeatureFlagsHttpResponse> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter$get$1
            if (r0 == 0) goto L14
            r0 = r6
            com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter$get$1 r0 = (com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter$get$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter$get$1 r0 = new com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter$get$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.onesignal.core.internal.http.IHttpClient r6 = r4.http
            r0.label = r3
            r2 = 0
            java.lang.Object r6 = r6.get(r5, r2, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            com.onesignal.core.internal.http.HttpResponse r6 = (com.onesignal.core.internal.http.HttpResponse) r6
            com.onesignal.features.FeatureFlagsHttpResponse r5 = new com.onesignal.features.FeatureFlagsHttpResponse
            int r0 = r6.getStatusCode()
            java.lang.String r6 = r6.getPayload()
            r5.<init>(r0, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter.get(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
