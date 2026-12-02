package com.easytrip.user.core.datasource.updatetermsandconditions;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateTermsAndConditionsDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.updatetermsandconditions.UpdateTermsAndConditionsDatasource", f = "UpdateTermsAndConditionsDatasource.kt", i = {}, l = {22, 29}, m = "updateTermsAndConditions", n = {}, s = {})
/* loaded from: classes3.dex */
public final class UpdateTermsAndConditionsDatasource$updateTermsAndConditions$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateTermsAndConditionsDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateTermsAndConditionsDatasource$updateTermsAndConditions$1(UpdateTermsAndConditionsDatasource updateTermsAndConditionsDatasource, Continuation<? super UpdateTermsAndConditionsDatasource$updateTermsAndConditions$1> continuation) {
        super(continuation);
        this.this$0 = updateTermsAndConditionsDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateTermsAndConditions(null, this);
    }
}
