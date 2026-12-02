package com.easytrip.user.core.datasource.updateTag;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UpdateTagDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.updateTag.UpdateTagDatasource", f = "UpdateTagDatasource.kt", i = {}, l = {22, 30}, m = "updateTag", n = {}, s = {})
/* loaded from: classes3.dex */
public final class UpdateTagDatasource$updateTag$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateTagDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateTagDatasource$updateTag$1(UpdateTagDatasource updateTagDatasource, Continuation<? super UpdateTagDatasource$updateTag$1> continuation) {
        super(continuation);
        this.this$0 = updateTagDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.updateTag(null, null, this);
    }
}
