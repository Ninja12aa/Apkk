package com.easytrip.user.core.datasource.myroute.calculateroute;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CalculateRouteStoreRequestDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.myroute.calculateroute.CalculateRouteStoreRequestDatasource", f = "CalculateRouteStoreRequestDatasource.kt", i = {0}, l = {25, 35}, m = "getCalculateRouteStoreRequest", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CalculateRouteStoreRequestDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1(CalculateRouteStoreRequestDatasource calculateRouteStoreRequestDatasource, Continuation<? super CalculateRouteStoreRequestDatasource$getCalculateRouteStoreRequest$1> continuation) {
        super(continuation);
        this.this$0 = calculateRouteStoreRequestDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCalculateRouteStoreRequest(null, null, null, null, this);
    }
}
