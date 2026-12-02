package com.easytrip.user.core.datasource.deleteAutomaticRecharge;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DeleteAutomaticRechargeDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.deleteAutomaticRecharge.DeleteAutomaticRechargeDatasource", f = "DeleteAutomaticRechargeDatasource.kt", i = {}, l = {19, 25}, m = "deleteAutomaticRecharge", n = {}, s = {})
/* loaded from: classes3.dex */
public final class DeleteAutomaticRechargeDatasource$deleteAutomaticRecharge$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeleteAutomaticRechargeDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteAutomaticRechargeDatasource$deleteAutomaticRecharge$1(DeleteAutomaticRechargeDatasource deleteAutomaticRechargeDatasource, Continuation<? super DeleteAutomaticRechargeDatasource$deleteAutomaticRecharge$1> continuation) {
        super(continuation);
        this.this$0 = deleteAutomaticRechargeDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteAutomaticRecharge(this);
    }
}
