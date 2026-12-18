package com.dynatrace.agent.communication;

import com.dynatrace.agent.communication.api.AgentState;
import com.dynatrace.agent.communication.api.ServerDataListener;
import com.dynatrace.agent.communication.api.ServerDataUpdate;
import com.dynatrace.agent.storage.preference.ServerConfigurationV4;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.util.Utility;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: ServerDataMaintainer.kt */
/* loaded from: classes.dex */
public final class ServerDataMaintainer {
    private ServerConfigurationV4 configuration;
    private ServerConfiguration configurationV3;
    private final AtomicBoolean initialState;
    private final Mutex mutex;
    private AgentState state;
    private final ServerDataListener updateListener;

    public ServerDataMaintainer(LocalServerData initialServerData, ServerDataListener updateListener) {
        Intrinsics.checkNotNullParameter(initialServerData, "initialServerData");
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        this.updateListener = updateListener;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.initialState = new AtomicBoolean(true);
        this.state = initialServerData.getState();
        this.configuration = initialServerData.getConfig();
        this.configurationV3 = initialServerData.getConfigV3();
    }

    public final LocalServerData localServerData$com_dynatrace_agent_release() {
        return new LocalServerData(this.state, this.configuration, this.configurationV3);
    }

    public final Object updateV3Config$com_dynatrace_agent_release(ServerConfiguration serverConfiguration, Continuation continuation) {
        Object updateInternalV3Config = updateInternalV3Config(serverConfiguration, false, continuation);
        return updateInternalV3Config == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? updateInternalV3Config : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00cc, code lost:
    
        if (r9.updateInternalV3Config(r10, true, r0) != r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ce, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (r11.onConfigurationUpdate(r2, r5, r0) == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateServerData$com_dynatrace_agent_release(ServerDataUpdate serverDataUpdate, Continuation continuation) {
        ServerDataMaintainer$updateServerData$1 serverDataMaintainer$updateServerData$1;
        int i;
        if (continuation instanceof ServerDataMaintainer$updateServerData$1) {
            serverDataMaintainer$updateServerData$1 = (ServerDataMaintainer$updateServerData$1) continuation;
            int i2 = serverDataMaintainer$updateServerData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                serverDataMaintainer$updateServerData$1.label = i2 - Integer.MIN_VALUE;
                Object obj = serverDataMaintainer$updateServerData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = serverDataMaintainer$updateServerData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (serverDataUpdate == null) {
                        return Unit.INSTANCE;
                    }
                    boolean z = false;
                    if (this.initialState.compareAndSet(true, false) || !Intrinsics.areEqual(serverDataUpdate.getState(), this.state)) {
                        this.state = serverDataUpdate.getState();
                        z = true;
                    }
                    if (serverDataUpdate.getConfig() != null && serverDataUpdate.getConfig().getRevision() > this.configuration.getRevision()) {
                        this.configuration = serverDataUpdate.getConfig();
                        z = true;
                    }
                    if (z) {
                        Utility.devLog("dtxCommunication", "updated server configuration; state: " + this.state + ", config: " + this.configuration);
                        ServerDataListener serverDataListener = this.updateListener;
                        AgentState agentState = this.state;
                        ServerConfigurationV4 serverConfigurationV4 = this.configuration;
                        serverDataMaintainer$updateServerData$1.L$0 = this;
                        serverDataMaintainer$updateServerData$1.L$1 = serverDataUpdate;
                        serverDataMaintainer$updateServerData$1.label = 1;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    serverDataUpdate = (ServerDataUpdate) serverDataMaintainer$updateServerData$1.L$1;
                    this = (ServerDataMaintainer) serverDataMaintainer$updateServerData$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                ServerConfiguration configV3 = serverDataUpdate.getConfigV3();
                serverDataMaintainer$updateServerData$1.L$0 = null;
                serverDataMaintainer$updateServerData$1.L$1 = null;
                serverDataMaintainer$updateServerData$1.label = 2;
            }
        }
        serverDataMaintainer$updateServerData$1 = new ServerDataMaintainer$updateServerData$1(this, continuation);
        Object obj2 = serverDataMaintainer$updateServerData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = serverDataMaintainer$updateServerData$1.label;
        if (i != 0) {
        }
        ServerConfiguration configV32 = serverDataUpdate.getConfigV3();
        serverDataMaintainer$updateServerData$1.L$0 = null;
        serverDataMaintainer$updateServerData$1.L$1 = null;
        serverDataMaintainer$updateServerData$1.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c6, code lost:
    
        if (r13.onConfigurationV3Update(r12, r0) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c8, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006a, code lost:
    
        if (r2.lock(null, r0) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073 A[Catch: all -> 0x0079, TRY_ENTER, TryCatch #0 {all -> 0x0079, blocks: (B:18:0x006d, B:21:0x0073, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:37:0x007b), top: B:17:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:18:0x006d, B:21:0x0073, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:37:0x007b), top: B:17:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:18:0x006d, B:21:0x0073, B:23:0x0089, B:25:0x008f, B:26:0x0093, B:37:0x007b), top: B:17:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateInternalV3Config(ServerConfiguration serverConfiguration, boolean z, Continuation continuation) {
        ServerDataMaintainer$updateInternalV3Config$1 serverDataMaintainer$updateInternalV3Config$1;
        int i;
        Ref$BooleanRef ref$BooleanRef;
        Mutex mutex;
        ServerConfiguration serverConfiguration2;
        try {
            if (continuation instanceof ServerDataMaintainer$updateInternalV3Config$1) {
                serverDataMaintainer$updateInternalV3Config$1 = (ServerDataMaintainer$updateInternalV3Config$1) continuation;
                int i2 = serverDataMaintainer$updateInternalV3Config$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    serverDataMaintainer$updateInternalV3Config$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = serverDataMaintainer$updateInternalV3Config$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = serverDataMaintainer$updateInternalV3Config$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        ref$BooleanRef = new Ref$BooleanRef();
                        mutex = this.mutex;
                        serverDataMaintainer$updateInternalV3Config$1.L$0 = this;
                        serverDataMaintainer$updateInternalV3Config$1.L$1 = serverConfiguration;
                        serverDataMaintainer$updateInternalV3Config$1.L$2 = ref$BooleanRef;
                        serverDataMaintainer$updateInternalV3Config$1.L$3 = mutex;
                        serverDataMaintainer$updateInternalV3Config$1.Z$0 = z;
                        serverDataMaintainer$updateInternalV3Config$1.label = 1;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        z = serverDataMaintainer$updateInternalV3Config$1.Z$0;
                        Mutex mutex2 = (Mutex) serverDataMaintainer$updateInternalV3Config$1.L$3;
                        Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) serverDataMaintainer$updateInternalV3Config$1.L$2;
                        ServerConfiguration serverConfiguration3 = (ServerConfiguration) serverDataMaintainer$updateInternalV3Config$1.L$1;
                        ServerDataMaintainer serverDataMaintainer = (ServerDataMaintainer) serverDataMaintainer$updateInternalV3Config$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        ref$BooleanRef = ref$BooleanRef2;
                        serverConfiguration = serverConfiguration3;
                        mutex = mutex2;
                        this = serverDataMaintainer;
                    }
                    serverConfiguration2 = this.configurationV3;
                    if (serverConfiguration != null) {
                        Utility.devLog("dtxCommunication", "updated configuration v3 is null, ignoring update");
                    } else if (serverConfiguration.getTimestamp() >= serverConfiguration2.getTimestamp()) {
                        if (!Intrinsics.areEqual(serverConfiguration2, serverConfiguration)) {
                            this.configurationV3 = serverConfiguration;
                            ref$BooleanRef.element = true;
                        }
                        Unit unit = Unit.INSTANCE;
                        mutex.unlock(null);
                        if (z || !ref$BooleanRef.element) {
                            return Unit.INSTANCE;
                        }
                        Utility.devLog("dtxCommunication", "updated server configuration v3; config: " + this.configurationV3);
                        ServerDataListener serverDataListener = this.updateListener;
                        ServerConfiguration serverConfiguration4 = this.configurationV3;
                        serverDataMaintainer$updateInternalV3Config$1.L$0 = null;
                        serverDataMaintainer$updateInternalV3Config$1.L$1 = null;
                        serverDataMaintainer$updateInternalV3Config$1.L$2 = null;
                        serverDataMaintainer$updateInternalV3Config$1.L$3 = null;
                        serverDataMaintainer$updateInternalV3Config$1.label = 2;
                    }
                    serverConfiguration = serverConfiguration2;
                    if (!Intrinsics.areEqual(serverConfiguration2, serverConfiguration)) {
                    }
                    Unit unit2 = Unit.INSTANCE;
                    mutex.unlock(null);
                    if (z) {
                    }
                    return Unit.INSTANCE;
                }
            }
            serverConfiguration2 = this.configurationV3;
            if (serverConfiguration != null) {
            }
            serverConfiguration = serverConfiguration2;
            if (!Intrinsics.areEqual(serverConfiguration2, serverConfiguration)) {
            }
            Unit unit22 = Unit.INSTANCE;
            mutex.unlock(null);
            if (z) {
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
        serverDataMaintainer$updateInternalV3Config$1 = new ServerDataMaintainer$updateInternalV3Config$1(this, continuation);
        Object obj2 = serverDataMaintainer$updateInternalV3Config$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = serverDataMaintainer$updateInternalV3Config$1.label;
        if (i != 0) {
        }
    }
}
