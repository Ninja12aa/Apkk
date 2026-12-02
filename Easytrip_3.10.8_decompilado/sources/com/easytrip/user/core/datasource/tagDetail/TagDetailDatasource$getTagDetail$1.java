package com.easytrip.user.core.datasource.tagDetail;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TagDetailDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.tagDetail.TagDetailDatasource", f = "TagDetailDatasource.kt", i = {}, l = {18, 25}, m = "getTagDetail", n = {}, s = {})
/* loaded from: classes3.dex */
public final class TagDetailDatasource$getTagDetail$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TagDetailDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagDetailDatasource$getTagDetail$1(TagDetailDatasource tagDetailDatasource, Continuation<? super TagDetailDatasource$getTagDetail$1> continuation) {
        super(continuation);
        this.this$0 = tagDetailDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTagDetail(null, this);
    }
}
