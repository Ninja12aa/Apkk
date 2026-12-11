package com.onesignal.core.internal.backend.impl;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FeatureFlagsBackendService.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter", f = "FeatureFlagsBackendService.kt", i = {}, l = {90}, m = "get", n = {}, s = {})
/* loaded from: classes4.dex */
final class FeatureFlagsHttpAdapter$get$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureFlagsHttpAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeatureFlagsHttpAdapter$get$1(FeatureFlagsHttpAdapter featureFlagsHttpAdapter, Continuation<? super FeatureFlagsHttpAdapter$get$1> continuation) {
        super(continuation);
        this.this$0 = featureFlagsHttpAdapter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.get(null, this);
    }
}
