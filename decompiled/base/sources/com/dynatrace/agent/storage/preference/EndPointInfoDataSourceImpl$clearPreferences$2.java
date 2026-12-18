package com.dynatrace.agent.storage.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import com.dynatrace.agent.storage.preference.EndPointInfoDataSourceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: EndPointInfoDataSourceImpl.kt */
/* loaded from: classes.dex */
final class EndPointInfoDataSourceImpl$clearPreferences$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EndPointInfoDataSourceImpl$clearPreferences$2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EndPointInfoDataSourceImpl$clearPreferences$2 endPointInfoDataSourceImpl$clearPreferences$2 = new EndPointInfoDataSourceImpl$clearPreferences$2(continuation);
        endPointInfoDataSourceImpl$clearPreferences$2.L$0 = obj;
        return endPointInfoDataSourceImpl$clearPreferences$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation continuation) {
        return ((EndPointInfoDataSourceImpl$clearPreferences$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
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
        mutablePreferences.remove(keys.getAPP_ID());
        mutablePreferences.remove(keys.getBEACON_URL());
        return Unit.INSTANCE;
    }
}
