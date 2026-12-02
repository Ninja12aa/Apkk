package com.easytrip.user.core.datasource.cancelReasons;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CancelReasonsDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.cancelReasons.CancelReasonsDatasource", f = "CancelReasonsDatasource.kt", i = {}, l = {19, 25}, m = "getCancelReasons", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CancelReasonsDatasource$getCancelReasons$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CancelReasonsDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CancelReasonsDatasource$getCancelReasons$1(CancelReasonsDatasource cancelReasonsDatasource, Continuation<? super CancelReasonsDatasource$getCancelReasons$1> continuation) {
        super(continuation);
        this.this$0 = cancelReasonsDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getCancelReasons(this);
    }
}
