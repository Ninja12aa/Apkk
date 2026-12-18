package com.dynatrace.agent.storage.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ServerConfigurationDataSourceImpl.kt */
/* loaded from: classes.dex */
public final class ServerConfigurationDataSourceImpl$resetServerConfiguration$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServerConfigurationDataSourceImpl$resetServerConfiguration$2(Continuation continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ServerConfigurationDataSourceImpl$resetServerConfiguration$2 serverConfigurationDataSourceImpl$resetServerConfiguration$2 = new ServerConfigurationDataSourceImpl$resetServerConfiguration$2(continuation);
        serverConfigurationDataSourceImpl$resetServerConfiguration$2.L$0 = obj;
        return serverConfigurationDataSourceImpl$resetServerConfiguration$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation continuation) {
        return ((ServerConfigurationDataSourceImpl$resetServerConfiguration$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
        ServerConfigurationDataSourceImpl.Keys keys = ServerConfigurationDataSourceImpl.Keys.INSTANCE;
        mutablePreferences.remove(keys.getREVISION());
        mutablePreferences.remove(keys.getMAX_BEACON_SIZE_KIB());
        mutablePreferences.remove(keys.getMAX_EVENT_SIZE_KIB());
        mutablePreferences.remove(keys.getCAPTURE());
        mutablePreferences.remove(keys.getUSER_INTERACTION_CAPTURE());
        mutablePreferences.remove(keys.getTRACESTATE_PREFIX());
        return Unit.INSTANCE;
    }
}
