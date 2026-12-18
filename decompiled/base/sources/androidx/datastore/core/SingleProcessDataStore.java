package androidx.datastore.core;

import androidx.datastore.core.SingleProcessDataStore;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class SingleProcessDataStore implements DataStore {
    public static final Companion Companion = new Companion(null);
    private static final Set activeFiles = new LinkedHashSet();
    private static final Object activeFilesLock = new Object();
    private final String SCRATCH_SUFFIX;
    private final SimpleActor actor;
    private final CorruptionHandler corruptionHandler;
    private final Flow data;
    private final MutableStateFlow downstreamFlow;
    private final Lazy file$delegate;
    private List initTasks;
    private final Function0 produceFile;
    private final CoroutineScope scope;
    private final Serializer serializer;

    public SingleProcessDataStore(Function0 produceFile, Serializer serializer, List initTasksList, CorruptionHandler corruptionHandler, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.produceFile = produceFile;
        this.serializer = serializer;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        this.data = FlowKt.flow(new SingleProcessDataStore$data$1(this, null));
        this.SCRATCH_SUFFIX = ".tmp";
        this.file$delegate = LazyKt.lazy(new Function0() { // from class: androidx.datastore.core.SingleProcessDataStore$file$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                Function0 function0;
                function0 = SingleProcessDataStore.this.produceFile;
                File file = (File) function0.invoke();
                String it = file.getAbsolutePath();
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.Companion;
                synchronized (companion.getActiveFilesLock$datastore_core()) {
                    if (companion.getActiveFiles$datastore_core().contains(it)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    Set activeFiles$datastore_core = companion.getActiveFiles$datastore_core();
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    activeFiles$datastore_core.add(it);
                }
                return file;
            }
        });
        this.downstreamFlow = StateFlowKt.MutableStateFlow(UnInitialized.INSTANCE);
        this.initTasks = CollectionsKt.toList(initTasksList);
        this.actor = new SimpleActor(scope, new Function1() { // from class: androidx.datastore.core.SingleProcessDataStore$actor$1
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
                File file;
                MutableStateFlow mutableStateFlow;
                if (th != null) {
                    mutableStateFlow = SingleProcessDataStore.this.downstreamFlow;
                    mutableStateFlow.setValue(new Final(th));
                }
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.Companion;
                Object activeFilesLock$datastore_core = companion.getActiveFilesLock$datastore_core();
                SingleProcessDataStore singleProcessDataStore = SingleProcessDataStore.this;
                synchronized (activeFilesLock$datastore_core) {
                    Set activeFiles$datastore_core = companion.getActiveFiles$datastore_core();
                    file = singleProcessDataStore.getFile();
                    activeFiles$datastore_core.remove(file.getAbsolutePath());
                    Unit unit = Unit.INSTANCE;
                }
            }
        }, new Function2() { // from class: androidx.datastore.core.SingleProcessDataStore$actor$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((SingleProcessDataStore.Message) obj, (Throwable) obj2);
                return Unit.INSTANCE;
            }

            public final void invoke(SingleProcessDataStore.Message msg, Throwable th) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg instanceof SingleProcessDataStore.Message.Update) {
                    CompletableDeferred ack = ((SingleProcessDataStore.Message.Update) msg).getAck();
                    if (th == null) {
                        th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                    }
                    ack.completeExceptionally(th);
                }
            }
        }, new SingleProcessDataStore$actor$3(this, null));
    }

    @Override // androidx.datastore.core.DataStore
    public Flow getData() {
        return this.data;
    }

    @Override // androidx.datastore.core.DataStore
    public Object updateData(Function2 function2, Continuation continuation) {
        CompletableDeferred CompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.actor.offer(new Message.Update(function2, CompletableDeferred$default, (State) this.downstreamFlow.getValue(), continuation.getContext()));
        return CompletableDeferred$default.await(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getFile() {
        return (File) this.file$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingleProcessDataStore.kt */
    /* loaded from: classes.dex */
    public static abstract class Message {
        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Message() {
        }

        /* compiled from: SingleProcessDataStore.kt */
        /* loaded from: classes.dex */
        public static final class Read extends Message {
            private final State lastState;

            public State getLastState() {
                return this.lastState;
            }

            public Read(State state) {
                super(null);
                this.lastState = state;
            }
        }

        /* compiled from: SingleProcessDataStore.kt */
        /* loaded from: classes.dex */
        public static final class Update extends Message {
            private final CompletableDeferred ack;
            private final CoroutineContext callerContext;
            private final State lastState;
            private final Function2 transform;

            public final Function2 getTransform() {
                return this.transform;
            }

            public final CompletableDeferred getAck() {
                return this.ack;
            }

            public State getLastState() {
                return this.lastState;
            }

            public final CoroutineContext getCallerContext() {
                return this.callerContext;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Update(Function2 transform, CompletableDeferred ack, State state, CoroutineContext callerContext) {
                super(null);
                Intrinsics.checkNotNullParameter(transform, "transform");
                Intrinsics.checkNotNullParameter(ack, "ack");
                Intrinsics.checkNotNullParameter(callerContext, "callerContext");
                this.transform = transform;
                this.ack = ack;
                this.lastState = state;
                this.callerContext = callerContext;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleRead(Message.Read read, Continuation continuation) {
        State state = (State) this.downstreamFlow.getValue();
        if (!(state instanceof Data)) {
            if (state instanceof ReadException) {
                if (state == read.getLastState()) {
                    Object readAndInitOrPropagateFailure = readAndInitOrPropagateFailure(continuation);
                    return readAndInitOrPropagateFailure == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? readAndInitOrPropagateFailure : Unit.INSTANCE;
                }
            } else {
                if (Intrinsics.areEqual(state, UnInitialized.INSTANCE)) {
                    Object readAndInitOrPropagateFailure2 = readAndInitOrPropagateFailure(continuation);
                    return readAndInitOrPropagateFailure2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? readAndInitOrPropagateFailure2 : Unit.INSTANCE;
                }
                if (state instanceof Final) {
                    throw new IllegalStateException("Can't read in final state.");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(2:3|(5:5|6|7|(5:(1:(1:(1:12)(2:19|20))(3:21|22|23))(1:28)|13|14|15|16)(5:29|30|31|(6:33|(1:35)|26|14|15|16)(3:36|(1:38)(1:53)|(2:40|(2:42|(1:44))(2:45|46))(2:47|(2:49|50)(2:51|52)))|27)|24))|58|6|7|(0)(0)|24|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b9, code lost:
    
        if (r8 != r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0034, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleUpdate(Message.Update update, Continuation continuation) {
        SingleProcessDataStore$handleUpdate$1 singleProcessDataStore$handleUpdate$1;
        int i;
        Object m353constructorimpl;
        CompletableDeferred completableDeferred;
        CompletableDeferred ack;
        State state;
        Object transformAndWrite;
        ?? r8;
        CompletableDeferred completableDeferred2;
        if (continuation instanceof SingleProcessDataStore$handleUpdate$1) {
            singleProcessDataStore$handleUpdate$1 = (SingleProcessDataStore$handleUpdate$1) continuation;
            int i2 = singleProcessDataStore$handleUpdate$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$handleUpdate$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$handleUpdate$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = singleProcessDataStore$handleUpdate$1.label;
                boolean z = true;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    ack = update.getAck();
                    try {
                        Result.Companion companion = Result.Companion;
                        state = (State) this.downstreamFlow.getValue();
                    } catch (Throwable th) {
                        th = th;
                        this = ack;
                        Result.Companion companion2 = Result.Companion;
                        m353constructorimpl = Result.m353constructorimpl(ResultKt.createFailure(th));
                        completableDeferred = this;
                        CompletableDeferredKt.completeWith(completableDeferred, m353constructorimpl);
                        return Unit.INSTANCE;
                    }
                    if (state instanceof Data) {
                        Function2 transform = update.getTransform();
                        CoroutineContext callerContext = update.getCallerContext();
                        singleProcessDataStore$handleUpdate$1.L$0 = ack;
                        singleProcessDataStore$handleUpdate$1.label = 1;
                        transformAndWrite = transformAndWrite(transform, callerContext, singleProcessDataStore$handleUpdate$1);
                        if (transformAndWrite == coroutine_suspended) {
                        }
                        CompletableDeferred completableDeferred3 = ack;
                        obj = transformAndWrite;
                        this = completableDeferred3;
                        m353constructorimpl = Result.m353constructorimpl(obj);
                        completableDeferred = this;
                        CompletableDeferredKt.completeWith(completableDeferred, m353constructorimpl);
                        return Unit.INSTANCE;
                    }
                    if (!(state instanceof ReadException)) {
                        z = state instanceof UnInitialized;
                    }
                    if (z) {
                        if (state == update.getLastState()) {
                            singleProcessDataStore$handleUpdate$1.L$0 = update;
                            singleProcessDataStore$handleUpdate$1.L$1 = this;
                            singleProcessDataStore$handleUpdate$1.L$2 = ack;
                            singleProcessDataStore$handleUpdate$1.label = 2;
                            Object readAndInitOrPropagateAndThrowFailure = readAndInitOrPropagateAndThrowFailure(singleProcessDataStore$handleUpdate$1);
                            this = this;
                            if (readAndInitOrPropagateAndThrowFailure == coroutine_suspended) {
                            }
                        } else {
                            throw ((ReadException) state).getReadException();
                        }
                    } else {
                        if (state instanceof Final) {
                            throw ((Final) state).getFinalException();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    completableDeferred2 = (CompletableDeferred) singleProcessDataStore$handleUpdate$1.L$0;
                } else if (i == 2) {
                    CompletableDeferred completableDeferred4 = (CompletableDeferred) singleProcessDataStore$handleUpdate$1.L$2;
                    SingleProcessDataStore singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$handleUpdate$1.L$1;
                    Message.Update update2 = (Message.Update) singleProcessDataStore$handleUpdate$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    ack = completableDeferred4;
                    r8 = singleProcessDataStore;
                    update = update2;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    completableDeferred2 = (CompletableDeferred) singleProcessDataStore$handleUpdate$1.L$0;
                }
                ResultKt.throwOnFailure(obj);
                this = completableDeferred2;
                m353constructorimpl = Result.m353constructorimpl(obj);
                completableDeferred = this;
                CompletableDeferredKt.completeWith(completableDeferred, m353constructorimpl);
                return Unit.INSTANCE;
                Function2 transform2 = update.getTransform();
                CoroutineContext callerContext2 = update.getCallerContext();
                singleProcessDataStore$handleUpdate$1.L$0 = ack;
                singleProcessDataStore$handleUpdate$1.L$1 = null;
                singleProcessDataStore$handleUpdate$1.L$2 = null;
                singleProcessDataStore$handleUpdate$1.label = 3;
                transformAndWrite = r8.transformAndWrite(transform2, callerContext2, singleProcessDataStore$handleUpdate$1);
            }
        }
        singleProcessDataStore$handleUpdate$1 = new SingleProcessDataStore$handleUpdate$1(this, continuation);
        Object obj2 = singleProcessDataStore$handleUpdate$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$handleUpdate$1.label;
        boolean z2 = true;
        if (i != 0) {
        }
        Function2 transform22 = update.getTransform();
        CoroutineContext callerContext22 = update.getCallerContext();
        singleProcessDataStore$handleUpdate$1.L$0 = ack;
        singleProcessDataStore$handleUpdate$1.L$1 = null;
        singleProcessDataStore$handleUpdate$1.L$2 = null;
        singleProcessDataStore$handleUpdate$1.label = 3;
        transformAndWrite = r8.transformAndWrite(transform22, callerContext22, singleProcessDataStore$handleUpdate$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r4v4, types: [kotlin.Unit, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInitOrPropagateAndThrowFailure(Continuation continuation) {
        SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1;
        int i;
        try {
            if (continuation instanceof SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) {
                singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) continuation;
                int i2 = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label = i2 - Integer.MIN_VALUE;
                    Object obj = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.L$0 = this;
                        singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label = 1;
                        if (readAndInit(singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this = Unit.INSTANCE;
                    return this;
                }
            }
            if (i != 0) {
            }
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            this.downstreamFlow.setValue(new ReadException(th));
            throw th;
        }
        singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1(this, continuation);
        Object obj2 = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002d, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0045, code lost:
    
        r4.downstreamFlow.setValue(new androidx.datastore.core.ReadException(r5));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInitOrPropagateFailure(Continuation continuation) {
        SingleProcessDataStore$readAndInitOrPropagateFailure$1 singleProcessDataStore$readAndInitOrPropagateFailure$1;
        int i;
        if (continuation instanceof SingleProcessDataStore$readAndInitOrPropagateFailure$1) {
            singleProcessDataStore$readAndInitOrPropagateFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateFailure$1) continuation;
            int i2 = singleProcessDataStore$readAndInitOrPropagateFailure$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInitOrPropagateFailure$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$readAndInitOrPropagateFailure$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = singleProcessDataStore$readAndInitOrPropagateFailure$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    singleProcessDataStore$readAndInitOrPropagateFailure$1.L$0 = this;
                    singleProcessDataStore$readAndInitOrPropagateFailure$1.label = 1;
                    Object readAndInit = readAndInit(singleProcessDataStore$readAndInitOrPropagateFailure$1);
                    this = readAndInit;
                    if (readAndInit == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    SingleProcessDataStore singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInitOrPropagateFailure$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    this = singleProcessDataStore;
                }
                return Unit.INSTANCE;
            }
        }
        singleProcessDataStore$readAndInitOrPropagateFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateFailure$1(this, continuation);
        Object obj2 = singleProcessDataStore$readAndInitOrPropagateFailure$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$readAndInitOrPropagateFailure$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readAndInit(Continuation continuation) {
        SingleProcessDataStore$readAndInit$1 singleProcessDataStore$readAndInit$1;
        int i;
        Mutex Mutex$default;
        SingleProcessDataStore singleProcessDataStore;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        List list;
        Ref$BooleanRef ref$BooleanRef;
        Iterator it;
        Mutex mutex;
        SingleProcessDataStore singleProcessDataStore2;
        Ref$ObjectRef ref$ObjectRef3;
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1;
        Mutex mutex2;
        SingleProcessDataStore$readAndInit$1 singleProcessDataStore$readAndInit$12;
        SingleProcessDataStore singleProcessDataStore3;
        Ref$BooleanRef ref$BooleanRef2;
        if (continuation instanceof SingleProcessDataStore$readAndInit$1) {
            singleProcessDataStore$readAndInit$1 = (SingleProcessDataStore$readAndInit$1) continuation;
            int i2 = singleProcessDataStore$readAndInit$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInit$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$readAndInit$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = singleProcessDataStore$readAndInit$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!(Intrinsics.areEqual(this.downstreamFlow.getValue(), UnInitialized.INSTANCE) || (this.downstreamFlow.getValue() instanceof ReadException))) {
                        throw new IllegalStateException("Check failed.");
                    }
                    Mutex$default = MutexKt.Mutex$default(false, 1, null);
                    Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
                    singleProcessDataStore$readAndInit$1.L$0 = this;
                    singleProcessDataStore$readAndInit$1.L$1 = Mutex$default;
                    singleProcessDataStore$readAndInit$1.L$2 = ref$ObjectRef4;
                    singleProcessDataStore$readAndInit$1.L$3 = ref$ObjectRef4;
                    singleProcessDataStore$readAndInit$1.label = 1;
                    Object readDataOrHandleCorruption = readDataOrHandleCorruption(singleProcessDataStore$readAndInit$1);
                    if (readDataOrHandleCorruption != coroutine_suspended) {
                        singleProcessDataStore = this;
                        ref$ObjectRef = ref$ObjectRef4;
                        obj = readDataOrHandleCorruption;
                        ref$ObjectRef2 = ref$ObjectRef;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            mutex2 = (Mutex) singleProcessDataStore$readAndInit$1.L$3;
                            ref$BooleanRef2 = (Ref$BooleanRef) singleProcessDataStore$readAndInit$1.L$2;
                            ref$ObjectRef2 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$1;
                            singleProcessDataStore3 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            try {
                                ref$BooleanRef2.element = true;
                                Unit unit = Unit.INSTANCE;
                                mutex2.unlock(null);
                                MutableStateFlow mutableStateFlow = singleProcessDataStore3.downstreamFlow;
                                Object obj2 = ref$ObjectRef2.element;
                                mutableStateFlow.setValue(new Data(obj2, obj2 != null ? obj2.hashCode() : 0));
                                return Unit.INSTANCE;
                            } catch (Throwable th) {
                                mutex2.unlock(null);
                                throw th;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) singleProcessDataStore$readAndInit$1.L$5;
                    singleProcessDataStore$readAndInit$api$1 = (SingleProcessDataStore$readAndInit$api$1) singleProcessDataStore$readAndInit$1.L$4;
                    ref$BooleanRef = (Ref$BooleanRef) singleProcessDataStore$readAndInit$1.L$3;
                    ref$ObjectRef3 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$2;
                    mutex = (Mutex) singleProcessDataStore$readAndInit$1.L$1;
                    singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    while (it.hasNext()) {
                        Function2 function2 = (Function2) it.next();
                        singleProcessDataStore$readAndInit$1.L$0 = singleProcessDataStore2;
                        singleProcessDataStore$readAndInit$1.L$1 = mutex;
                        singleProcessDataStore$readAndInit$1.L$2 = ref$ObjectRef3;
                        singleProcessDataStore$readAndInit$1.L$3 = ref$BooleanRef;
                        singleProcessDataStore$readAndInit$1.L$4 = singleProcessDataStore$readAndInit$api$1;
                        singleProcessDataStore$readAndInit$1.L$5 = it;
                        singleProcessDataStore$readAndInit$1.label = 2;
                        if (function2.invoke(singleProcessDataStore$readAndInit$api$1, singleProcessDataStore$readAndInit$1) == coroutine_suspended) {
                            break;
                        }
                    }
                    singleProcessDataStore$readAndInit$12 = singleProcessDataStore$readAndInit$1;
                    ref$ObjectRef2 = ref$ObjectRef3;
                    mutex2 = mutex;
                    singleProcessDataStore3 = singleProcessDataStore2;
                    singleProcessDataStore3.initTasks = null;
                    singleProcessDataStore$readAndInit$12.L$0 = singleProcessDataStore3;
                    singleProcessDataStore$readAndInit$12.L$1 = ref$ObjectRef2;
                    singleProcessDataStore$readAndInit$12.L$2 = ref$BooleanRef;
                    singleProcessDataStore$readAndInit$12.L$3 = mutex2;
                    singleProcessDataStore$readAndInit$12.L$4 = null;
                    singleProcessDataStore$readAndInit$12.L$5 = null;
                    singleProcessDataStore$readAndInit$12.label = 3;
                    if (mutex2.lock(null, singleProcessDataStore$readAndInit$12) != coroutine_suspended) {
                        ref$BooleanRef2 = ref$BooleanRef;
                        ref$BooleanRef2.element = true;
                        Unit unit2 = Unit.INSTANCE;
                        mutex2.unlock(null);
                        MutableStateFlow mutableStateFlow2 = singleProcessDataStore3.downstreamFlow;
                        Object obj22 = ref$ObjectRef2.element;
                        mutableStateFlow2.setValue(new Data(obj22, obj22 != null ? obj22.hashCode() : 0));
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                ref$ObjectRef = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$3;
                ref$ObjectRef2 = (Ref$ObjectRef) singleProcessDataStore$readAndInit$1.L$2;
                Mutex$default = (Mutex) singleProcessDataStore$readAndInit$1.L$1;
                singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.L$0;
                ResultKt.throwOnFailure(obj);
                ref$ObjectRef.element = obj;
                Ref$BooleanRef ref$BooleanRef3 = new Ref$BooleanRef();
                SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$12 = new SingleProcessDataStore$readAndInit$api$1(Mutex$default, ref$BooleanRef3, ref$ObjectRef2, singleProcessDataStore);
                list = singleProcessDataStore.initTasks;
                if (list != null) {
                    Mutex mutex3 = Mutex$default;
                    ref$BooleanRef = ref$BooleanRef3;
                    mutex2 = mutex3;
                    singleProcessDataStore$readAndInit$12 = singleProcessDataStore$readAndInit$1;
                    singleProcessDataStore3 = singleProcessDataStore;
                    singleProcessDataStore3.initTasks = null;
                    singleProcessDataStore$readAndInit$12.L$0 = singleProcessDataStore3;
                    singleProcessDataStore$readAndInit$12.L$1 = ref$ObjectRef2;
                    singleProcessDataStore$readAndInit$12.L$2 = ref$BooleanRef;
                    singleProcessDataStore$readAndInit$12.L$3 = mutex2;
                    singleProcessDataStore$readAndInit$12.L$4 = null;
                    singleProcessDataStore$readAndInit$12.L$5 = null;
                    singleProcessDataStore$readAndInit$12.label = 3;
                    if (mutex2.lock(null, singleProcessDataStore$readAndInit$12) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                Mutex mutex4 = Mutex$default;
                ref$BooleanRef = ref$BooleanRef3;
                it = list.iterator();
                mutex = mutex4;
                singleProcessDataStore2 = singleProcessDataStore;
                ref$ObjectRef3 = ref$ObjectRef2;
                singleProcessDataStore$readAndInit$api$1 = singleProcessDataStore$readAndInit$api$12;
                while (it.hasNext()) {
                }
                singleProcessDataStore$readAndInit$12 = singleProcessDataStore$readAndInit$1;
                ref$ObjectRef2 = ref$ObjectRef3;
                mutex2 = mutex;
                singleProcessDataStore3 = singleProcessDataStore2;
                singleProcessDataStore3.initTasks = null;
                singleProcessDataStore$readAndInit$12.L$0 = singleProcessDataStore3;
                singleProcessDataStore$readAndInit$12.L$1 = ref$ObjectRef2;
                singleProcessDataStore$readAndInit$12.L$2 = ref$BooleanRef;
                singleProcessDataStore$readAndInit$12.L$3 = mutex2;
                singleProcessDataStore$readAndInit$12.L$4 = null;
                singleProcessDataStore$readAndInit$12.L$5 = null;
                singleProcessDataStore$readAndInit$12.label = 3;
                if (mutex2.lock(null, singleProcessDataStore$readAndInit$12) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        }
        singleProcessDataStore$readAndInit$1 = new SingleProcessDataStore$readAndInit$1(this, continuation);
        Object obj3 = singleProcessDataStore$readAndInit$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$readAndInit$1.label;
        if (i != 0) {
        }
        ref$ObjectRef.element = obj3;
        Ref$BooleanRef ref$BooleanRef32 = new Ref$BooleanRef();
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$122 = new SingleProcessDataStore$readAndInit$api$1(Mutex$default, ref$BooleanRef32, ref$ObjectRef2, singleProcessDataStore);
        list = singleProcessDataStore.initTasks;
        if (list != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(2:3|(4:5|6|7|(1:(1:(1:(4:12|13|14|15)(2:21|22))(4:23|24|25|(1:27)(1:28)))(3:32|33|34))(3:35|36|(0)(1:38))))|43|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0053, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0064, code lost:
    
        r2 = r7.corruptionHandler;
        r0.L$0 = r7;
        r0.L$1 = r8;
        r0.label = 2;
        r2 = r2.handleCorruption(r8, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0070, code lost:
    
        if (r2 != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0073, code lost:
    
        r2 = r7;
        r7 = r8;
        r8 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readDataOrHandleCorruption(Continuation continuation) {
        SingleProcessDataStore$readDataOrHandleCorruption$1 singleProcessDataStore$readDataOrHandleCorruption$1;
        int i;
        CorruptionException corruptionException;
        IOException e;
        if (continuation instanceof SingleProcessDataStore$readDataOrHandleCorruption$1) {
            singleProcessDataStore$readDataOrHandleCorruption$1 = (SingleProcessDataStore$readDataOrHandleCorruption$1) continuation;
            int i2 = singleProcessDataStore$readDataOrHandleCorruption$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readDataOrHandleCorruption$1.label = i2 - Integer.MIN_VALUE;
                Object obj = singleProcessDataStore$readDataOrHandleCorruption$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = singleProcessDataStore$readDataOrHandleCorruption$1.label;
                if (i == 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    if (i != 2) {
                        if (i == 3) {
                            Object obj2 = singleProcessDataStore$readDataOrHandleCorruption$1.L$1;
                            corruptionException = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                return obj2;
                            } catch (IOException e2) {
                                e = e2;
                                ExceptionsKt.addSuppressed(corruptionException, e);
                                throw corruptionException;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    CorruptionException corruptionException2 = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.L$1;
                    SingleProcessDataStore singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readDataOrHandleCorruption$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    try {
                        singleProcessDataStore$readDataOrHandleCorruption$1.L$0 = corruptionException2;
                        singleProcessDataStore$readDataOrHandleCorruption$1.L$1 = obj;
                        singleProcessDataStore$readDataOrHandleCorruption$1.label = 3;
                        return singleProcessDataStore.writeData$datastore_core(obj, singleProcessDataStore$readDataOrHandleCorruption$1) == coroutine_suspended ? coroutine_suspended : obj;
                    } catch (IOException e3) {
                        corruptionException = corruptionException2;
                        e = e3;
                        ExceptionsKt.addSuppressed(corruptionException, e);
                        throw corruptionException;
                    }
                }
                ResultKt.throwOnFailure(obj);
                singleProcessDataStore$readDataOrHandleCorruption$1.L$0 = this;
                singleProcessDataStore$readDataOrHandleCorruption$1.label = 1;
                Object readData = readData(singleProcessDataStore$readDataOrHandleCorruption$1);
                if (readData != coroutine_suspended) {
                    return readData;
                }
            }
        }
        singleProcessDataStore$readDataOrHandleCorruption$1 = new SingleProcessDataStore$readDataOrHandleCorruption$1(this, continuation);
        Object obj3 = singleProcessDataStore$readDataOrHandleCorruption$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$readDataOrHandleCorruption$1.label;
        if (i == 0) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.coroutines.Continuation, androidx.datastore.core.SingleProcessDataStore$readData$1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.datastore.core.Serializer] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readData(Continuation continuation) {
        ?? r0;
        int i;
        Throwable th;
        Closeable closeable;
        Throwable th2;
        try {
            if (continuation instanceof SingleProcessDataStore$readData$1) {
                SingleProcessDataStore$readData$1 singleProcessDataStore$readData$1 = (SingleProcessDataStore$readData$1) continuation;
                int i2 = singleProcessDataStore$readData$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    singleProcessDataStore$readData$1.label = i2 - Integer.MIN_VALUE;
                    r0 = singleProcessDataStore$readData$1;
                    Object obj = r0.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = r0.label;
                    if (i != 0) {
                        ResultKt.throwOnFailure(obj);
                        try {
                            FileInputStream fileInputStream = new FileInputStream(getFile());
                            try {
                                ?? r2 = this.serializer;
                                r0.L$0 = this;
                                r0.L$1 = fileInputStream;
                                r0.L$2 = null;
                                r0.label = 1;
                                Object readFrom = r2.readFrom(fileInputStream, r0);
                                if (readFrom == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                closeable = fileInputStream;
                                obj = readFrom;
                                th2 = null;
                            } catch (Throwable th3) {
                                r0 = this;
                                th = th3;
                                closeable = fileInputStream;
                                throw th;
                            }
                        } catch (FileNotFoundException e) {
                            r0 = this;
                            e = e;
                            if (r0.getFile().exists()) {
                                throw e;
                            }
                            return r0.serializer.getDefaultValue();
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th2 = (Throwable) r0.L$2;
                        closeable = (Closeable) r0.L$1;
                        r0 = (SingleProcessDataStore) r0.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                throw th;
                            } finally {
                                CloseableKt.closeFinally(closeable, th);
                            }
                        }
                    }
                    return obj;
                }
            }
            if (i != 0) {
            }
            return obj;
        } catch (FileNotFoundException e2) {
            e = e2;
        }
        r0 = new SingleProcessDataStore$readData$1(this, continuation);
        Object obj2 = r0.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = r0.label;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object transformAndWrite(Function2 function2, CoroutineContext coroutineContext, Continuation continuation) {
        SingleProcessDataStore$transformAndWrite$1 singleProcessDataStore$transformAndWrite$1;
        Object obj;
        int i;
        Data data;
        SingleProcessDataStore singleProcessDataStore;
        Object obj2;
        SingleProcessDataStore singleProcessDataStore2;
        Object obj3;
        if (continuation instanceof SingleProcessDataStore$transformAndWrite$1) {
            singleProcessDataStore$transformAndWrite$1 = (SingleProcessDataStore$transformAndWrite$1) continuation;
            int i2 = singleProcessDataStore$transformAndWrite$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$transformAndWrite$1.label = i2 - Integer.MIN_VALUE;
                obj = singleProcessDataStore$transformAndWrite$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = singleProcessDataStore$transformAndWrite$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Data data2 = (Data) this.downstreamFlow.getValue();
                    data2.checkHashCode();
                    Object value = data2.getValue();
                    SingleProcessDataStore$transformAndWrite$newData$1 singleProcessDataStore$transformAndWrite$newData$1 = new SingleProcessDataStore$transformAndWrite$newData$1(function2, value, null);
                    singleProcessDataStore$transformAndWrite$1.L$0 = this;
                    singleProcessDataStore$transformAndWrite$1.L$1 = data2;
                    singleProcessDataStore$transformAndWrite$1.L$2 = value;
                    singleProcessDataStore$transformAndWrite$1.label = 1;
                    Object withContext = BuildersKt.withContext(coroutineContext, singleProcessDataStore$transformAndWrite$newData$1, singleProcessDataStore$transformAndWrite$1);
                    if (withContext != coroutine_suspended) {
                        obj = withContext;
                        data = data2;
                        singleProcessDataStore = this;
                        obj2 = value;
                    }
                    return coroutine_suspended;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = singleProcessDataStore$transformAndWrite$1.L$1;
                    singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$transformAndWrite$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    singleProcessDataStore2.downstreamFlow.setValue(new Data(obj3, obj3 == null ? obj3.hashCode() : 0));
                    return obj3;
                }
                obj2 = singleProcessDataStore$transformAndWrite$1.L$2;
                data = (Data) singleProcessDataStore$transformAndWrite$1.L$1;
                singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$transformAndWrite$1.L$0;
                ResultKt.throwOnFailure(obj);
                data.checkHashCode();
                if (!Intrinsics.areEqual(obj2, obj)) {
                    return obj2;
                }
                singleProcessDataStore$transformAndWrite$1.L$0 = singleProcessDataStore;
                singleProcessDataStore$transformAndWrite$1.L$1 = obj;
                singleProcessDataStore$transformAndWrite$1.L$2 = null;
                singleProcessDataStore$transformAndWrite$1.label = 2;
                if (singleProcessDataStore.writeData$datastore_core(obj, singleProcessDataStore$transformAndWrite$1) != coroutine_suspended) {
                    singleProcessDataStore2 = singleProcessDataStore;
                    obj3 = obj;
                    singleProcessDataStore2.downstreamFlow.setValue(new Data(obj3, obj3 == null ? obj3.hashCode() : 0));
                    return obj3;
                }
                return coroutine_suspended;
            }
        }
        singleProcessDataStore$transformAndWrite$1 = new SingleProcessDataStore$transformAndWrite$1(this, continuation);
        obj = singleProcessDataStore$transformAndWrite$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$transformAndWrite$1.label;
        if (i != 0) {
        }
        data.checkHashCode();
        if (!Intrinsics.areEqual(obj2, obj)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a2 A[Catch: IOException -> 0x00be, TRY_ENTER, TryCatch #2 {IOException -> 0x00be, blocks: (B:13:0x0092, B:18:0x00a2, B:19:0x00bd, B:26:0x00c4, B:27:0x00c7, B:37:0x0065, B:23:0x00c2), top: B:36:0x0065, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeData$datastore_core(Object obj, Continuation continuation) {
        SingleProcessDataStore$writeData$1 singleProcessDataStore$writeData$1;
        int i;
        File file;
        Closeable closeable;
        SingleProcessDataStore singleProcessDataStore;
        FileOutputStream fileOutputStream;
        Throwable th;
        if (continuation instanceof SingleProcessDataStore$writeData$1) {
            singleProcessDataStore$writeData$1 = (SingleProcessDataStore$writeData$1) continuation;
            int i2 = singleProcessDataStore$writeData$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$writeData$1.label = i2 - Integer.MIN_VALUE;
                Object obj2 = singleProcessDataStore$writeData$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = singleProcessDataStore$writeData$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj2);
                    createParentDirectories(getFile());
                    file = new File(Intrinsics.stringPlus(getFile().getAbsolutePath(), this.SCRATCH_SUFFIX));
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            Serializer serializer = this.serializer;
                            UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream2);
                            singleProcessDataStore$writeData$1.L$0 = this;
                            singleProcessDataStore$writeData$1.L$1 = file;
                            singleProcessDataStore$writeData$1.L$2 = fileOutputStream2;
                            singleProcessDataStore$writeData$1.L$3 = null;
                            singleProcessDataStore$writeData$1.L$4 = fileOutputStream2;
                            singleProcessDataStore$writeData$1.label = 1;
                            if (serializer.writeTo(obj, uncloseableOutputStream, singleProcessDataStore$writeData$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            singleProcessDataStore = this;
                            fileOutputStream = fileOutputStream2;
                            closeable = fileOutputStream;
                            th = null;
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = fileOutputStream2;
                            throw th;
                        }
                    } catch (IOException e) {
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                } else if (i == 1) {
                    fileOutputStream = (FileOutputStream) singleProcessDataStore$writeData$1.L$4;
                    th = (Throwable) singleProcessDataStore$writeData$1.L$3;
                    closeable = (Closeable) singleProcessDataStore$writeData$1.L$2;
                    file = (File) singleProcessDataStore$writeData$1.L$1;
                    singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$writeData$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(closeable, th);
                            throw th4;
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fileOutputStream.getFD().sync();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(closeable, th);
                if (file.renameTo(singleProcessDataStore.getFile())) {
                    throw new IOException("Unable to rename " + file + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                }
                return Unit.INSTANCE;
            }
        }
        singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, continuation);
        Object obj22 = singleProcessDataStore$writeData$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = singleProcessDataStore$writeData$1.label;
        if (i != 0) {
        }
        fileOutputStream.getFD().sync();
        Unit unit2 = Unit.INSTANCE;
        CloseableKt.closeFinally(closeable, th);
        if (file.renameTo(singleProcessDataStore.getFile())) {
        }
    }

    private final void createParentDirectories(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(Intrinsics.stringPlus("Unable to create parent directories of ", file));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SingleProcessDataStore.kt */
    /* loaded from: classes.dex */
    public static final class UncloseableOutputStream extends OutputStream {
        private final FileOutputStream fileOutputStream;

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public UncloseableOutputStream(FileOutputStream fileOutputStream) {
            Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
            this.fileOutputStream = fileOutputStream;
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            this.fileOutputStream.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b) {
            Intrinsics.checkNotNullParameter(b, "b");
            this.fileOutputStream.write(b);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes, int i, int i2) {
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.fileOutputStream.write(bytes, i, i2);
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            this.fileOutputStream.flush();
        }
    }

    /* compiled from: SingleProcessDataStore.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Set getActiveFiles$datastore_core() {
            return SingleProcessDataStore.activeFiles;
        }

        public final Object getActiveFilesLock$datastore_core() {
            return SingleProcessDataStore.activeFilesLock;
        }
    }
}
