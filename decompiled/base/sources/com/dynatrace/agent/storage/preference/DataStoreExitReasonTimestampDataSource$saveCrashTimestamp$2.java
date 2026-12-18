package com.dynatrace.agent.storage.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import com.dynatrace.agent.storage.preference.DataStoreExitReasonTimestampDataSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DataStoreExitReasonTimestampDataSource.kt */
/* loaded from: classes.dex */
public final class DataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $timestamp;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2(long j, Continuation continuation) {
        super(2, continuation);
        this.$timestamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2 dataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2 = new DataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2(this.$timestamp, continuation);
        dataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2.L$0 = obj;
        return dataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation continuation) {
        return ((DataStoreExitReasonTimestampDataSource$saveCrashTimestamp$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((MutablePreferences) this.L$0).set(DataStoreExitReasonTimestampDataSource.Keys.INSTANCE.getLATEST_CRASH_TIMESTAMP_KEY(), Boxing.boxLong(this.$timestamp));
        return Unit.INSTANCE;
    }
}
