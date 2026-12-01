package com.grupopakar.zapateriaspakarapp.utils;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: Util.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.utils.Util", f = "Util.kt", i = {0}, l = {138}, m = "handleErrorResponse", n = {"response"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class Util$handleErrorResponse$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Util this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Util$handleErrorResponse$1(Util util, Continuation<? super Util$handleErrorResponse$1> continuation) {
        super(continuation);
        this.this$0 = util;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.handleErrorResponse(null, this);
    }
}
