package com.dynatrace.agent.storage.preference;

import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: ServerConfigurationDataSourceImpl.kt */
/* loaded from: classes.dex */
final class ServerConfigurationDataSourceImpl$preloadServerConfiguration$4 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServerConfigurationDataSourceImpl$preloadServerConfiguration$4(Continuation continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector flowCollector, Throwable th, Continuation continuation) {
        ServerConfigurationDataSourceImpl$preloadServerConfiguration$4 serverConfigurationDataSourceImpl$preloadServerConfiguration$4 = new ServerConfigurationDataSourceImpl$preloadServerConfiguration$4(continuation);
        serverConfigurationDataSourceImpl$preloadServerConfiguration$4.L$0 = flowCollector;
        serverConfigurationDataSourceImpl$preloadServerConfiguration$4.L$1 = th;
        return serverConfigurationDataSourceImpl$preloadServerConfiguration$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Utility.devLog("dtxStorage", "mapping data: Configuration could not be retrieved", (Throwable) this.L$1);
            ServerConfigurationV4 default_config = ServerConfigurationV4.Companion.getDEFAULT_CONFIG();
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(default_config, this) == coroutine_suspended) {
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
