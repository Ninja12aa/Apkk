package com.easytrip.user.core.datasource.gettokengoogle;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetTokenGoogleDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.gettokengoogle.GetTokenGoogleDatasource", f = "GetTokenGoogleDatasource.kt", i = {}, l = {16, 22}, m = "getTokenGoogle", n = {}, s = {})
/* loaded from: classes3.dex */
public final class GetTokenGoogleDatasource$getTokenGoogle$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetTokenGoogleDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenGoogleDatasource$getTokenGoogle$1(GetTokenGoogleDatasource getTokenGoogleDatasource, Continuation<? super GetTokenGoogleDatasource$getTokenGoogle$1> continuation) {
        super(continuation);
        this.this$0 = getTokenGoogleDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getTokenGoogle(null, this);
    }
}
