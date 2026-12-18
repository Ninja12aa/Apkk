package com.dynatrace.agent.storage.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import com.dynatrace.agent.storage.db.EndPointInfo;
import com.dynatrace.agent.storage.preference.EndPointInfoDataSourceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: EndPointInfoDataSourceImpl.kt */
/* loaded from: classes.dex */
final class EndPointInfoDataSourceImpl$setEndPointInfo$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ EndPointInfo $endPointInfo;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndPointInfoDataSourceImpl$setEndPointInfo$2(EndPointInfo endPointInfo, Continuation continuation) {
        super(2, continuation);
        this.$endPointInfo = endPointInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EndPointInfoDataSourceImpl$setEndPointInfo$2 endPointInfoDataSourceImpl$setEndPointInfo$2 = new EndPointInfoDataSourceImpl$setEndPointInfo$2(this.$endPointInfo, continuation);
        endPointInfoDataSourceImpl$setEndPointInfo$2.L$0 = obj;
        return endPointInfoDataSourceImpl$setEndPointInfo$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation continuation) {
        return ((EndPointInfoDataSourceImpl$setEndPointInfo$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        EndPointInfoDataSourceImpl.Keys keys = EndPointInfoDataSourceImpl.Keys.INSTANCE;
        mutablePreferences.set(keys.getAPP_ID(), this.$endPointInfo.getApplicationId());
        mutablePreferences.set(keys.getBEACON_URL(), this.$endPointInfo.getUrl());
        return Unit.INSTANCE;
    }
}
