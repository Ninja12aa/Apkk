package com.onesignal.core.internal.operations.impl;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.common.modeling.IModelStore;
import com.onesignal.common.threading.WaiterWithValue;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.operations.ExecutionResponse;
import com.onesignal.core.internal.operations.ExecutionResult;
import com.onesignal.core.internal.operations.GroupComparisonType;
import com.onesignal.core.internal.operations.IOperationExecutor;
import com.onesignal.core.internal.operations.IOperationRepo;
import com.onesignal.core.internal.operations.Operation;
import com.onesignal.core.internal.startup.IStartableService;
import com.onesignal.core.internal.time.ITime;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.user.internal.operations.impl.states.NewRecordsState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import kotlinx.coroutines.TimeoutKt;

/* compiled from: OperationRepo.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0002IJB3\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0011\u0010&\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010'J \u0010(\u001a\u00020\u001d\"\b\b\u0000\u0010)*\u00020*2\f\u0010+\u001a\b\u0012\u0004\u0012\u0002H)0,H\u0016J#\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u00100J\u0018\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u00020*2\u0006\u00103\u001a\u00020\u001dH\u0016J!\u00104\u001a\u00020\u001d2\u0006\u00102\u001a\u00020*2\u0006\u00103\u001a\u00020\u001dH\u0096@ø\u0001\u0000¢\u0006\u0002\u00105J!\u00106\u001a\u00020\u001b2\f\u00107\u001a\b\u0012\u0004\u0012\u00020 0\u0004H\u0080@ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020 0\u00042\u0006\u0010;\u001a\u00020 H\u0002J\u001d\u0010<\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00042\u0006\u0010=\u001a\u00020\u0012H\u0000¢\u0006\u0002\b>J1\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020 2\u0006\u00103\u001a\u00020\u001d2\u0006\u0010A\u001a\u00020\u001d2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010CJ\r\u0010D\u001a\u00020\u001bH\u0000¢\u0006\u0002\bEJ\u0011\u0010F\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010'J\b\u0010G\u001a\u00020\u001bH\u0016J\u0011\u0010H\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010'R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006K"}, d2 = {"Lcom/onesignal/core/internal/operations/impl/OperationRepo;", "Lcom/onesignal/core/internal/operations/IOperationRepo;", "Lcom/onesignal/core/internal/startup/IStartableService;", "executors", "", "Lcom/onesignal/core/internal/operations/IOperationExecutor;", "_operationModelStore", "Lcom/onesignal/core/internal/operations/impl/OperationModelStore;", "_configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "_time", "Lcom/onesignal/core/internal/time/ITime;", "_newRecordState", "Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;", "(Ljava/util/List;Lcom/onesignal/core/internal/operations/impl/OperationModelStore;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/core/internal/time/ITime;Lcom/onesignal/user/internal/operations/impl/states/NewRecordsState;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "enqueueIntoBucket", "", "executeBucket", "getExecuteBucket", "()I", "executorsMap", "", "", "initialized", "Lkotlinx/coroutines/CompletableDeferred;", "", "paused", "", "queue", "", "Lcom/onesignal/core/internal/operations/impl/OperationRepo$OperationQueueItem;", "getQueue$com_onesignal_core", "()Ljava/util/List;", "waiter", "Lcom/onesignal/common/threading/WaiterWithValue;", "Lcom/onesignal/core/internal/operations/impl/OperationRepo$LoopWaiterMessage;", "awaitInitialized", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "containsInstanceOf", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/onesignal/core/internal/operations/Operation;", "type", "Lkotlin/reflect/KClass;", "delayBeforeNextExecution", "retries", "retryAfterSeconds", "(ILjava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueue", "operation", "flush", "enqueueAndWait", "(Lcom/onesignal/core/internal/operations/Operation;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeOperations", "ops", "executeOperations$com_onesignal_core", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGroupableOperations", "startingOp", "getNextOps", "bucketFilter", "getNextOps$com_onesignal_core", "internalEnqueue", "queueItem", "addToStore", FirebaseAnalytics.Param.INDEX, "(Lcom/onesignal/core/internal/operations/impl/OperationRepo$OperationQueueItem;ZZLjava/lang/Integer;)V", "loadSavedOperations", "loadSavedOperations$com_onesignal_core", "processQueueForever", "start", "waitForNewOperationAndExecutionInterval", "LoopWaiterMessage", "OperationQueueItem", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class OperationRepo implements IOperationRepo, IStartableService {
    private final ConfigModelStore _configModelStore;
    private final NewRecordsState _newRecordState;
    private final OperationModelStore _operationModelStore;
    private final ITime _time;
    private CoroutineScope coroutineScope;
    private int enqueueIntoBucket;
    private final Map<String, IOperationExecutor> executorsMap;
    private final CompletableDeferred<Unit> initialized;
    private boolean paused;
    private final List<OperationQueueItem> queue;
    private final WaiterWithValue<LoopWaiterMessage> waiter;

    /* compiled from: OperationRepo.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ExecutionResult.values().length];
            iArr[ExecutionResult.SUCCESS.ordinal()] = 1;
            iArr[ExecutionResult.FAIL_UNAUTHORIZED.ordinal()] = 2;
            iArr[ExecutionResult.FAIL_NORETRY.ordinal()] = 3;
            iArr[ExecutionResult.FAIL_CONFLICT.ordinal()] = 4;
            iArr[ExecutionResult.SUCCESS_STARTING_ONLY.ordinal()] = 5;
            iArr[ExecutionResult.FAIL_RETRY.ordinal()] = 6;
            iArr[ExecutionResult.FAIL_PAUSE_OPREPO.ordinal()] = 7;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OperationRepo(List<? extends IOperationExecutor> executors, OperationModelStore _operationModelStore, ConfigModelStore _configModelStore, ITime _time, NewRecordsState _newRecordState) {
        Intrinsics.checkNotNullParameter(executors, "executors");
        Intrinsics.checkNotNullParameter(_operationModelStore, "_operationModelStore");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_newRecordState, "_newRecordState");
        this._operationModelStore = _operationModelStore;
        this._configModelStore = _configModelStore;
        this._time = _time;
        this._newRecordState = _newRecordState;
        this.queue = new ArrayList();
        this.waiter = new WaiterWithValue<>();
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("OpRepo"));
        this.initialized = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (IOperationExecutor iOperationExecutor : executors) {
            Iterator<String> it = iOperationExecutor.getOperations().iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), iOperationExecutor);
            }
        }
        this.executorsMap = linkedHashMap;
    }

    /* compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/onesignal/core/internal/operations/impl/OperationRepo$OperationQueueItem;", "", "operation", "Lcom/onesignal/core/internal/operations/Operation;", "waiter", "Lcom/onesignal/common/threading/WaiterWithValue;", "", "bucket", "", "retries", "(Lcom/onesignal/core/internal/operations/Operation;Lcom/onesignal/common/threading/WaiterWithValue;II)V", "getBucket", "()I", "getOperation", "()Lcom/onesignal/core/internal/operations/Operation;", "getRetries", "setRetries", "(I)V", "getWaiter", "()Lcom/onesignal/common/threading/WaiterWithValue;", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class OperationQueueItem {
        private final int bucket;
        private final Operation operation;
        private int retries;
        private final WaiterWithValue<Boolean> waiter;

        public OperationQueueItem(Operation operation, WaiterWithValue<Boolean> waiterWithValue, int i, int i2) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
            this.waiter = waiterWithValue;
            this.bucket = i;
            this.retries = i2;
        }

        public /* synthetic */ OperationQueueItem(Operation operation, WaiterWithValue waiterWithValue, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(operation, (i3 & 2) != 0 ? null : waiterWithValue, i, (i3 & 8) != 0 ? 0 : i2);
        }

        public final Operation getOperation() {
            return this.operation;
        }

        public final WaiterWithValue<Boolean> getWaiter() {
            return this.waiter;
        }

        public final int getBucket() {
            return this.bucket;
        }

        public final int getRetries() {
            return this.retries;
        }

        public final void setRetries(int i) {
            this.retries = i;
        }

        public String toString() {
            return "bucket:" + this.bucket + ", retries:" + this.retries + ", operation:" + this.operation + '\n';
        }
    }

    /* compiled from: OperationRepo.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/onesignal/core/internal/operations/impl/OperationRepo$LoopWaiterMessage;", "", "force", "", "previousWaitedTime", "", "(ZJ)V", "getForce", "()Z", "getPreviousWaitedTime", "()J", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class LoopWaiterMessage {
        private final boolean force;
        private final long previousWaitedTime;

        public LoopWaiterMessage(boolean z, long j) {
            this.force = z;
            this.previousWaitedTime = j;
        }

        public /* synthetic */ LoopWaiterMessage(boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? 0L : j);
        }

        public final boolean getForce() {
            return this.force;
        }

        public final long getPreviousWaitedTime() {
            return this.previousWaitedTime;
        }
    }

    public final List<OperationQueueItem> getQueue$com_onesignal_core() {
        return this.queue;
    }

    @Override // com.onesignal.core.internal.operations.IOperationRepo
    public Object awaitInitialized(Continuation<? super Unit> continuation) {
        Object await = this.initialized.await(continuation);
        return await == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? await : Unit.INSTANCE;
    }

    private final int getExecuteBucket() {
        int i = this.enqueueIntoBucket;
        if (i == 0) {
            return 0;
        }
        return i - 1;
    }

    @Override // com.onesignal.core.internal.operations.IOperationRepo
    public <T extends Operation> boolean containsInstanceOf(KClass<T> type) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        synchronized (this.queue) {
            List<OperationQueueItem> list = this.queue;
            z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (type.isInstance(((OperationQueueItem) it.next()).getOperation())) {
                        z = true;
                        break;
                    }
                }
            }
        }
        return z;
    }

    @Override // com.onesignal.core.internal.startup.IStartableService
    public void start() {
        this.paused = false;
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new OperationRepo$start$1(this, null), 3, null);
    }

    @Override // com.onesignal.core.internal.operations.IOperationRepo
    public void enqueue(Operation operation, boolean flush) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        Logging.log(LogLevel.DEBUG, "OperationRepo.enqueue(operation: " + operation + ", flush: " + flush + ')');
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID().toString()");
        operation.setId(uuid);
        internalEnqueue$default(this, new OperationQueueItem(operation, null, this.enqueueIntoBucket, 0, 10, null), flush, true, null, 8, null);
    }

    @Override // com.onesignal.core.internal.operations.IOperationRepo
    public Object enqueueAndWait(Operation operation, boolean z, Continuation<? super Boolean> continuation) {
        Logging.log(LogLevel.DEBUG, "OperationRepo.enqueueAndWait(operation: " + operation + ", force: " + z + ')');
        String uuid = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID().toString()");
        operation.setId(uuid);
        WaiterWithValue waiterWithValue = new WaiterWithValue();
        internalEnqueue$default(this, new OperationQueueItem(operation, waiterWithValue, this.enqueueIntoBucket, 0, 8, null), z, true, null, 8, null);
        return waiterWithValue.waitForWake(continuation);
    }

    static /* synthetic */ void internalEnqueue$default(OperationRepo operationRepo, OperationQueueItem operationQueueItem, boolean z, boolean z2, Integer num, int i, Object obj) {
        if ((i & 8) != 0) {
            num = null;
        }
        operationRepo.internalEnqueue(operationQueueItem, z, z2, num);
    }

    private final void internalEnqueue(OperationQueueItem queueItem, boolean flush, boolean addToStore, Integer index) {
        synchronized (this.queue) {
            List<OperationQueueItem> list = this.queue;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((OperationQueueItem) it.next()).getOperation().getId(), queueItem.getOperation().getId())) {
                        Logging.debug$default("OperationRepo: internalEnqueue - operation.id: " + queueItem.getOperation().getId() + " already exists in the queue.", null, 2, null);
                        return;
                    }
                }
            }
            if (index != null) {
                this.queue.add(index.intValue(), queueItem);
                Unit unit = Unit.INSTANCE;
            } else {
                Boolean.valueOf(this.queue.add(queueItem));
            }
            if (addToStore) {
                IModelStore.DefaultImpls.add$default(this._operationModelStore, queueItem.getOperation(), null, 2, null);
            }
            this.waiter.wake(new LoopWaiterMessage(flush, 0L));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b3 -> B:14:0x006c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00be -> B:13:0x00c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object processQueueForever(Continuation<? super Unit> continuation) {
        OperationRepo$processQueueForever$1 operationRepo$processQueueForever$1;
        int i;
        OperationRepo operationRepo;
        long opRepoPostWakeDelay;
        if (continuation instanceof OperationRepo$processQueueForever$1) {
            operationRepo$processQueueForever$1 = (OperationRepo$processQueueForever$1) continuation;
            if ((operationRepo$processQueueForever$1.label & Integer.MIN_VALUE) != 0) {
                operationRepo$processQueueForever$1.label -= Integer.MIN_VALUE;
                Object obj = operationRepo$processQueueForever$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = operationRepo$processQueueForever$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    operationRepo$processQueueForever$1.L$0 = this;
                    operationRepo$processQueueForever$1.label = 1;
                    if (waitForNewOperationAndExecutionInterval(operationRepo$processQueueForever$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    operationRepo = this;
                } else if (i == 1) {
                    operationRepo = (OperationRepo) operationRepo$processQueueForever$1.L$0;
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    operationRepo = (OperationRepo) operationRepo$processQueueForever$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    opRepoPostWakeDelay = operationRepo._configModelStore.getModel().getOpRepoPostWakeDelay();
                    operationRepo$processQueueForever$1.L$0 = operationRepo;
                    operationRepo$processQueueForever$1.label = 3;
                    if (DelayKt.delay(opRepoPostWakeDelay, operationRepo$processQueueForever$1) == coroutine_suspended) {
                    }
                    if (operationRepo.paused) {
                    }
                } else if (i == 3) {
                    operationRepo = (OperationRepo) operationRepo$processQueueForever$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (operationRepo.paused) {
                    }
                } else if (i == 4) {
                    operationRepo = (OperationRepo) operationRepo$processQueueForever$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    operationRepo.enqueueIntoBucket++;
                    if (operationRepo.paused) {
                        Logging.debug$default("OperationRepo is paused", null, 2, null);
                        return Unit.INSTANCE;
                    }
                    List<OperationQueueItem> nextOps$com_onesignal_core = operationRepo.getNextOps$com_onesignal_core(operationRepo.getExecuteBucket());
                    Logging.debug$default("processQueueForever:ops:\n" + nextOps$com_onesignal_core, null, 2, null);
                    if (nextOps$com_onesignal_core != null) {
                        operationRepo$processQueueForever$1.L$0 = operationRepo;
                        operationRepo$processQueueForever$1.label = 2;
                        if (operationRepo.executeOperations$com_onesignal_core(nextOps$com_onesignal_core, operationRepo$processQueueForever$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        opRepoPostWakeDelay = operationRepo._configModelStore.getModel().getOpRepoPostWakeDelay();
                        operationRepo$processQueueForever$1.L$0 = operationRepo;
                        operationRepo$processQueueForever$1.label = 3;
                        if (DelayKt.delay(opRepoPostWakeDelay, operationRepo$processQueueForever$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (operationRepo.paused) {
                        }
                    } else {
                        operationRepo$processQueueForever$1.L$0 = operationRepo;
                        operationRepo$processQueueForever$1.label = 4;
                        if (operationRepo.waitForNewOperationAndExecutionInterval(operationRepo$processQueueForever$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        operationRepo.enqueueIntoBucket++;
                        if (operationRepo.paused) {
                        }
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                operationRepo.enqueueIntoBucket++;
                if (operationRepo.paused) {
                }
            }
        }
        operationRepo$processQueueForever$1 = new OperationRepo$processQueueForever$1(this, continuation);
        Object obj2 = operationRepo$processQueueForever$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = operationRepo$processQueueForever$1.label;
        if (i != 0) {
        }
        operationRepo.enqueueIntoBucket++;
        if (operationRepo.paused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x009f -> B:11:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object waitForNewOperationAndExecutionInterval(Continuation<? super Unit> continuation) {
        OperationRepo$waitForNewOperationAndExecutionInterval$1 operationRepo$waitForNewOperationAndExecutionInterval$1;
        int i;
        Ref.ObjectRef objectRef;
        OperationRepo operationRepo;
        Ref.ObjectRef objectRef2;
        T t;
        long opRepoExecutionInterval;
        Ref.ObjectRef objectRef3;
        OperationRepo operationRepo2;
        if (continuation instanceof OperationRepo$waitForNewOperationAndExecutionInterval$1) {
            operationRepo$waitForNewOperationAndExecutionInterval$1 = (OperationRepo$waitForNewOperationAndExecutionInterval$1) continuation;
            if ((operationRepo$waitForNewOperationAndExecutionInterval$1.label & Integer.MIN_VALUE) != 0) {
                operationRepo$waitForNewOperationAndExecutionInterval$1.label -= Integer.MIN_VALUE;
                Object obj = operationRepo$waitForNewOperationAndExecutionInterval$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = operationRepo$waitForNewOperationAndExecutionInterval$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    objectRef = new Ref.ObjectRef();
                    WaiterWithValue<LoopWaiterMessage> waiterWithValue = this.waiter;
                    operationRepo$waitForNewOperationAndExecutionInterval$1.L$0 = this;
                    operationRepo$waitForNewOperationAndExecutionInterval$1.L$1 = objectRef;
                    operationRepo$waitForNewOperationAndExecutionInterval$1.L$2 = objectRef;
                    operationRepo$waitForNewOperationAndExecutionInterval$1.label = 1;
                    Object waitForWake = waiterWithValue.waitForWake(operationRepo$waitForNewOperationAndExecutionInterval$1);
                    if (waitForWake == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    operationRepo = this;
                    objectRef2 = objectRef;
                    t = waitForWake;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            objectRef3 = (Ref.ObjectRef) operationRepo$waitForNewOperationAndExecutionInterval$1.L$1;
                            operationRepo2 = (OperationRepo) operationRepo$waitForNewOperationAndExecutionInterval$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            Object obj2 = obj;
                            if (obj2 != null) {
                                opRepoExecutionInterval = operationRepo2._configModelStore.getModel().getOpRepoExecutionInterval();
                                if (!((LoopWaiterMessage) objectRef3.element).getForce()) {
                                    OperationRepo$waitForNewOperationAndExecutionInterval$waitedTheFullTime$1 operationRepo$waitForNewOperationAndExecutionInterval$waitedTheFullTime$1 = new OperationRepo$waitForNewOperationAndExecutionInterval$waitedTheFullTime$1(objectRef3, operationRepo2, null);
                                    operationRepo$waitForNewOperationAndExecutionInterval$1.L$0 = operationRepo2;
                                    operationRepo$waitForNewOperationAndExecutionInterval$1.L$1 = objectRef3;
                                    operationRepo$waitForNewOperationAndExecutionInterval$1.L$2 = null;
                                    operationRepo$waitForNewOperationAndExecutionInterval$1.label = 2;
                                    Object withTimeoutOrNull = TimeoutKt.withTimeoutOrNull(opRepoExecutionInterval, operationRepo$waitForNewOperationAndExecutionInterval$waitedTheFullTime$1, operationRepo$waitForNewOperationAndExecutionInterval$1);
                                    obj2 = withTimeoutOrNull;
                                    if (withTimeoutOrNull == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    if (obj2 != null) {
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) operationRepo$waitForNewOperationAndExecutionInterval$1.L$2;
                    objectRef2 = (Ref.ObjectRef) operationRepo$waitForNewOperationAndExecutionInterval$1.L$1;
                    operationRepo = (OperationRepo) operationRepo$waitForNewOperationAndExecutionInterval$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    t = obj;
                }
                objectRef.element = t;
                opRepoExecutionInterval = operationRepo._configModelStore.getModel().getOpRepoExecutionInterval() - ((LoopWaiterMessage) objectRef2.element).getPreviousWaitedTime();
                objectRef3 = objectRef2;
                operationRepo2 = operationRepo;
                if (!((LoopWaiterMessage) objectRef3.element).getForce()) {
                }
                return Unit.INSTANCE;
            }
        }
        operationRepo$waitForNewOperationAndExecutionInterval$1 = new OperationRepo$waitForNewOperationAndExecutionInterval$1(this, continuation);
        Object obj3 = operationRepo$waitForNewOperationAndExecutionInterval$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = operationRepo$waitForNewOperationAndExecutionInterval$1.label;
        if (i != 0) {
        }
        objectRef.element = t;
        opRepoExecutionInterval = operationRepo._configModelStore.getModel().getOpRepoExecutionInterval() - ((LoopWaiterMessage) objectRef2.element).getPreviousWaitedTime();
        objectRef3 = objectRef2;
        operationRepo2 = operationRepo;
        if (!((LoopWaiterMessage) objectRef3.element).getForce()) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(6:5|6|7|(1:(1:(1:(4:12|13|14|15)(2:17|18))(9:19|20|21|22|193|30|31|32|33))(4:176|177|178|179))(4:214|215|216|(5:218|(2:221|219)|222|223|(1:225)(1:226))(2:227|228))|180|(10:182|(2:185|183)|186|187|125|197|(2:200|198)|201|202|(1:204)(3:205|22|193))(4:210|31|32|33)))|233|6|7|(0)(0)|180|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x0043, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x01c5. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02cf A[Catch: all -> 0x03f6, TryCatch #4 {all -> 0x03f6, blocks: (B:32:0x01b4, B:33:0x01c5, B:35:0x0372, B:37:0x0378, B:38:0x037a, B:46:0x03d7, B:50:0x03da, B:51:0x03db, B:52:0x03dc, B:55:0x01ca, B:56:0x01e3, B:64:0x0205, B:68:0x0209, B:69:0x020a, B:70:0x020b, B:71:0x0221, B:84:0x025a, B:88:0x025e, B:89:0x025f, B:90:0x0260, B:92:0x0275, B:93:0x027f, B:94:0x0281, B:113:0x02c9, B:117:0x02cd, B:118:0x02ce, B:119:0x02cf, B:120:0x02ea, B:122:0x02f0, B:124:0x0306, B:125:0x030d, B:127:0x0313, B:130:0x031f, B:135:0x0329, B:136:0x0330, B:138:0x0336, B:140:0x034c, B:141:0x0353, B:143:0x0359, B:150:0x0365, B:58:0x01e4, B:59:0x01f1, B:61:0x01f7, B:63:0x0203, B:40:0x037b, B:41:0x0389, B:43:0x038f, B:45:0x03d5, B:96:0x0282, B:97:0x0290, B:99:0x0296, B:102:0x02a3, B:107:0x02a7, B:108:0x02b5, B:110:0x02bb, B:112:0x02c7, B:73:0x0222, B:74:0x022f, B:76:0x0235, B:78:0x024c, B:80:0x0252, B:83:0x0258), top: B:31:0x01b4, inners: #5, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0329 A[Catch: all -> 0x03f6, TryCatch #4 {all -> 0x03f6, blocks: (B:32:0x01b4, B:33:0x01c5, B:35:0x0372, B:37:0x0378, B:38:0x037a, B:46:0x03d7, B:50:0x03da, B:51:0x03db, B:52:0x03dc, B:55:0x01ca, B:56:0x01e3, B:64:0x0205, B:68:0x0209, B:69:0x020a, B:70:0x020b, B:71:0x0221, B:84:0x025a, B:88:0x025e, B:89:0x025f, B:90:0x0260, B:92:0x0275, B:93:0x027f, B:94:0x0281, B:113:0x02c9, B:117:0x02cd, B:118:0x02ce, B:119:0x02cf, B:120:0x02ea, B:122:0x02f0, B:124:0x0306, B:125:0x030d, B:127:0x0313, B:130:0x031f, B:135:0x0329, B:136:0x0330, B:138:0x0336, B:140:0x034c, B:141:0x0353, B:143:0x0359, B:150:0x0365, B:58:0x01e4, B:59:0x01f1, B:61:0x01f7, B:63:0x0203, B:40:0x037b, B:41:0x0389, B:43:0x038f, B:45:0x03d5, B:96:0x0282, B:97:0x0290, B:99:0x0296, B:102:0x02a3, B:107:0x02a7, B:108:0x02b5, B:110:0x02bb, B:112:0x02c7, B:73:0x0222, B:74:0x022f, B:76:0x0235, B:78:0x024c, B:80:0x0252, B:83:0x0258), top: B:31:0x01b4, inners: #5, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0434 A[LOOP:9: B:155:0x042e->B:157:0x0434, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0104 A[Catch: all -> 0x0043, TryCatch #2 {all -> 0x0043, blocks: (B:13:0x003e, B:180:0x00e3, B:182:0x0104, B:183:0x010b, B:185:0x0111, B:187:0x0123, B:188:0x0125, B:196:0x0149, B:197:0x014a, B:198:0x0158, B:200:0x015e, B:202:0x016a, B:208:0x01b1, B:209:0x01b2, B:190:0x0126, B:191:0x012e, B:193:0x0134, B:195:0x0147), top: B:7:0x002e, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0378 A[Catch: all -> 0x03f6, TryCatch #4 {all -> 0x03f6, blocks: (B:32:0x01b4, B:33:0x01c5, B:35:0x0372, B:37:0x0378, B:38:0x037a, B:46:0x03d7, B:50:0x03da, B:51:0x03db, B:52:0x03dc, B:55:0x01ca, B:56:0x01e3, B:64:0x0205, B:68:0x0209, B:69:0x020a, B:70:0x020b, B:71:0x0221, B:84:0x025a, B:88:0x025e, B:89:0x025f, B:90:0x0260, B:92:0x0275, B:93:0x027f, B:94:0x0281, B:113:0x02c9, B:117:0x02cd, B:118:0x02ce, B:119:0x02cf, B:120:0x02ea, B:122:0x02f0, B:124:0x0306, B:125:0x030d, B:127:0x0313, B:130:0x031f, B:135:0x0329, B:136:0x0330, B:138:0x0336, B:140:0x034c, B:141:0x0353, B:143:0x0359, B:150:0x0365, B:58:0x01e4, B:59:0x01f1, B:61:0x01f7, B:63:0x0203, B:40:0x037b, B:41:0x0389, B:43:0x038f, B:45:0x03d5, B:96:0x0282, B:97:0x0290, B:99:0x0296, B:102:0x02a3, B:107:0x02a7, B:108:0x02b5, B:110:0x02bb, B:112:0x02c7, B:73:0x0222, B:74:0x022f, B:76:0x0235, B:78:0x024c, B:80:0x0252, B:83:0x0258), top: B:31:0x01b4, inners: #5, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03f5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ca A[Catch: all -> 0x03f6, TryCatch #4 {all -> 0x03f6, blocks: (B:32:0x01b4, B:33:0x01c5, B:35:0x0372, B:37:0x0378, B:38:0x037a, B:46:0x03d7, B:50:0x03da, B:51:0x03db, B:52:0x03dc, B:55:0x01ca, B:56:0x01e3, B:64:0x0205, B:68:0x0209, B:69:0x020a, B:70:0x020b, B:71:0x0221, B:84:0x025a, B:88:0x025e, B:89:0x025f, B:90:0x0260, B:92:0x0275, B:93:0x027f, B:94:0x0281, B:113:0x02c9, B:117:0x02cd, B:118:0x02ce, B:119:0x02cf, B:120:0x02ea, B:122:0x02f0, B:124:0x0306, B:125:0x030d, B:127:0x0313, B:130:0x031f, B:135:0x0329, B:136:0x0330, B:138:0x0336, B:140:0x034c, B:141:0x0353, B:143:0x0359, B:150:0x0365, B:58:0x01e4, B:59:0x01f1, B:61:0x01f7, B:63:0x0203, B:40:0x037b, B:41:0x0389, B:43:0x038f, B:45:0x03d5, B:96:0x0282, B:97:0x0290, B:99:0x0296, B:102:0x02a3, B:107:0x02a7, B:108:0x02b5, B:110:0x02bb, B:112:0x02c7, B:73:0x0222, B:74:0x022f, B:76:0x0235, B:78:0x024c, B:80:0x0252, B:83:0x0258), top: B:31:0x01b4, inners: #5, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020b A[Catch: all -> 0x03f6, TryCatch #4 {all -> 0x03f6, blocks: (B:32:0x01b4, B:33:0x01c5, B:35:0x0372, B:37:0x0378, B:38:0x037a, B:46:0x03d7, B:50:0x03da, B:51:0x03db, B:52:0x03dc, B:55:0x01ca, B:56:0x01e3, B:64:0x0205, B:68:0x0209, B:69:0x020a, B:70:0x020b, B:71:0x0221, B:84:0x025a, B:88:0x025e, B:89:0x025f, B:90:0x0260, B:92:0x0275, B:93:0x027f, B:94:0x0281, B:113:0x02c9, B:117:0x02cd, B:118:0x02ce, B:119:0x02cf, B:120:0x02ea, B:122:0x02f0, B:124:0x0306, B:125:0x030d, B:127:0x0313, B:130:0x031f, B:135:0x0329, B:136:0x0330, B:138:0x0336, B:140:0x034c, B:141:0x0353, B:143:0x0359, B:150:0x0365, B:58:0x01e4, B:59:0x01f1, B:61:0x01f7, B:63:0x0203, B:40:0x037b, B:41:0x0389, B:43:0x038f, B:45:0x03d5, B:96:0x0282, B:97:0x0290, B:99:0x0296, B:102:0x02a3, B:107:0x02a7, B:108:0x02b5, B:110:0x02bb, B:112:0x02c7, B:73:0x0222, B:74:0x022f, B:76:0x0235, B:78:0x024c, B:80:0x0252, B:83:0x0258), top: B:31:0x01b4, inners: #5, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0260 A[Catch: all -> 0x03f6, TryCatch #4 {all -> 0x03f6, blocks: (B:32:0x01b4, B:33:0x01c5, B:35:0x0372, B:37:0x0378, B:38:0x037a, B:46:0x03d7, B:50:0x03da, B:51:0x03db, B:52:0x03dc, B:55:0x01ca, B:56:0x01e3, B:64:0x0205, B:68:0x0209, B:69:0x020a, B:70:0x020b, B:71:0x0221, B:84:0x025a, B:88:0x025e, B:89:0x025f, B:90:0x0260, B:92:0x0275, B:93:0x027f, B:94:0x0281, B:113:0x02c9, B:117:0x02cd, B:118:0x02ce, B:119:0x02cf, B:120:0x02ea, B:122:0x02f0, B:124:0x0306, B:125:0x030d, B:127:0x0313, B:130:0x031f, B:135:0x0329, B:136:0x0330, B:138:0x0336, B:140:0x034c, B:141:0x0353, B:143:0x0359, B:150:0x0365, B:58:0x01e4, B:59:0x01f1, B:61:0x01f7, B:63:0x0203, B:40:0x037b, B:41:0x0389, B:43:0x038f, B:45:0x03d5, B:96:0x0282, B:97:0x0290, B:99:0x0296, B:102:0x02a3, B:107:0x02a7, B:108:0x02b5, B:110:0x02bb, B:112:0x02c7, B:73:0x0222, B:74:0x022f, B:76:0x0235, B:78:0x024c, B:80:0x0252, B:83:0x0258), top: B:31:0x01b4, inners: #5, #6, #8, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [com.onesignal.core.internal.operations.impl.OperationRepo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [com.onesignal.core.internal.operations.impl.OperationRepo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.onesignal.core.internal.operations.impl.OperationRepo] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object executeOperations$com_onesignal_core(List<OperationQueueItem> list, Continuation<? super Unit> continuation) {
        OperationRepo$executeOperations$1 operationRepo$executeOperations$1;
        int i;
        List<OperationQueueItem> list2;
        Iterator it;
        Iterator it2;
        ArrayList arrayList;
        OperationQueueItem operationQueueItem;
        ExecutionResponse executionResponse;
        OperationRepo operationRepo;
        long j;
        Ref.IntRef intRef;
        int i2;
        Integer retryAfterSeconds;
        List<OperationQueueItem> list3 = list;
        ?? r3 = "Could not find executor for operation ";
        if (continuation instanceof OperationRepo$executeOperations$1) {
            operationRepo$executeOperations$1 = (OperationRepo$executeOperations$1) continuation;
            if ((operationRepo$executeOperations$1.label & Integer.MIN_VALUE) != 0) {
                operationRepo$executeOperations$1.label -= Integer.MIN_VALUE;
                Object obj = operationRepo$executeOperations$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = operationRepo$executeOperations$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    try {
                        OperationQueueItem operationQueueItem2 = (OperationQueueItem) CollectionsKt.first((List) list);
                        IOperationExecutor iOperationExecutor = this.executorsMap.get(operationQueueItem2.getOperation().getName());
                        if (iOperationExecutor == null) {
                            throw new Exception("Could not find executor for operation " + operationQueueItem2.getOperation().getName());
                        }
                        List<OperationQueueItem> list4 = list3;
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                        Iterator it3 = list4.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(((OperationQueueItem) it3.next()).getOperation());
                        }
                        arrayList = arrayList2;
                        operationRepo$executeOperations$1.L$0 = this;
                        operationRepo$executeOperations$1.L$1 = list3;
                        operationRepo$executeOperations$1.L$2 = operationQueueItem2;
                        operationRepo$executeOperations$1.L$3 = arrayList;
                        operationRepo$executeOperations$1.label = 1;
                        Object execute = iOperationExecutor.execute(arrayList, operationRepo$executeOperations$1);
                        if (execute == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        operationQueueItem = operationQueueItem2;
                        obj = execute;
                        r3 = this;
                    } catch (Throwable th) {
                        th = th;
                        r3 = this;
                        list2 = list3;
                        Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
                        List<OperationQueueItem> list5 = list2;
                        it = list5.iterator();
                        while (it.hasNext()) {
                            IModelStore.DefaultImpls.remove$default(r3._operationModelStore, ((OperationQueueItem) it.next()).getOperation().getId(), null, 2, null);
                        }
                        it2 = list5.iterator();
                        while (it2.hasNext()) {
                            WaiterWithValue<Boolean> waiter = ((OperationQueueItem) it2.next()).getWaiter();
                            if (waiter != null) {
                                waiter.wake(Boxing.boxBoolean(false));
                                Unit unit = Unit.INSTANCE;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        j = operationRepo$executeOperations$1.J$0;
                        executionResponse = (ExecutionResponse) operationRepo$executeOperations$1.L$4;
                        arrayList = (List) operationRepo$executeOperations$1.L$3;
                        operationQueueItem = (OperationQueueItem) operationRepo$executeOperations$1.L$2;
                        list2 = (List) operationRepo$executeOperations$1.L$1;
                        operationRepo = (OperationRepo) operationRepo$executeOperations$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            synchronized (operationRepo.queue) {
                                if (!operationRepo.queue.isEmpty()) {
                                    operationRepo.waiter.wake(new LoopWaiterMessage(false, j));
                                }
                                Unit unit2 = Unit.INSTANCE;
                            }
                            r3 = operationRepo;
                            try {
                                intRef = new Ref.IntRef();
                            } catch (Throwable th2) {
                                th = th2;
                                Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
                                List<OperationQueueItem> list52 = list2;
                                it = list52.iterator();
                                while (it.hasNext()) {
                                }
                                it2 = list52.iterator();
                                while (it2.hasNext()) {
                                }
                                return Unit.INSTANCE;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = operationRepo;
                            Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
                            List<OperationQueueItem> list522 = list2;
                            it = list522.iterator();
                            while (it.hasNext()) {
                            }
                            it2 = list522.iterator();
                            while (it2.hasNext()) {
                            }
                            return Unit.INSTANCE;
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[executionResponse.getResult().ordinal()]) {
                            case 1:
                                Iterator it4 = list2.iterator();
                                while (it4.hasNext()) {
                                    IModelStore.DefaultImpls.remove$default(r3._operationModelStore, ((OperationQueueItem) it4.next()).getOperation().getId(), null, 2, null);
                                }
                                Iterator it5 = list2.iterator();
                                while (it5.hasNext()) {
                                    WaiterWithValue<Boolean> waiter2 = ((OperationQueueItem) it5.next()).getWaiter();
                                    if (waiter2 != null) {
                                        waiter2.wake(Boxing.boxBoolean(true));
                                        Unit unit3 = Unit.INSTANCE;
                                    }
                                }
                                if (executionResponse.getOperations() != null) {
                                    synchronized (r3.queue) {
                                        for (Operation operation : CollectionsKt.reversed(executionResponse.getOperations())) {
                                            String uuid = UUID.randomUUID().toString();
                                            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID().toString()");
                                            operation.setId(uuid);
                                            OperationQueueItem operationQueueItem3 = new OperationQueueItem(operation, null, 0, 0, 10, null);
                                            r3.queue.add(0, operationQueueItem3);
                                            IModelStore.DefaultImpls.add$default(r3._operationModelStore, 0, operationQueueItem3.getOperation(), null, 4, null);
                                        }
                                        Unit unit4 = Unit.INSTANCE;
                                    }
                                }
                                i2 = intRef.element;
                                retryAfterSeconds = executionResponse.getRetryAfterSeconds();
                                operationRepo$executeOperations$1.L$0 = r3;
                                operationRepo$executeOperations$1.L$1 = list2;
                                operationRepo$executeOperations$1.L$2 = null;
                                operationRepo$executeOperations$1.L$3 = null;
                                operationRepo$executeOperations$1.L$4 = null;
                                operationRepo$executeOperations$1.label = 3;
                                if (r3.delayBeforeNextExecution(i2, retryAfterSeconds, operationRepo$executeOperations$1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            case 2:
                            case 3:
                            case 4:
                                Logging.error$default("Operation execution failed without retry: " + arrayList, null, 2, null);
                                Iterator it6 = list2.iterator();
                                while (it6.hasNext()) {
                                    IModelStore.DefaultImpls.remove$default(r3._operationModelStore, ((OperationQueueItem) it6.next()).getOperation().getId(), null, 2, null);
                                }
                                Iterator it7 = list2.iterator();
                                while (it7.hasNext()) {
                                    WaiterWithValue<Boolean> waiter3 = ((OperationQueueItem) it7.next()).getWaiter();
                                    if (waiter3 != null) {
                                        waiter3.wake(Boxing.boxBoolean(false));
                                        Unit unit5 = Unit.INSTANCE;
                                    }
                                }
                                if (executionResponse.getOperations() != null) {
                                }
                                i2 = intRef.element;
                                retryAfterSeconds = executionResponse.getRetryAfterSeconds();
                                operationRepo$executeOperations$1.L$0 = r3;
                                operationRepo$executeOperations$1.L$1 = list2;
                                operationRepo$executeOperations$1.L$2 = null;
                                operationRepo$executeOperations$1.L$3 = null;
                                operationRepo$executeOperations$1.L$4 = null;
                                operationRepo$executeOperations$1.label = 3;
                                if (r3.delayBeforeNextExecution(i2, retryAfterSeconds, operationRepo$executeOperations$1) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            case 5:
                                IModelStore.DefaultImpls.remove$default(r3._operationModelStore, operationQueueItem.getOperation().getId(), null, 2, null);
                                WaiterWithValue<Boolean> waiter4 = operationQueueItem.getWaiter();
                                if (waiter4 != null) {
                                    waiter4.wake(Boxing.boxBoolean(true));
                                    Unit unit6 = Unit.INSTANCE;
                                }
                                synchronized (r3.queue) {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj2 : list2) {
                                        if (!Intrinsics.areEqual((OperationQueueItem) obj2, operationQueueItem)) {
                                            arrayList3.add(obj2);
                                        }
                                    }
                                    Iterator it8 = CollectionsKt.reversed(arrayList3).iterator();
                                    while (it8.hasNext()) {
                                        r3.queue.add(0, (OperationQueueItem) it8.next());
                                    }
                                    Unit unit7 = Unit.INSTANCE;
                                }
                                if (executionResponse.getOperations() != null) {
                                }
                                i2 = intRef.element;
                                retryAfterSeconds = executionResponse.getRetryAfterSeconds();
                                operationRepo$executeOperations$1.L$0 = r3;
                                operationRepo$executeOperations$1.L$1 = list2;
                                operationRepo$executeOperations$1.L$2 = null;
                                operationRepo$executeOperations$1.L$3 = null;
                                operationRepo$executeOperations$1.L$4 = null;
                                operationRepo$executeOperations$1.label = 3;
                                if (r3.delayBeforeNextExecution(i2, retryAfterSeconds, operationRepo$executeOperations$1) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            case 6:
                                Logging.error$default("Operation execution failed, retrying: " + arrayList, null, 2, null);
                                synchronized (r3.queue) {
                                    for (OperationQueueItem operationQueueItem4 : CollectionsKt.reversed(list2)) {
                                        operationQueueItem4.setRetries(operationQueueItem4.getRetries() + 1);
                                        if (operationQueueItem4.getRetries() > intRef.element) {
                                            intRef.element = operationQueueItem4.getRetries();
                                        }
                                        r3.queue.add(0, operationQueueItem4);
                                    }
                                    Unit unit8 = Unit.INSTANCE;
                                }
                                if (executionResponse.getOperations() != null) {
                                }
                                i2 = intRef.element;
                                retryAfterSeconds = executionResponse.getRetryAfterSeconds();
                                operationRepo$executeOperations$1.L$0 = r3;
                                operationRepo$executeOperations$1.L$1 = list2;
                                operationRepo$executeOperations$1.L$2 = null;
                                operationRepo$executeOperations$1.L$3 = null;
                                operationRepo$executeOperations$1.L$4 = null;
                                operationRepo$executeOperations$1.label = 3;
                                if (r3.delayBeforeNextExecution(i2, retryAfterSeconds, operationRepo$executeOperations$1) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            case 7:
                                Logging.error$default("Operation execution failed with eventual retry, pausing the operation repo: " + arrayList, null, 2, null);
                                r3.paused = true;
                                synchronized (r3.queue) {
                                    Iterator it9 = CollectionsKt.reversed(list2).iterator();
                                    while (it9.hasNext()) {
                                        r3.queue.add(0, (OperationQueueItem) it9.next());
                                    }
                                    Unit unit9 = Unit.INSTANCE;
                                }
                                if (executionResponse.getOperations() != null) {
                                }
                                i2 = intRef.element;
                                retryAfterSeconds = executionResponse.getRetryAfterSeconds();
                                operationRepo$executeOperations$1.L$0 = r3;
                                operationRepo$executeOperations$1.L$1 = list2;
                                operationRepo$executeOperations$1.L$2 = null;
                                operationRepo$executeOperations$1.L$3 = null;
                                operationRepo$executeOperations$1.L$4 = null;
                                operationRepo$executeOperations$1.label = 3;
                                if (r3.delayBeforeNextExecution(i2, retryAfterSeconds, operationRepo$executeOperations$1) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            default:
                                if (executionResponse.getOperations() != null) {
                                }
                                i2 = intRef.element;
                                retryAfterSeconds = executionResponse.getRetryAfterSeconds();
                                operationRepo$executeOperations$1.L$0 = r3;
                                operationRepo$executeOperations$1.L$1 = list2;
                                operationRepo$executeOperations$1.L$2 = null;
                                operationRepo$executeOperations$1.L$3 = null;
                                operationRepo$executeOperations$1.L$4 = null;
                                operationRepo$executeOperations$1.label = 3;
                                if (r3.delayBeforeNextExecution(i2, retryAfterSeconds, operationRepo$executeOperations$1) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                        }
                    }
                    List<? extends Operation> list6 = (List) operationRepo$executeOperations$1.L$3;
                    OperationQueueItem operationQueueItem5 = (OperationQueueItem) operationRepo$executeOperations$1.L$2;
                    List<OperationQueueItem> list7 = (List) operationRepo$executeOperations$1.L$1;
                    OperationRepo operationRepo2 = (OperationRepo) operationRepo$executeOperations$1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        operationQueueItem = operationQueueItem5;
                        r3 = operationRepo2;
                        arrayList = list6;
                        list3 = list7;
                    } catch (Throwable th4) {
                        th = th4;
                        list2 = list7;
                        r3 = operationRepo2;
                        Logging.log(LogLevel.ERROR, "Error attempting to execute operation: " + list2, th);
                        List<OperationQueueItem> list5222 = list2;
                        it = list5222.iterator();
                        while (it.hasNext()) {
                        }
                        it2 = list5222.iterator();
                        while (it2.hasNext()) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                executionResponse = (ExecutionResponse) obj;
                Logging.debug$default("OperationRepo: execute response = " + executionResponse.getResult(), null, 2, null);
                if (executionResponse.getIdTranslations() == null) {
                    Iterator it10 = list3.iterator();
                    while (it10.hasNext()) {
                        ((OperationQueueItem) it10.next()).getOperation().translateIds(executionResponse.getIdTranslations());
                    }
                    synchronized (r3.queue) {
                        Iterator it11 = r3.queue.iterator();
                        while (it11.hasNext()) {
                            ((OperationQueueItem) it11.next()).getOperation().translateIds(executionResponse.getIdTranslations());
                        }
                        Unit unit10 = Unit.INSTANCE;
                    }
                    Iterator it12 = executionResponse.getIdTranslations().values().iterator();
                    while (it12.hasNext()) {
                        r3._newRecordState.add((String) it12.next());
                    }
                    long opRepoPostCreateDelay = r3._configModelStore.getModel().getOpRepoPostCreateDelay();
                    operationRepo$executeOperations$1.L$0 = r3;
                    operationRepo$executeOperations$1.L$1 = list3;
                    operationRepo$executeOperations$1.L$2 = operationQueueItem;
                    operationRepo$executeOperations$1.L$3 = arrayList;
                    operationRepo$executeOperations$1.L$4 = executionResponse;
                    operationRepo$executeOperations$1.J$0 = opRepoPostCreateDelay;
                    operationRepo$executeOperations$1.label = 2;
                    if (DelayKt.delay(opRepoPostCreateDelay, operationRepo$executeOperations$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list2 = list3;
                    operationRepo = r3;
                    j = opRepoPostCreateDelay;
                    synchronized (operationRepo.queue) {
                    }
                } else {
                    list2 = list3;
                    r3 = r3;
                    intRef = new Ref.IntRef();
                    switch (WhenMappings.$EnumSwitchMapping$0[executionResponse.getResult().ordinal()]) {
                    }
                }
            }
        }
        operationRepo$executeOperations$1 = new OperationRepo$executeOperations$1(this, continuation);
        Object obj3 = operationRepo$executeOperations$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = operationRepo$executeOperations$1.label;
        if (i != 0) {
        }
        executionResponse = (ExecutionResponse) obj3;
        Logging.debug$default("OperationRepo: execute response = " + executionResponse.getResult(), null, 2, null);
        if (executionResponse.getIdTranslations() == null) {
        }
    }

    public final Object delayBeforeNextExecution(int i, Integer num, Continuation<? super Unit> continuation) {
        Logging.debug$default("retryAfterSeconds: " + num, null, 2, null);
        long max = Math.max(i * this._configModelStore.getModel().getOpRepoDefaultFailRetryBackoff(), (num != null ? num.intValue() : 0L) * 1000);
        if (max < 1) {
            return Unit.INSTANCE;
        }
        Logging.error$default("Operations being delay for: " + max + " ms", null, 2, null);
        Object delay = DelayKt.delay(max, continuation);
        return delay == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? delay : Unit.INSTANCE;
    }

    public final List<OperationQueueItem> getNextOps$com_onesignal_core(int bucketFilter) {
        List<OperationQueueItem> list;
        Object obj;
        synchronized (this.queue) {
            Iterator<T> it = this.queue.iterator();
            while (true) {
                list = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                OperationQueueItem operationQueueItem = (OperationQueueItem) obj;
                if (operationQueueItem.getOperation().getCanStartExecute() && this._newRecordState.canAccess(operationQueueItem.getOperation().getApplyToRecordId()) && operationQueueItem.getBucket() <= bucketFilter) {
                    break;
                }
            }
            OperationQueueItem operationQueueItem2 = (OperationQueueItem) obj;
            if (operationQueueItem2 != null) {
                this.queue.remove(operationQueueItem2);
                list = getGroupableOperations(operationQueueItem2);
            }
        }
        return list;
    }

    private final List<OperationQueueItem> getGroupableOperations(OperationQueueItem startingOp) {
        String modifyComparisonKey;
        String modifyComparisonKey2;
        List<OperationQueueItem> mutableListOf = CollectionsKt.mutableListOf(startingOp);
        if (startingOp.getOperation().getGroupComparisonType() == GroupComparisonType.NONE) {
            return mutableListOf;
        }
        if (startingOp.getOperation().getGroupComparisonType() == GroupComparisonType.CREATE) {
            modifyComparisonKey = startingOp.getOperation().getCreateComparisonKey();
        } else {
            modifyComparisonKey = startingOp.getOperation().getModifyComparisonKey();
        }
        for (OperationQueueItem operationQueueItem : CollectionsKt.toList(this.queue)) {
            if (startingOp.getOperation().getGroupComparisonType() == GroupComparisonType.CREATE) {
                modifyComparisonKey2 = operationQueueItem.getOperation().getCreateComparisonKey();
            } else {
                modifyComparisonKey2 = operationQueueItem.getOperation().getModifyComparisonKey();
            }
            if (Intrinsics.areEqual(modifyComparisonKey2, "") && Intrinsics.areEqual(modifyComparisonKey, "")) {
                throw new Exception("Both comparison keys can not be blank!");
            }
            if (this._newRecordState.canAccess(operationQueueItem.getOperation().getApplyToRecordId()) && Intrinsics.areEqual(modifyComparisonKey2, modifyComparisonKey)) {
                this.queue.remove(operationQueueItem);
                mutableListOf.add(operationQueueItem);
            }
        }
        return mutableListOf;
    }

    public final void loadSavedOperations$com_onesignal_core() {
        this._operationModelStore.loadOperations();
        Iterator it = CollectionsKt.reversed(this._operationModelStore.list()).iterator();
        while (it.hasNext()) {
            internalEnqueue(new OperationQueueItem((Operation) it.next(), null, this.enqueueIntoBucket, 0, 10, null), false, false, 0);
        }
        this.initialized.complete(Unit.INSTANCE);
    }
}
