package com.dynatrace.agent.storage.db;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EventDatabaseDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class EventDatabaseDataSourceImpl$deleteAllBefore$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EventDatabaseDataSourceImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventDatabaseDataSourceImpl$deleteAllBefore$1(EventDatabaseDataSourceImpl eventDatabaseDataSourceImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = eventDatabaseDataSourceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteAllBefore(0L, 0L, this);
    }
}
