package com.dynatrace.agent.storage.preference;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ServerConfigurationDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class ServerConfigurationDataSourceImpl$preloadServerConfiguration$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ServerConfigurationDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerConfigurationDataSourceImpl$preloadServerConfiguration$1(ServerConfigurationDataSourceImpl serverConfigurationDataSourceImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = serverConfigurationDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.preloadServerConfiguration(this);
    }
}
