package com.easytrip.user.core.datasource.mytrips;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DisputeReasonsDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.mytrips.DisputeReasonsDatasource", f = "DisputeReasonsDatasource.kt", i = {}, l = {20, 26}, m = "getDisputeReasons", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DisputeReasonsDatasource$getDisputeReasons$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DisputeReasonsDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisputeReasonsDatasource$getDisputeReasons$1(DisputeReasonsDatasource disputeReasonsDatasource, Continuation<? super DisputeReasonsDatasource$getDisputeReasons$1> continuation) {
        super(continuation);
        this.this$0 = disputeReasonsDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getDisputeReasons(this);
    }
}
