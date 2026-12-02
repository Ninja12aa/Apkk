package com.easytrip.user.core.datasource.tags;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TagsDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.tags.TagsDatasource", f = "TagsDatasource.kt", i = {}, l = {18, 26}, m = "getTags", n = {}, s = {})
/* loaded from: classes3.dex */
public final class TagsDatasource$getTags$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TagsDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagsDatasource$getTags$1(TagsDatasource tagsDatasource, Continuation<? super TagsDatasource$getTags$1> continuation) {
        super(continuation);
        this.this$0 = tagsDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTags(null, null, this);
    }
}
