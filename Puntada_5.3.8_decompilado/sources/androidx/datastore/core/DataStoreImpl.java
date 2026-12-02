package androidx.datastore.core;

import androidx.datastore.core.Message;
import androidx.datastore.core.UpdatingDataContextElement;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.SharingStartedKt;

/* loaded from: classes.dex */
public final class DataStoreImpl implements DataStore {
    public static final Companion Companion = new Companion(null);
    private final Lazy coordinator$delegate;
    private final CorruptionHandler corruptionHandler;
    private final Flow data;
    private final DataStoreInMemoryCache inMemoryCache;
    private final Flow internalDataFlow;
    private final InitDataStore readAndInit;
    private final CoroutineScope scope;
    private final Storage storage;
    private final Lazy storageConnectionDelegate;
    private final SharedFlow updateCollection;
    private final SimpleActor writeActor;

    public DataStoreImpl(Storage storage, List initTasksList, CorruptionHandler corruptionHandler, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.storage = storage;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        Flow flow = FlowKt.flow(new DataStoreImpl$updateCollection$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        Duration.Companion companion2 = Duration.Companion;
        this.updateCollection = FlowKt.shareIn(flow, scope, SharingStartedKt.m581WhileSubscribed5qebJ5I(companion, companion2.m554getZEROUwyO8pc(), companion2.m554getZEROUwyO8pc()), 0);
        this.internalDataFlow = FlowKt.flow(new DataStoreImpl$internalDataFlow$1(this, null));
        this.data = FlowKt.channelFlow(new DataStoreImpl$data$1(this, null));
        this.inMemoryCache = new DataStoreInMemoryCache();
        this.readAndInit = new InitDataStore(this, initTasksList);
        this.storageConnectionDelegate = LazyKt.lazy(new Function0() { // from class: androidx.datastore.core.DataStoreImpl$storageConnectionDelegate$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final StorageConnection invoke() {
                Storage storage2;
                storage2 = DataStoreImpl.this.storage;
                return storage2.createConnection();
            }
        });
        this.coordinator$delegate = LazyKt.lazy(new Function0() { // from class: androidx.datastore.core.DataStoreImpl$coordinator$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final InterProcessCoordinator invoke() {
                return DataStoreImpl.this.getStorageConnection$datastore_core_release().getCoordinator();
            }
        });
        this.writeActor = new SimpleActor(scope, new Function1() { // from class: androidx.datastore.core.DataStoreImpl$writeActor$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable th) {
                Lazy lazy;
                if (th != null) {
                    DataStoreImpl.this.inMemoryCache.tryUpdate(new Final(th));
                }
                lazy = DataStoreImpl.this.storageConnectionDelegate;
                if (lazy.isInitialized()) {
                    DataStoreImpl.this.getStorageConnection$datastore_core_release().close();
                }
            }
        }, new Function2() { // from class: androidx.datastore.core.DataStoreImpl$writeActor$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Message.Update) obj, (Throwable) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(Message.Update msg, Throwable th) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                CompletableDeferred ack = msg.getAck();
                if (th == null) {
                    th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                ack.completeExceptionally(th);
            }
        }, new DataStoreImpl$writeActor$3(this, null));
    }

    @Override // androidx.datastore.core.DataStore
    public Flow getData() {
        return this.data;
    }

    @Override // androidx.datastore.core.DataStore
    public Object updateData(Function2 function2, Continuation continuation) {
        UpdatingDataContextElement updatingDataContextElement = (UpdatingDataContextElement) continuation.getContext().get(UpdatingDataContextElement.Companion.Key.INSTANCE);
        if (updatingDataContextElement != null) {
            updatingDataContextElement.checkNotUpdating(this);
        }
        return BuildersKt.withContext(new UpdatingDataContextElement(updatingDataContextElement, this), new DataStoreImpl$updateData$2(this, function2, null), continuation);
    }

    public final StorageConnection getStorageConnection$datastore_core_release() {
        return (StorageConnection) this.storageConnectionDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterProcessCoordinator getCoordinator() {
        return (InterProcessCoordinator) this.coordinator$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readState(boolean z, Continuation continuation) {
        return BuildersKt.withContext(this.scope.getCoroutineContext(), new DataStoreImpl$readState$2(this, z, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(10:5|6|7|(5:(1:(1:(1:12)(2:19|20))(3:21|22|23))(1:28)|13|14|15|16)(4:29|30|31|(6:33|(1:35)|26|14|15|16)(3:36|(1:38)(1:54)|(2:40|(2:42|(1:44)(1:45))(2:46|47))(2:48|(2:50|51)(2:52|53))))|24|(1:27)|26|14|15|16))|59|6|7|(0)(0)|24|(0)|26|14|15|16|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0034, code lost:
    
        r10 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r9v21, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r9v28, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleUpdate(Message.Update update, Continuation continuation) {
        DataStoreImpl$handleUpdate$1 dataStoreImpl$handleUpdate$1;
        Object coroutine_suspended;
        int i;
        Object m419constructorimpl;
        ?? r9;
        CompletableDeferred ack;
        State currentState;
        DataStoreImpl dataStoreImpl;
        Object transformAndWrite;
        Message.Update update2;
        Message.Update update3;
        if (continuation instanceof DataStoreImpl$handleUpdate$1) {
            dataStoreImpl$handleUpdate$1 = (DataStoreImpl$handleUpdate$1) continuation;
            int i2 = dataStoreImpl$handleUpdate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$handleUpdate$1.label = i2 - Integer.MIN_VALUE;
                Object obj = dataStoreImpl$handleUpdate$1.result;
                coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = dataStoreImpl$handleUpdate$1.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ack = update.getAck();
                    try {
                        Result.Companion companion = Result.Companion;
                        currentState = this.inMemoryCache.getCurrentState();
                    } catch (Throwable th) {
                        th = th;
                        update = ack;
                        Result.Companion companion2 = Result.Companion;
                        m419constructorimpl = Result.m419constructorimpl(ResultKt.createFailure(th));
                        r9 = update;
                        CompletableDeferredKt.completeWith(r9, m419constructorimpl);
                        return Unit.INSTANCE;
                    }
                    if (currentState instanceof Data) {
                        Function2 transform = update.getTransform();
                        CoroutineContext callerContext = update.getCallerContext();
                        dataStoreImpl$handleUpdate$1.L$0 = ack;
                        dataStoreImpl$handleUpdate$1.label = 1;
                        transformAndWrite = transformAndWrite(transform, callerContext, dataStoreImpl$handleUpdate$1);
                        if (transformAndWrite == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Message.Update update4 = ack;
                        obj = transformAndWrite;
                        update = update4;
                        m419constructorimpl = Result.m419constructorimpl(obj);
                        r9 = update;
                        CompletableDeferredKt.completeWith(r9, m419constructorimpl);
                        return Unit.INSTANCE;
                    }
                    if (!(currentState instanceof ReadException)) {
                        z = currentState instanceof UnInitialized;
                    }
                    if (z) {
                        if (currentState == update.getLastState()) {
                            dataStoreImpl$handleUpdate$1.L$0 = update;
                            dataStoreImpl$handleUpdate$1.L$1 = this;
                            dataStoreImpl$handleUpdate$1.L$2 = ack;
                            dataStoreImpl$handleUpdate$1.label = 2;
                            if (readAndInitOrPropagateAndThrowFailure(dataStoreImpl$handleUpdate$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            dataStoreImpl = this;
                            update2 = update;
                        } else {
                            Intrinsics.checkNotNull(currentState, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$0>");
                            throw ((ReadException) currentState).getReadException();
                        }
                    } else {
                        if (currentState instanceof Final) {
                            throw ((Final) currentState).getFinalException();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (i == 1) {
                        update3 = (CompletableDeferred) dataStoreImpl$handleUpdate$1.L$0;
                    } else if (i == 2) {
                        CompletableDeferred completableDeferred = (CompletableDeferred) dataStoreImpl$handleUpdate$1.L$2;
                        dataStoreImpl = (DataStoreImpl) dataStoreImpl$handleUpdate$1.L$1;
                        Message.Update update5 = (Message.Update) dataStoreImpl$handleUpdate$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        ack = completableDeferred;
                        update2 = update5;
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        update3 = (CompletableDeferred) dataStoreImpl$handleUpdate$1.L$0;
                    }
                    ResultKt.throwOnFailure(obj);
                    update = update3;
                    m419constructorimpl = Result.m419constructorimpl(obj);
                    r9 = update;
                    CompletableDeferredKt.completeWith(r9, m419constructorimpl);
                    return Unit.INSTANCE;
                }
                Function2 transform2 = update2.getTransform();
                CoroutineContext callerContext2 = update2.getCallerContext();
                dataStoreImpl$handleUpdate$1.L$0 = ack;
                dataStoreImpl$handleUpdate$1.L$1 = null;
                dataStoreImpl$handleUpdate$1.L$2 = null;
                dataStoreImpl$handleUpdate$1.label = 3;
                transformAndWrite = dataStoreImpl.transformAndWrite(transform2, callerContext2, dataStoreImpl$handleUpdate$1);
                if (transformAndWrite == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Message.Update update42 = ack;
                obj = transformAndWrite;
                update = update42;
                m419constructorimpl = Result.m419constructorimpl(obj);
                r9 = update;
                CompletableDeferredKt.completeWith(r9, m419constructorimpl);
                return Unit.INSTANCE;
            }
        }
        dataStoreImpl$handleUpdate$1 = new DataStoreImpl$handleUpdate$1(this, continuation);
        Object obj2 = dataStoreImpl$handleUpdate$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dataStoreImpl$handleUpdate$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
        Function2 transform22 = update2.getTransform();
        CoroutineContext callerContext22 = update2.getCallerContext();
        dataStoreImpl$handleUpdate$1.L$0 = ack;
        dataStoreImpl$handleUpdate$1.L$1 = null;
        dataStoreImpl$handleUpdate$1.L$2 = null;
        dataStoreImpl$handleUpdate$1.label = 3;
        transformAndWrite = dataStoreImpl.transformAndWrite(transform22, callerContext22, dataStoreImpl$handleUpdate$1);
        if (transformAndWrite == coroutine_suspended) {
        }
        Message.Update update422 = ack;
        obj2 = transformAndWrite;
        update = update422;
        m419constructorimpl = Result.m419constructorimpl(obj2);
        r9 = update;
        CompletableDeferredKt.completeWith(r9, m419constructorimpl);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInitOrPropagateAndThrowFailure(Continuation continuation) {
        DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1;
        Object coroutine_suspended;
        int i;
        DataStoreImpl dataStoreImpl;
        int intValue;
        int i2;
        Throwable th;
        DataStoreImpl dataStoreImpl2;
        InitDataStore initDataStore;
        try {
            if (continuation instanceof DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) {
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 = (DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) continuation;
                int i3 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.label;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.label = i3 - Integer.MIN_VALUE;
                    Object obj = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.result;
                    coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        InterProcessCoordinator coordinator = getCoordinator();
                        dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.L$0 = this;
                        dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.label = 1;
                        obj = coordinator.getVersion(dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dataStoreImpl = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i2 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.I$0;
                            dataStoreImpl2 = (DataStoreImpl) dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            } catch (Throwable th2) {
                                th = th2;
                                dataStoreImpl2.inMemoryCache.tryUpdate(new ReadException(th, i2));
                                throw th;
                            }
                        }
                        dataStoreImpl = (DataStoreImpl) dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    initDataStore = dataStoreImpl.readAndInit;
                    dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.L$0 = dataStoreImpl;
                    dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.I$0 = intValue;
                    dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.label = 2;
                    if (initDataStore.runIfNeeded(dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
            }
            initDataStore = dataStoreImpl.readAndInit;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.L$0 = dataStoreImpl;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.I$0 = intValue;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.label = 2;
            if (initDataStore.runIfNeeded(dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1) == coroutine_suspended) {
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            i2 = intValue;
            th = th3;
            dataStoreImpl2 = dataStoreImpl;
            dataStoreImpl2.inMemoryCache.tryUpdate(new ReadException(th, i2));
            throw th;
        }
        dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1 = new DataStoreImpl$readAndInitOrPropagateAndThrowFailure$1(this, continuation);
        Object obj2 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.result;
        coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$1.label;
        if (i != 0) {
        }
        intValue = ((Number) obj2).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readDataAndUpdateCache(boolean z, Continuation continuation) {
        DataStoreImpl$readDataAndUpdateCache$1 dataStoreImpl$readDataAndUpdateCache$1;
        int i;
        State state;
        Object obj;
        boolean z2;
        DataStoreImpl dataStoreImpl;
        boolean z3;
        Pair pair;
        if (continuation instanceof DataStoreImpl$readDataAndUpdateCache$1) {
            dataStoreImpl$readDataAndUpdateCache$1 = (DataStoreImpl$readDataAndUpdateCache$1) continuation;
            int i2 = dataStoreImpl$readDataAndUpdateCache$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataAndUpdateCache$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = dataStoreImpl$readDataAndUpdateCache$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = dataStoreImpl$readDataAndUpdateCache$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    State currentState = this.inMemoryCache.getCurrentState();
                    if (currentState instanceof UnInitialized) {
                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    }
                    InterProcessCoordinator coordinator = getCoordinator();
                    dataStoreImpl$readDataAndUpdateCache$1.L$0 = this;
                    dataStoreImpl$readDataAndUpdateCache$1.L$1 = currentState;
                    dataStoreImpl$readDataAndUpdateCache$1.Z$0 = z;
                    dataStoreImpl$readDataAndUpdateCache$1.label = 1;
                    Object version = coordinator.getVersion(dataStoreImpl$readDataAndUpdateCache$1);
                    if (version == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    state = currentState;
                    obj = version;
                    z2 = z;
                    dataStoreImpl = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            dataStoreImpl = (DataStoreImpl) dataStoreImpl$readDataAndUpdateCache$1.L$0;
                            ResultKt.throwOnFailure(obj2);
                            pair = (Pair) obj2;
                            State state2 = (State) pair.component1();
                            if (((Boolean) pair.component2()).booleanValue()) {
                            }
                            return state2;
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        dataStoreImpl = (DataStoreImpl) dataStoreImpl$readDataAndUpdateCache$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        pair = (Pair) obj2;
                        State state22 = (State) pair.component1();
                        if (((Boolean) pair.component2()).booleanValue()) {
                            dataStoreImpl.inMemoryCache.tryUpdate(state22);
                        }
                        return state22;
                    }
                    boolean z4 = dataStoreImpl$readDataAndUpdateCache$1.Z$0;
                    State state3 = (State) dataStoreImpl$readDataAndUpdateCache$1.L$1;
                    DataStoreImpl dataStoreImpl2 = (DataStoreImpl) dataStoreImpl$readDataAndUpdateCache$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                    z2 = z4;
                    dataStoreImpl = dataStoreImpl2;
                    state = state3;
                    obj = obj2;
                }
                int intValue = ((Number) obj).intValue();
                z3 = state instanceof Data;
                int version2 = !z3 ? state.getVersion() : -1;
                if (!z3 && intValue == version2) {
                    return state;
                }
                if (!z2) {
                    InterProcessCoordinator coordinator2 = dataStoreImpl.getCoordinator();
                    DataStoreImpl$readDataAndUpdateCache$3 dataStoreImpl$readDataAndUpdateCache$3 = new DataStoreImpl$readDataAndUpdateCache$3(dataStoreImpl, null);
                    dataStoreImpl$readDataAndUpdateCache$1.L$0 = dataStoreImpl;
                    dataStoreImpl$readDataAndUpdateCache$1.L$1 = null;
                    dataStoreImpl$readDataAndUpdateCache$1.label = 2;
                    obj2 = coordinator2.lock(dataStoreImpl$readDataAndUpdateCache$3, dataStoreImpl$readDataAndUpdateCache$1);
                    if (obj2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    pair = (Pair) obj2;
                    State state222 = (State) pair.component1();
                    if (((Boolean) pair.component2()).booleanValue()) {
                    }
                    return state222;
                }
                InterProcessCoordinator coordinator3 = dataStoreImpl.getCoordinator();
                DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(dataStoreImpl, version2, null);
                dataStoreImpl$readDataAndUpdateCache$1.L$0 = dataStoreImpl;
                dataStoreImpl$readDataAndUpdateCache$1.L$1 = null;
                dataStoreImpl$readDataAndUpdateCache$1.label = 3;
                obj2 = coordinator3.tryLock(dataStoreImpl$readDataAndUpdateCache$4, dataStoreImpl$readDataAndUpdateCache$1);
                if (obj2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair = (Pair) obj2;
                State state2222 = (State) pair.component1();
                if (((Boolean) pair.component2()).booleanValue()) {
                }
                return state2222;
            }
        }
        dataStoreImpl$readDataAndUpdateCache$1 = new DataStoreImpl$readDataAndUpdateCache$1(this, continuation);
        Object obj22 = dataStoreImpl$readDataAndUpdateCache$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dataStoreImpl$readDataAndUpdateCache$1.label;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj).intValue();
        z3 = state instanceof Data;
        if (!z3) {
        }
        if (!z3) {
        }
        if (!z2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readDataFromFileOrDefault(Continuation continuation) {
        return StorageConnectionKt.readData(getStorageConnection$datastore_core_release(), continuation);
    }

    private final Object transformAndWrite(Function2 function2, CoroutineContext coroutineContext, Continuation continuation) {
        return getCoordinator().lock(new DataStoreImpl$transformAndWrite$2(this, coroutineContext, function2, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeData$datastore_core_release(Object obj, boolean z, Continuation continuation) {
        DataStoreImpl$writeData$1 dataStoreImpl$writeData$1;
        int i;
        Ref$IntRef ref$IntRef;
        if (continuation instanceof DataStoreImpl$writeData$1) {
            dataStoreImpl$writeData$1 = (DataStoreImpl$writeData$1) continuation;
            int i2 = dataStoreImpl$writeData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$writeData$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = dataStoreImpl$writeData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = dataStoreImpl$writeData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                    StorageConnection storageConnection$datastore_core_release = getStorageConnection$datastore_core_release();
                    DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(ref$IntRef2, this, obj, z, null);
                    dataStoreImpl$writeData$1.L$0 = ref$IntRef2;
                    dataStoreImpl$writeData$1.label = 1;
                    if (storageConnection$datastore_core_release.writeScope(dataStoreImpl$writeData$2, dataStoreImpl$writeData$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ref$IntRef = ref$IntRef2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ref$IntRef = (Ref$IntRef) dataStoreImpl$writeData$1.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                return Boxing.boxInt(ref$IntRef.element);
            }
        }
        dataStoreImpl$writeData$1 = new DataStoreImpl$writeData$1(this, continuation);
        Object obj22 = dataStoreImpl$writeData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = dataStoreImpl$writeData$1.label;
        if (i != 0) {
        }
        return Boxing.boxInt(ref$IntRef.element);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(2:3|(4:5|6|7|8))|85|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0067, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0068, code lost:
    
        r7 = r2;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0023. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readDataOrHandleCorruption(boolean z, Continuation continuation) {
        DataStoreImpl$readDataOrHandleCorruption$1 dataStoreImpl$readDataOrHandleCorruption$1;
        ?? r2;
        DataStoreImpl dataStoreImpl;
        Ref$ObjectRef ref$ObjectRef;
        Object handleCorruption;
        CorruptionException corruptionException;
        Ref$ObjectRef ref$ObjectRef2;
        CorruptionException corruptionException2;
        DataStoreImpl$readDataOrHandleCorruption$3 dataStoreImpl$readDataOrHandleCorruption$3;
        Ref$IntRef ref$IntRef;
        Ref$ObjectRef ref$ObjectRef3;
        DataStoreImpl dataStoreImpl2;
        DataStoreImpl dataStoreImpl3;
        int hashCode;
        Object version;
        boolean z2;
        int i;
        Object obj;
        if (continuation instanceof DataStoreImpl$readDataOrHandleCorruption$1) {
            dataStoreImpl$readDataOrHandleCorruption$1 = (DataStoreImpl$readDataOrHandleCorruption$1) continuation;
            int i2 = dataStoreImpl$readDataOrHandleCorruption$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreImpl$readDataOrHandleCorruption$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = dataStoreImpl$readDataOrHandleCorruption$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                r2 = dataStoreImpl$readDataOrHandleCorruption$1.label;
                switch (r2) {
                    case 0:
                        ResultKt.throwOnFailure(obj2);
                        try {
                            if (z) {
                                dataStoreImpl$readDataOrHandleCorruption$1.L$0 = this;
                                dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                                dataStoreImpl$readDataOrHandleCorruption$1.label = 1;
                                obj2 = readDataFromFileOrDefault(dataStoreImpl$readDataOrHandleCorruption$1);
                                if (obj2 == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                dataStoreImpl3 = this;
                                if (obj2 == null) {
                                    try {
                                        hashCode = obj2.hashCode();
                                    } catch (CorruptionException e) {
                                        e = e;
                                        dataStoreImpl = dataStoreImpl3;
                                        ref$ObjectRef = new Ref$ObjectRef();
                                        CorruptionHandler corruptionHandler = dataStoreImpl.corruptionHandler;
                                        dataStoreImpl$readDataOrHandleCorruption$1.L$0 = dataStoreImpl;
                                        dataStoreImpl$readDataOrHandleCorruption$1.L$1 = e;
                                        dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$ObjectRef;
                                        dataStoreImpl$readDataOrHandleCorruption$1.L$3 = ref$ObjectRef;
                                        dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                                        dataStoreImpl$readDataOrHandleCorruption$1.label = 5;
                                        handleCorruption = corruptionHandler.handleCorruption(e, dataStoreImpl$readDataOrHandleCorruption$1);
                                        if (handleCorruption == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        corruptionException = e;
                                        obj2 = handleCorruption;
                                        ref$ObjectRef2 = ref$ObjectRef;
                                        ref$ObjectRef2.element = obj2;
                                        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
                                        try {
                                            dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(ref$ObjectRef, dataStoreImpl, ref$IntRef2, null);
                                            dataStoreImpl$readDataOrHandleCorruption$1.L$0 = corruptionException;
                                            dataStoreImpl$readDataOrHandleCorruption$1.L$1 = ref$ObjectRef;
                                            dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$IntRef2;
                                            dataStoreImpl$readDataOrHandleCorruption$1.L$3 = null;
                                            dataStoreImpl$readDataOrHandleCorruption$1.label = 6;
                                            if (dataStoreImpl.doWithWriteFileLock(z, dataStoreImpl$readDataOrHandleCorruption$3, dataStoreImpl$readDataOrHandleCorruption$1) != coroutine_suspended) {
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            corruptionException2 = corruptionException;
                                            ExceptionsKt.addSuppressed(corruptionException2, th);
                                            throw corruptionException2;
                                        }
                                    }
                                } else {
                                    hashCode = 0;
                                }
                                InterProcessCoordinator coordinator = dataStoreImpl3.getCoordinator();
                                dataStoreImpl$readDataOrHandleCorruption$1.L$0 = dataStoreImpl3;
                                dataStoreImpl$readDataOrHandleCorruption$1.L$1 = obj2;
                                dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                                dataStoreImpl$readDataOrHandleCorruption$1.I$0 = hashCode;
                                dataStoreImpl$readDataOrHandleCorruption$1.label = 2;
                                version = coordinator.getVersion(dataStoreImpl$readDataOrHandleCorruption$1);
                                if (version != coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                int i3 = hashCode;
                                z2 = z;
                                i = i3;
                                obj = obj2;
                                obj2 = version;
                                return new Data(obj, i, ((Number) obj2).intValue());
                            }
                            InterProcessCoordinator coordinator2 = getCoordinator();
                            dataStoreImpl$readDataOrHandleCorruption$1.L$0 = this;
                            dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.label = 3;
                            obj2 = coordinator2.getVersion(dataStoreImpl$readDataOrHandleCorruption$1);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            dataStoreImpl2 = this;
                            int intValue = ((Number) obj2).intValue();
                            InterProcessCoordinator coordinator3 = dataStoreImpl2.getCoordinator();
                            DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$2 = new DataStoreImpl$readDataOrHandleCorruption$2(dataStoreImpl2, intValue, null);
                            dataStoreImpl$readDataOrHandleCorruption$1.L$0 = dataStoreImpl2;
                            dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.label = 4;
                            obj2 = coordinator3.tryLock(dataStoreImpl$readDataOrHandleCorruption$2, dataStoreImpl$readDataOrHandleCorruption$1);
                            if (obj2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return (Data) obj2;
                        } catch (CorruptionException e2) {
                            e = e2;
                            dataStoreImpl = this;
                            ref$ObjectRef = new Ref$ObjectRef();
                            CorruptionHandler corruptionHandler2 = dataStoreImpl.corruptionHandler;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$0 = dataStoreImpl;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$1 = e;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$ObjectRef;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$3 = ref$ObjectRef;
                            dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.label = 5;
                            handleCorruption = corruptionHandler2.handleCorruption(e, dataStoreImpl$readDataOrHandleCorruption$1);
                            if (handleCorruption == coroutine_suspended) {
                            }
                        }
                        break;
                    case 1:
                        z = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                        DataStoreImpl dataStoreImpl4 = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        dataStoreImpl3 = dataStoreImpl4;
                        if (obj2 == null) {
                        }
                        InterProcessCoordinator coordinator4 = dataStoreImpl3.getCoordinator();
                        dataStoreImpl$readDataOrHandleCorruption$1.L$0 = dataStoreImpl3;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$1 = obj2;
                        dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.I$0 = hashCode;
                        dataStoreImpl$readDataOrHandleCorruption$1.label = 2;
                        version = coordinator4.getVersion(dataStoreImpl$readDataOrHandleCorruption$1);
                        if (version != coroutine_suspended) {
                        }
                        break;
                    case 2:
                        i = dataStoreImpl$readDataOrHandleCorruption$1.I$0;
                        z2 = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                        obj = dataStoreImpl$readDataOrHandleCorruption$1.L$1;
                        dataStoreImpl3 = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            return new Data(obj, i, ((Number) obj2).intValue());
                        } catch (CorruptionException e3) {
                            e = e3;
                            z = z2;
                            dataStoreImpl = dataStoreImpl3;
                            ref$ObjectRef = new Ref$ObjectRef();
                            CorruptionHandler corruptionHandler22 = dataStoreImpl.corruptionHandler;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$0 = dataStoreImpl;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$1 = e;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$ObjectRef;
                            dataStoreImpl$readDataOrHandleCorruption$1.L$3 = ref$ObjectRef;
                            dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                            dataStoreImpl$readDataOrHandleCorruption$1.label = 5;
                            handleCorruption = corruptionHandler22.handleCorruption(e, dataStoreImpl$readDataOrHandleCorruption$1);
                            if (handleCorruption == coroutine_suspended) {
                            }
                        }
                        break;
                    case 3:
                        z = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                        dataStoreImpl2 = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        int intValue2 = ((Number) obj2).intValue();
                        InterProcessCoordinator coordinator32 = dataStoreImpl2.getCoordinator();
                        DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$22 = new DataStoreImpl$readDataOrHandleCorruption$2(dataStoreImpl2, intValue2, null);
                        dataStoreImpl$readDataOrHandleCorruption$1.L$0 = dataStoreImpl2;
                        dataStoreImpl$readDataOrHandleCorruption$1.Z$0 = z;
                        dataStoreImpl$readDataOrHandleCorruption$1.label = 4;
                        obj2 = coordinator32.tryLock(dataStoreImpl$readDataOrHandleCorruption$22, dataStoreImpl$readDataOrHandleCorruption$1);
                        if (obj2 == coroutine_suspended) {
                        }
                        return (Data) obj2;
                    case 4:
                        boolean z3 = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                        ResultKt.throwOnFailure(obj2);
                        return (Data) obj2;
                    case 5:
                        z = dataStoreImpl$readDataOrHandleCorruption$1.Z$0;
                        Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.L$3;
                        Ref$ObjectRef ref$ObjectRef5 = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.L$2;
                        corruptionException = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.L$1;
                        dataStoreImpl = (DataStoreImpl) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                        ResultKt.throwOnFailure(obj2);
                        ref$ObjectRef2 = ref$ObjectRef4;
                        ref$ObjectRef = ref$ObjectRef5;
                        ref$ObjectRef2.element = obj2;
                        Ref$IntRef ref$IntRef22 = new Ref$IntRef();
                        dataStoreImpl$readDataOrHandleCorruption$3 = new DataStoreImpl$readDataOrHandleCorruption$3(ref$ObjectRef, dataStoreImpl, ref$IntRef22, null);
                        dataStoreImpl$readDataOrHandleCorruption$1.L$0 = corruptionException;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$1 = ref$ObjectRef;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$2 = ref$IntRef22;
                        dataStoreImpl$readDataOrHandleCorruption$1.L$3 = null;
                        dataStoreImpl$readDataOrHandleCorruption$1.label = 6;
                        if (dataStoreImpl.doWithWriteFileLock(z, dataStoreImpl$readDataOrHandleCorruption$3, dataStoreImpl$readDataOrHandleCorruption$1) != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        ref$IntRef = ref$IntRef22;
                        ref$ObjectRef3 = ref$ObjectRef;
                        Object obj3 = ref$ObjectRef3.element;
                        return new Data(obj3, obj3 != null ? obj3.hashCode() : 0, ref$IntRef.element);
                    case 6:
                        ref$IntRef = (Ref$IntRef) dataStoreImpl$readDataOrHandleCorruption$1.L$2;
                        ref$ObjectRef3 = (Ref$ObjectRef) dataStoreImpl$readDataOrHandleCorruption$1.L$1;
                        corruptionException2 = (CorruptionException) dataStoreImpl$readDataOrHandleCorruption$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            Object obj32 = ref$ObjectRef3.element;
                            return new Data(obj32, obj32 != null ? obj32.hashCode() : 0, ref$IntRef.element);
                        } catch (Throwable th2) {
                            th = th2;
                            ExceptionsKt.addSuppressed(corruptionException2, th);
                            throw corruptionException2;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        dataStoreImpl$readDataOrHandleCorruption$1 = new DataStoreImpl$readDataOrHandleCorruption$1(this, continuation);
        Object obj22 = dataStoreImpl$readDataOrHandleCorruption$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        r2 = dataStoreImpl$readDataOrHandleCorruption$1.label;
        switch (r2) {
        }
    }

    private final Object doWithWriteFileLock(boolean z, Function1 function1, Continuation continuation) {
        if (z) {
            return function1.invoke(continuation);
        }
        return getCoordinator().lock(new DataStoreImpl$doWithWriteFileLock$3(function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class InitDataStore extends RunOnce {
        private List initTasks;
        final /* synthetic */ DataStoreImpl this$0;

        public InitDataStore(DataStoreImpl dataStoreImpl, List initTasksList) {
            Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
            this.this$0 = dataStoreImpl;
            this.initTasks = CollectionsKt.toList(initTasksList);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
        @Override // androidx.datastore.core.RunOnce
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object doRun(Continuation continuation) {
            DataStoreImpl$InitDataStore$doRun$1 dataStoreImpl$InitDataStore$doRun$1;
            int i;
            InitDataStore initDataStore;
            Data data;
            if (continuation instanceof DataStoreImpl$InitDataStore$doRun$1) {
                dataStoreImpl$InitDataStore$doRun$1 = (DataStoreImpl$InitDataStore$doRun$1) continuation;
                int i2 = dataStoreImpl$InitDataStore$doRun$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    dataStoreImpl$InitDataStore$doRun$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = dataStoreImpl$InitDataStore$doRun$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = dataStoreImpl$InitDataStore$doRun$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        List list = this.initTasks;
                        if (list != null) {
                            Intrinsics.checkNotNull(list);
                            if (!list.isEmpty()) {
                                InterProcessCoordinator coordinator = this.this$0.getCoordinator();
                                DataStoreImpl$InitDataStore$doRun$initData$1 dataStoreImpl$InitDataStore$doRun$initData$1 = new DataStoreImpl$InitDataStore$doRun$initData$1(this.this$0, this, null);
                                dataStoreImpl$InitDataStore$doRun$1.L$0 = this;
                                dataStoreImpl$InitDataStore$doRun$1.label = 2;
                                obj = coordinator.lock(dataStoreImpl$InitDataStore$doRun$initData$1, dataStoreImpl$InitDataStore$doRun$1);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                initDataStore = this;
                                data = (Data) obj;
                            }
                        }
                        DataStoreImpl dataStoreImpl = this.this$0;
                        dataStoreImpl$InitDataStore$doRun$1.L$0 = this;
                        dataStoreImpl$InitDataStore$doRun$1.label = 1;
                        obj = dataStoreImpl.readDataOrHandleCorruption(false, dataStoreImpl$InitDataStore$doRun$1);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        initDataStore = this;
                        data = (Data) obj;
                    } else if (i == 1) {
                        initDataStore = (InitDataStore) dataStoreImpl$InitDataStore$doRun$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        data = (Data) obj;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        initDataStore = (InitDataStore) dataStoreImpl$InitDataStore$doRun$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        data = (Data) obj;
                    }
                    initDataStore.this$0.inMemoryCache.tryUpdate(data);
                    return Unit.INSTANCE;
                }
            }
            dataStoreImpl$InitDataStore$doRun$1 = new DataStoreImpl$InitDataStore$doRun$1(this, continuation);
            Object obj2 = dataStoreImpl$InitDataStore$doRun$1.result;
            Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            i = dataStoreImpl$InitDataStore$doRun$1.label;
            if (i != 0) {
            }
            initDataStore.this$0.inMemoryCache.tryUpdate(data);
            return Unit.INSTANCE;
        }
    }

    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
