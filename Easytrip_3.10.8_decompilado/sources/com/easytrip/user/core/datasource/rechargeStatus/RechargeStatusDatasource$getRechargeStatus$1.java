package com.easytrip.user.core.datasource.rechargeStatus;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RechargeStatusDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.rechargeStatus.RechargeStatusDatasource", f = "RechargeStatusDatasource.kt", i = {}, l = {21, 27}, m = "getRechargeStatus", n = {}, s = {})
/* loaded from: classes3.dex */
public final class RechargeStatusDatasource$getRechargeStatus$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RechargeStatusDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargeStatusDatasource$getRechargeStatus$1(RechargeStatusDatasource rechargeStatusDatasource, Continuation<? super RechargeStatusDatasource$getRechargeStatus$1> continuation) {
        super(continuation);
        this.this$0 = rechargeStatusDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getRechargeStatus(this);
    }
}
