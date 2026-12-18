package com.dynatrace.agent.storage.preference;

import androidx.datastore.preferences.core.MutablePreferences;
import com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: ServerConfigurationDataSourceImpl.kt */
/* loaded from: classes.dex */
final class ServerConfigurationDataSourceImpl$setServerConfiguration$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ServerConfigurationV4 $configurationV4;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerConfigurationDataSourceImpl$setServerConfiguration$2(ServerConfigurationV4 serverConfigurationV4, Continuation continuation) {
        super(2, continuation);
        this.$configurationV4 = serverConfigurationV4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(String str) {
        return str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ServerConfigurationDataSourceImpl$setServerConfiguration$2 serverConfigurationDataSourceImpl$setServerConfiguration$2 = new ServerConfigurationDataSourceImpl$setServerConfiguration$2(this.$configurationV4, continuation);
        serverConfigurationDataSourceImpl$setServerConfiguration$2.L$0 = obj;
        return serverConfigurationDataSourceImpl$setServerConfiguration$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(MutablePreferences mutablePreferences, Continuation continuation) {
        return ((ServerConfigurationDataSourceImpl$setServerConfiguration$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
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
        mutablePreferences.set(keys.getREVISION(), Boxing.boxLong(this.$configurationV4.getRevision()));
        mutablePreferences.set(keys.getMAX_BEACON_SIZE_KIB(), Boxing.boxInt(this.$configurationV4.getMaxBeaconSizeKib()));
        mutablePreferences.set(keys.getMAX_EVENT_SIZE_KIB(), Boxing.boxInt(this.$configurationV4.getMaxEventSizeKib()));
        mutablePreferences.set(keys.getCAPTURE(), Boxing.boxBoolean(this.$configurationV4.getCapture()));
        mutablePreferences.set(keys.getUSER_INTERACTION_CAPTURE(), CollectionsKt.joinToString$default(this.$configurationV4.getUserInteractionsCapture(), ",", null, null, 0, null, new Function1() { // from class: com.dynatrace.agent.storage.preference.ServerConfigurationDataSourceImpl$setServerConfiguration$2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                CharSequence invokeSuspend$lambda$0;
                invokeSuspend$lambda$0 = ServerConfigurationDataSourceImpl$setServerConfiguration$2.invokeSuspend$lambda$0((String) obj2);
                return invokeSuspend$lambda$0;
            }
        }, 30, null));
        mutablePreferences.set(keys.getTRACESTATE_PREFIX(), this.$configurationV4.getTracestateKeyPrefix());
        return Unit.INSTANCE;
    }
}
