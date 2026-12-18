package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.CommunicationState;
import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.communication.api.ServerDataUpdate;
import com.dynatrace.agent.communication.preprocessing.DispatchableDataProvider;
import com.dynatrace.android.agent.util.Utility;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CommunicationManagerImpl.kt */
/* loaded from: classes.dex */
public final class CommunicationManagerImpl$scheduleNextCommunicationAttempt$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ CommunicationContext $communicationContext;
    int label;
    final /* synthetic */ CommunicationManagerImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunicationManagerImpl$scheduleNextCommunicationAttempt$2(CommunicationManagerImpl communicationManagerImpl, CommunicationContext communicationContext, Continuation continuation) {
        super(2, continuation);
        this.this$0 = communicationManagerImpl;
        this.$communicationContext = communicationContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CommunicationManagerImpl$scheduleNextCommunicationAttempt$2(this.this$0, this.$communicationContext, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((CommunicationManagerImpl$scheduleNextCommunicationAttempt$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommunicationManagerImpl.kt */
    /* renamed from: com.dynatrace.agent.communication.CommunicationManagerImpl$scheduleNextCommunicationAttempt$2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1 {
        final /* synthetic */ CommunicationContext $communicationContext;
        Object L$0;
        int label;
        final /* synthetic */ CommunicationManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CommunicationContext communicationContext, CommunicationManagerImpl communicationManagerImpl, Continuation continuation) {
            super(1, continuation);
            this.$communicationContext = communicationContext;
            this.this$0 = communicationManagerImpl;
        }

        public final Continuation create(Continuation continuation) {
            return new AnonymousClass1(this.$communicationContext, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x0070, code lost:
        
            if (r15 == r0) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0064, code lost:
        
            if (r15.sanitizeDataSource(r14) == r0) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r15 == r0) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00b3, code lost:
        
            if (r15 == r0) goto L61;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00e4  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00c3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CommunicationContext communicationContext;
            DispatchableDataProvider dispatchableDataProvider;
            ServerDataUpdate serverData;
            ServerDataMaintainer serverDataMaintainer;
            ServerDataUpdate serverData2;
            CommunicationContext communicationContext2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ServerDataMaintainer serverDataMaintainer2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CommunicationState commState = this.$communicationContext.getCommState();
                if ((commState instanceof CommunicationState.ConfigAwaiting) || (commState instanceof CommunicationState.Inactive) || Intrinsics.areEqual(commState, CommunicationState.Offline.INSTANCE)) {
                    CommunicationManagerImpl communicationManagerImpl = this.this$0;
                    this.label = 1;
                    obj = communicationManagerImpl.obtainConfiguration(this);
                } else if (commState instanceof CommunicationState.Waiting) {
                    dispatchableDataProvider = this.this$0.dispatchableDataProvider;
                    this.label = 2;
                } else if (commState instanceof CommunicationState.PendingData) {
                    CommunicationManagerImpl communicationManagerImpl2 = this.this$0;
                    this.label = 4;
                    obj = communicationManagerImpl2.dispatchData(this);
                } else {
                    if (!(commState instanceof CommunicationState.Off)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    communicationContext = new CommunicationContext(Duration.Companion.m492getZEROUwyO8pc(), CommunicationState.Off.INSTANCE, new ServerDataUpdate(AgentState.Disabled.INSTANCE, null, null), null);
                    serverData = communicationContext.getServerData();
                    if ((serverData == null ? serverData.getConfig() : null) != null) {
                    }
                    serverDataMaintainer = this.this$0.serverDataMaintainer;
                    if (serverDataMaintainer != null) {
                    }
                    serverData2 = communicationContext.getServerData();
                    this.L$0 = communicationContext;
                    this.label = 5;
                    if (serverDataMaintainer2.updateServerData$com_dynatrace_agent_release(serverData2, this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                communicationContext = (CommunicationContext) obj;
                serverData = communicationContext.getServerData();
                if ((serverData == null ? serverData.getConfig() : null) != null) {
                }
                serverDataMaintainer = this.this$0.serverDataMaintainer;
                if (serverDataMaintainer != null) {
                }
                serverData2 = communicationContext.getServerData();
                this.L$0 = communicationContext;
                this.label = 5;
                if (serverDataMaintainer2.updateServerData$com_dynatrace_agent_release(serverData2, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 2) {
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    communicationContext = (CommunicationContext) obj;
                    serverData = communicationContext.getServerData();
                    if ((serverData == null ? serverData.getConfig() : null) != null) {
                        Utility.devLog("dtxCommunication", "resetting server Id");
                        this.this$0.setServerId(null);
                    }
                    serverDataMaintainer = this.this$0.serverDataMaintainer;
                    if (serverDataMaintainer != null) {
                    }
                    serverData2 = communicationContext.getServerData();
                    this.L$0 = communicationContext;
                    this.label = 5;
                    if (serverDataMaintainer2.updateServerData$com_dynatrace_agent_release(serverData2, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    communicationContext2 = (CommunicationContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.this$0.scheduleNextCommunicationAttempt$com_dynatrace_agent_release(communicationContext2);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                communicationContext = (CommunicationContext) obj;
                serverData = communicationContext.getServerData();
                if ((serverData == null ? serverData.getConfig() : null) != null && communicationContext.getServerData().getConfigV3() == null) {
                    Utility.devLog("dtxCommunication", "resetting server Id");
                    this.this$0.setServerId(null);
                }
                serverDataMaintainer = this.this$0.serverDataMaintainer;
                if (serverDataMaintainer != null) {
                    Intrinsics.throwUninitializedPropertyAccessException("serverDataMaintainer");
                } else {
                    serverDataMaintainer2 = serverDataMaintainer;
                }
                serverData2 = communicationContext.getServerData();
                this.L$0 = communicationContext;
                this.label = 5;
                if (serverDataMaintainer2.updateServerData$com_dynatrace_agent_release(serverData2, this) != coroutine_suspended) {
                    communicationContext2 = communicationContext;
                    this.this$0.scheduleNextCommunicationAttempt$com_dynatrace_agent_release(communicationContext2);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            CommunicationManagerImpl communicationManagerImpl3 = this.this$0;
            this.label = 3;
            obj = communicationManagerImpl3.dispatchData(this);
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RequestScheduler requestScheduler;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            requestScheduler = this.this$0.dispatchScheduler;
            long m165getWaitingTimeUwyO8pc = this.$communicationContext.m165getWaitingTimeUwyO8pc();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$communicationContext, this.this$0, null);
            this.label = 1;
            if (requestScheduler.m166scheduleKLykuaI(m165getWaitingTimeUwyO8pc, anonymousClass1, this) == coroutine_suspended) {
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
