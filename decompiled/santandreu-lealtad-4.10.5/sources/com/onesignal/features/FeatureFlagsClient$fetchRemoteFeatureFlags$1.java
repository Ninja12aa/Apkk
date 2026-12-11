package com.onesignal.features;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: FeatureFlagsClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.features.FeatureFlagsClient", f = "FeatureFlagsClient.kt", i = {}, l = {42}, m = "fetchRemoteFeatureFlags", n = {}, s = {})
/* loaded from: classes4.dex */
final class FeatureFlagsClient$fetchRemoteFeatureFlags$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FeatureFlagsClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeatureFlagsClient$fetchRemoteFeatureFlags$1(FeatureFlagsClient featureFlagsClient, Continuation<? super FeatureFlagsClient$fetchRemoteFeatureFlags$1> continuation) {
        super(continuation);
        this.this$0 = featureFlagsClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.fetchRemoteFeatureFlags(null, null, null, this);
    }
}
