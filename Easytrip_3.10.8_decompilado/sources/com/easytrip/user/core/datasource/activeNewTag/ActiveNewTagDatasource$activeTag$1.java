package com.easytrip.user.core.datasource.activeNewTag;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActiveNewTagDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.activeNewTag.ActiveNewTagDatasource", f = "ActiveNewTagDatasource.kt", i = {}, l = {21, 28}, m = "activeTag", n = {}, s = {})
/* loaded from: classes3.dex */
public final class ActiveNewTagDatasource$activeTag$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ActiveNewTagDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActiveNewTagDatasource$activeTag$1(ActiveNewTagDatasource activeNewTagDatasource, Continuation<? super ActiveNewTagDatasource$activeTag$1> continuation) {
        super(continuation);
        this.this$0 = activeNewTagDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.activeTag(null, this);
    }
}
