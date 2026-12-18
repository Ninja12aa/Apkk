package com.dynatrace.agent.storage.preference;

import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DataStoreExitReasonTimestampDataSource.kt */
/* loaded from: classes.dex */
public final class DataStoreExitReasonTimestampDataSource$getCrashTimestamp$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataStoreExitReasonTimestampDataSource$getCrashTimestamp$2(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector flowCollector, Throwable th, Continuation continuation) {
        DataStoreExitReasonTimestampDataSource$getCrashTimestamp$2 dataStoreExitReasonTimestampDataSource$getCrashTimestamp$2 = new DataStoreExitReasonTimestampDataSource$getCrashTimestamp$2(continuation);
        dataStoreExitReasonTimestampDataSource$getCrashTimestamp$2.L$0 = flowCollector;
        dataStoreExitReasonTimestampDataSource$getCrashTimestamp$2.L$1 = th;
        return dataStoreExitReasonTimestampDataSource$getCrashTimestamp$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Utility.devLog("dtxStorage", "reading data: anr timestamp could not be retrieved", (Throwable) this.L$1);
            Preferences createEmpty = PreferencesFactory.createEmpty();
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(createEmpty, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
