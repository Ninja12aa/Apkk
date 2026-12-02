package com.easytrip.user.core.datasource.recharges;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RechargesDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.recharges.RechargesDatasource", f = "RechargesDatasource.kt", i = {}, l = {24, 33}, m = "getRecharges", n = {}, s = {})
/* loaded from: classes3.dex */
public final class RechargesDatasource$getRecharges$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RechargesDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargesDatasource$getRecharges$1(RechargesDatasource rechargesDatasource, Continuation<? super RechargesDatasource$getRecharges$1> continuation) {
        super(continuation);
        this.this$0 = rechargesDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getRecharges(null, null, null, this);
    }
}
