package com.easytrip.user.core.datasource.recharges;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetPointsOfSaleDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.recharges.GetPointsOfSaleDatasource", f = "GetPointsOfSaleDatasource.kt", i = {0}, l = {20, 26}, m = "getPointsOfSale", n = {"this"}, s = {"L$0"})
/* loaded from: classes3.dex */
public final class GetPointsOfSaleDatasource$getPointsOfSale$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetPointsOfSaleDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetPointsOfSaleDatasource$getPointsOfSale$1(GetPointsOfSaleDatasource getPointsOfSaleDatasource, Continuation<? super GetPointsOfSaleDatasource$getPointsOfSale$1> continuation) {
        super(continuation);
        this.this$0 = getPointsOfSaleDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getPointsOfSale(this);
    }
}
