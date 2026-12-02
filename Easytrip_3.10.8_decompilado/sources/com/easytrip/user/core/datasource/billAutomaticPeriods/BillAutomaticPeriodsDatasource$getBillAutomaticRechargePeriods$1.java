package com.easytrip.user.core.datasource.billAutomaticPeriods;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BillAutomaticPeriodsDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.billAutomaticPeriods.BillAutomaticPeriodsDatasource", f = "BillAutomaticPeriodsDatasource.kt", i = {}, l = {19, 25}, m = "getBillAutomaticRechargePeriods", n = {}, s = {})
/* loaded from: classes3.dex */
public final class BillAutomaticPeriodsDatasource$getBillAutomaticRechargePeriods$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BillAutomaticPeriodsDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillAutomaticPeriodsDatasource$getBillAutomaticRechargePeriods$1(BillAutomaticPeriodsDatasource billAutomaticPeriodsDatasource, Continuation<? super BillAutomaticPeriodsDatasource$getBillAutomaticRechargePeriods$1> continuation) {
        super(continuation);
        this.this$0 = billAutomaticPeriodsDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getBillAutomaticRechargePeriods(this);
    }
}
