package kotlinx.coroutines.scheduling;

import Ae.g;
import Ae.h;
import Ae.i;
import Ae.k;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.J;
import p395ye.C;
import p395ye.x;

/* JADX INFO: compiled from: CoroutineScheduler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0003IJKB+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\"\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0018R\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J\u0012\u0010\u001b\u001a\u00020\u00102\n\u0010\u0017\u001a\u00060\u0018R\u00020\u0000J\u000e\u0010\u001c\u001a\b\u0018\u00010\u0018R\u00020\u0000H\u0002J\u0014\u0010\u001d\u001a\u00020\u00042\n\u0010\u0017\u001a\u00060\u0018R\u00020\u0000H\u0002J\u0011\u0010!\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0007H\u0082\bJ\u0011\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0007H\u0082\bJ\u0011\u0010$\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0007H\u0086\bJ\t\u0010(\u001a\u00020\u0004H\u0082\bJ\t\u0010)\u001a\u00020\u0004H\u0082\bJ\t\u0010*\u001a\u00020\u0007H\u0082\bJ\t\u0010+\u001a\u00020\u0016H\u0082\bJ\t\u0010,\u001a\u00020\u0010H\u0082\bJ\t\u0010-\u001a\u00020\u0007H\u0082\bJ\u0014\u00102\u001a\u00020\u00162\n\u00103\u001a\u000604j\u0002`5H\u0016J\b\u00106\u001a\u00020\u0016H\u0016J\u000e\u00107\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u0007J*\u00109\u001a\u00020\u00162\n\u0010:\u001a\u000604j\u0002`52\f\b\u0002\u0010;\u001a\u00060\u0010j\u0002`<2\b\b\u0002\u0010=\u001a\u00020\u0010J\u001e\u0010>\u001a\u00020\u00122\n\u0010:\u001a\u000604j\u0002`52\n\u0010;\u001a\u00060\u0010j\u0002`<J\u0010\u0010?\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\u0007H\u0002J\u0006\u0010A\u001a\u00020\u0016J\u0012\u0010B\u001a\u00020\u00102\b\b\u0002\u0010&\u001a\u00020\u0007H\u0002J\b\u0010C\u001a\u00020\u0010H\u0002J\b\u0010D\u001a\u00020\u0004H\u0002J$\u0010E\u001a\u0004\u0018\u00010\u0012*\b\u0018\u00010\u0018R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0010H\u0002J\u000e\u0010F\u001a\b\u0018\u00010\u0018R\u00020\u0000H\u0002J\b\u0010G\u001a\u00020\tH\u0016J\u000e\u0010H\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\t\u0010\u0013\u001a\u00020\u0014X\u0082\u0004R\u001a\u0010\u001e\u001a\f\u0012\b\u0012\u00060\u0018R\u00020\u00000\u001f8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\t\u0010 \u001a\u00020\u0014X\u0082\u0004R\u0015\u0010!\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0015\u0010$\u001a\u00020\u00048Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#R\t\u0010.\u001a\u00020/X\u0082\u0004R\u0011\u00100\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u0006L"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "corePoolSize", "", "maxPoolSize", "idleWorkerKeepAliveNs", "", "schedulerName", "", "<init>", "(IIJLjava/lang/String;)V", "globalCpuQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalBlockingQueue", "addToGlobalQueue", "", "task", "Lkotlinx/coroutines/scheduling/Task;", "parkedWorkersStack", "Lkotlinx/atomicfu/AtomicLong;", "parkedWorkersStackTopUpdate", "", "worker", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "oldIndex", "newIndex", "parkedWorkersStackPush", "parkedWorkersStackPop", "parkedWorkersStackNextIndex", "workers", "Lkotlinx/coroutines/internal/ResizableAtomicArray;", "controlState", "createdWorkers", "getCreatedWorkers", "()I", "availableCpuPermits", "getAvailableCpuPermits", "state", "blockingTasks", "incrementCreatedWorkers", "decrementCreatedWorkers", "incrementBlockingTasks", "decrementBlockingTasks", "tryAcquireCpuPermit", "releaseCpuPermit", "_isTerminated", "Lkotlinx/atomicfu/AtomicBoolean;", "isTerminated", "()Z", "execute", "command", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "close", "shutdown", "timeout", "dispatch", "block", "taskContext", "Lkotlinx/coroutines/scheduling/TaskContext;", "fair", "createTask", "signalBlockingWork", "stateSnapshot", "signalCpuWork", "tryCreateWorker", "tryUnpark", "createNewWorker", "submitToLocalQueue", "currentWorker", "toString", "runSafely", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CoroutineScheduler implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f32983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f32984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f32985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final C f32986k;
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f32989c;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f32990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Ae.c f32991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Ae.c f32992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final x<c> f32993g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "<init>", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<WorkerState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "<init>", "()V", "NOT_IN_STACK", "Lkotlinx/coroutines/internal/Symbol;", "PARKED", "", "CLAIMED", "TERMINATED", "BLOCKING_SHIFT", "CREATED_MASK", "", "BLOCKING_MASK", "CPU_PERMITS_SHIFT", "CPU_PERMITS_MASK", "MIN_SUPPORTED_POOL_SIZE", "MAX_SUPPORTED_POOL_SIZE", "PARKED_INDEX_MASK", "PARKED_VERSION_MASK", "PARKED_VERSION_INC", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32994a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f32994a = iArr;
        }
    }

    /* JADX INFO: compiled from: CoroutineScheduler.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\b\u0010#\u001a\u00020$H\u0002J\u000e\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0016J\b\u0010'\u001a\u00020(H\u0016J\b\u0010*\u001a\u00020(H\u0002J\u0006\u0010+\u001a\u00020$J\b\u0010,\u001a\u00020(H\u0002J\b\u0010-\u001a\u00020$H\u0002J\u0010\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020\u0014H\u0002J\u000e\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005J\b\u00102\u001a\u00020(H\u0002J\b\u00103\u001a\u00020(H\u0002J\u0010\u00104\u001a\u0004\u0018\u00010\u00142\u0006\u0010)\u001a\u00020$J\n\u00105\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u00106\u001a\u0004\u0018\u00010\u00142\u0006\u00107\u001a\u00020$H\u0002J\n\u00108\u001a\u0004\u0018\u00010\u0014H\u0002J\u0016\u00109\u001a\u0004\u0018\u00010\u00142\n\u0010:\u001a\u00060\u0005j\u0002`;H\u0002R$\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\r8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010)\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Ljava/lang/Thread;", "<init>", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "index", "", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "indexInArray", "getIndexInArray", "()I", "setIndexInArray", "(I)V", "scheduler", "Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "localQueue", "Lkotlinx/coroutines/scheduling/WorkQueue;", "stolenTask", "Lkotlin/jvm/internal/Ref$ObjectRef;", "Lkotlinx/coroutines/scheduling/Task;", "state", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "workerCtl", "Lkotlinx/atomicfu/AtomicInt;", "terminationDeadline", "", "nextParkedWorker", "", "getNextParkedWorker", "()Ljava/lang/Object;", "setNextParkedWorker", "(Ljava/lang/Object;)V", "minDelayUntilStealableTaskNs", "rngState", "tryAcquireCpuPermit", "", "tryReleaseCpu", "newState", "run", "", "mayHaveLocalTasks", "runWorker", "isIo", "tryPark", "inStack", "executeTask", "task", "nextInt", "upperBound", "park", "tryTerminateWorker", "findTask", "findBlockingTask", "findAnyTask", "scanLocalQueue", "pollGlobalQueues", "trySteal", "stealingMode", "Lkotlinx/coroutines/scheduling/StealingMode;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class c extends Thread {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f32995i = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final k f32996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final I<g> f32997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public WorkerState f32998c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f32999d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f33000e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f33001f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f33002g;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.this.getClass().getClassLoader());
            this.f32996a = new k();
            this.f32997b = new I<>();
            this.f32998c = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f32986k;
            int iNanoTime = (int) System.nanoTime();
            this.f33001f = iNanoTime == 0 ? 42 : iNanoTime;
        }

        public c(CoroutineScheduler coroutineScheduler, int i10) {
            this();
            f(i10);
        }

        @Nullable
        public final g a(boolean z10) {
            g gVarE;
            g gVarE2;
            CoroutineScheduler coroutineScheduler;
            long j10;
            WorkerState workerState = this.f32998c;
            WorkerState workerState2 = WorkerState.CPU_ACQUIRED;
            g gVar = null;
            k kVar = this.f32996a;
            CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
            if (workerState != workerState2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.f32984i;
                do {
                    coroutineScheduler = CoroutineScheduler.this;
                    j10 = atomicLongFieldUpdater.get(coroutineScheduler);
                    if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                        kVar.getClass();
                        loop1: while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f201b;
                            g gVar2 = (g) atomicReferenceFieldUpdater.get(kVar);
                            if (gVar2 == null || !gVar2.f192b) {
                                int i10 = k.f203d.get(kVar);
                                int i11 = k.f202c.get(kVar);
                                while (i10 != i11 && k.f204e.get(kVar) != 0) {
                                    i11--;
                                    g gVarC = kVar.c(i11, true);
                                    if (gVarC != null) {
                                        gVar = gVarC;
                                        break;
                                    }
                                }
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(kVar, gVar2, null)) {
                                    gVar = gVar2;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(kVar) == gVar2);
                        }
                        if (gVar != null) {
                            return gVar;
                        }
                        g gVarD = coroutineScheduler2.f32992f.d();
                        return gVarD == null ? i(1) : gVarD;
                    }
                } while (!CoroutineScheduler.f32984i.compareAndSet(coroutineScheduler, j10, j10 - 4398046511104L));
                this.f32998c = WorkerState.CPU_ACQUIRED;
            }
            if (z10) {
                boolean z11 = d(coroutineScheduler2.f32987a * 2) == 0;
                if (z11 && (gVarE2 = e()) != null) {
                    return gVarE2;
                }
                kVar.getClass();
                g gVarB = (g) k.f201b.getAndSet(kVar, null);
                if (gVarB == null) {
                    gVarB = kVar.b();
                }
                if (gVarB != null) {
                    return gVarB;
                }
                if (!z11 && (gVarE = e()) != null) {
                    return gVarE;
                }
            } else {
                g gVarE3 = e();
                if (gVarE3 != null) {
                    return gVarE3;
                }
            }
            return i(3);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIndexInArray() {
            return this.indexInArray;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        public final int d(int i10) {
            int i11 = this.f33001f;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f33001f = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
        }

        public final g e() {
            int iD = d(2);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            if (iD == 0) {
                g gVarD = coroutineScheduler.f32991e.d();
                return gVarD != null ? gVarD : coroutineScheduler.f32992f.d();
            }
            g gVarD2 = coroutineScheduler.f32992f.d();
            return gVarD2 != null ? gVarD2 : coroutineScheduler.f32991e.d();
        }

        public final void f(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(CoroutineScheduler.this.f32990d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void g(@Nullable Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(@NotNull WorkerState workerState) {
            WorkerState workerState2 = this.f32998c;
            boolean z10 = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z10) {
                CoroutineScheduler.f32984i.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f32998c = workerState;
            }
            return z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1, types: [Ae.g, T, java.lang.Object] */
        public final g i(int i10) {
            T tB;
            long j10;
            long j11;
            AtomicLongFieldUpdater atomicLongFieldUpdater = CoroutineScheduler.f32984i;
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            int i11 = (int) (atomicLongFieldUpdater.get(coroutineScheduler) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iD = d(i11);
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iD++;
                if (iD > i11) {
                    iD = 1;
                }
                c cVarB = coroutineScheduler.f32993g.b(iD);
                if (cVarB != null && cVarB != this) {
                    k kVar = cVarB.f32996a;
                    kVar.getClass();
                    if (i10 != 3) {
                        boolean z10 = i10 == 1;
                        int i13 = k.f203d.get(kVar);
                        int i14 = k.f202c.get(kVar);
                        while (true) {
                            if (i13 == i14 || (z10 && k.f204e.get(kVar) == 0)) {
                                tB = 0;
                                break;
                            }
                            int i15 = i13 + 1;
                            g gVarC = kVar.c(i13, z10);
                            if (gVarC != null) {
                                tB = gVarC;
                                break;
                            }
                            i13 = i15;
                        }
                    } else {
                        tB = kVar.b();
                    }
                    I<g> i16 = this.f32997b;
                    if (tB != 0) {
                        i16.f31220a = tB;
                        j11 = -1;
                    } else {
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f201b;
                            ?? r13 = (g) atomicReferenceFieldUpdater.get(kVar);
                            j10 = -2;
                            if (r13 == 0) {
                                break;
                            }
                            if (((r13.f192b ? 1 : 2) & i10) == 0) {
                                break;
                            }
                            i.f199f.getClass();
                            long jNanoTime = System.nanoTime() - r13.f191a;
                            long j12 = i.f195b;
                            if (jNanoTime < j12) {
                                j10 = j12 - jNanoTime;
                                break;
                            }
                            do {
                                if (atomicReferenceFieldUpdater.compareAndSet(kVar, r13, null)) {
                                    i16.f31220a = r13;
                                    j10 = -1;
                                    break;
                                }
                            } while (atomicReferenceFieldUpdater.get(kVar) == r13);
                        }
                        j11 = j10;
                    }
                    if (j11 == -1) {
                        g gVar = i16.f31220a;
                        i16.f31220a = null;
                        return gVar;
                    }
                    if (j11 > 0) {
                        jMin = Math.min(jMin, j11);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f33000e = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            boolean z10;
            AtomicLongFieldUpdater atomicLongFieldUpdater;
            long j10;
            int i10;
            boolean z11 = false;
            loop0: while (true) {
                boolean z12 = z11;
                while (true) {
                    CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                    coroutineScheduler.getClass();
                    if (CoroutineScheduler.f32985j.get(coroutineScheduler) != 1) {
                        WorkerState workerState = this.f32998c;
                        WorkerState workerState2 = WorkerState.TERMINATED;
                        if (workerState == workerState2) {
                            break loop0;
                        }
                        g gVarA = a(this.f33002g);
                        if (gVarA != null) {
                            this.f33000e = 0L;
                            this.f32999d = 0L;
                            if (this.f32998c == WorkerState.PARKING) {
                                this.f32998c = WorkerState.BLOCKING;
                            }
                            boolean z13 = gVarA.f192b;
                            CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
                            if (!z13) {
                                coroutineScheduler2.getClass();
                                try {
                                    gVarA.run();
                                    break;
                                } catch (Throwable th) {
                                    Thread threadCurrentThread = Thread.currentThread();
                                    threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                    break;
                                }
                            }
                            if (h(WorkerState.BLOCKING) && !coroutineScheduler2.l() && !coroutineScheduler2.k(CoroutineScheduler.f32984i.get(coroutineScheduler2))) {
                                coroutineScheduler2.l();
                            }
                            coroutineScheduler2.getClass();
                            try {
                                gVarA.run();
                            } catch (Throwable th2) {
                                Thread threadCurrentThread2 = Thread.currentThread();
                                threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                            }
                            CoroutineScheduler.f32984i.addAndGet(coroutineScheduler2, -2097152L);
                            if (this.f32998c == workerState2) {
                                break;
                            }
                            this.f32998c = WorkerState.DORMANT;
                            break;
                        }
                        this.f33002g = z11;
                        if (this.f33000e == 0) {
                            Object obj = this.nextParkedWorker;
                            C c10 = CoroutineScheduler.f32986k;
                            if (obj != c10 ? true : z11) {
                                f32995i.set(this, -1);
                                while (this.nextParkedWorker != CoroutineScheduler.f32986k) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f32995i;
                                    if (atomicIntegerFieldUpdater.get(this) != -1) {
                                        break;
                                    }
                                    CoroutineScheduler coroutineScheduler3 = CoroutineScheduler.this;
                                    coroutineScheduler3.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = CoroutineScheduler.f32985j;
                                    if (atomicIntegerFieldUpdater2.get(coroutineScheduler3) == 1) {
                                        break;
                                    }
                                    WorkerState workerState3 = this.f32998c;
                                    WorkerState workerState4 = WorkerState.TERMINATED;
                                    if (workerState3 == workerState4) {
                                        break;
                                    }
                                    h(WorkerState.PARKING);
                                    Thread.interrupted();
                                    if (this.f32999d == 0) {
                                        this.f32999d = System.nanoTime() + CoroutineScheduler.this.f32989c;
                                    }
                                    LockSupport.parkNanos(CoroutineScheduler.this.f32989c);
                                    if (System.nanoTime() - this.f32999d >= 0) {
                                        this.f32999d = 0L;
                                        CoroutineScheduler coroutineScheduler4 = CoroutineScheduler.this;
                                        synchronized (coroutineScheduler4.f32993g) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater2.get(coroutineScheduler4) == 1)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = CoroutineScheduler.f32984i;
                                                    if (((int) (atomicLongFieldUpdater2.get(coroutineScheduler4) & 2097151)) > coroutineScheduler4.f32987a && atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i11 = this.indexInArray;
                                                        z10 = false;
                                                        f(0);
                                                        coroutineScheduler4.j(this, i11, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(coroutineScheduler4) & 2097151);
                                                        if (andDecrement != i11) {
                                                            c cVarB = coroutineScheduler4.f32993g.b(andDecrement);
                                                            Intrinsics.c(cVarB);
                                                            c cVar = cVarB;
                                                            coroutineScheduler4.f32993g.c(i11, cVar);
                                                            cVar.f(i11);
                                                            coroutineScheduler4.j(cVar, andDecrement, i11);
                                                        }
                                                        coroutineScheduler4.f32993g.c(andDecrement, null);
                                                        Unit unit = Unit.f31176a;
                                                        this.f32998c = workerState4;
                                                    }
                                                }
                                                z10 = false;
                                            } catch (Throwable th3) {
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        z10 = false;
                                    }
                                    z11 = z10;
                                }
                            } else {
                                CoroutineScheduler coroutineScheduler5 = CoroutineScheduler.this;
                                coroutineScheduler5.getClass();
                                if (this.nextParkedWorker == c10) {
                                    do {
                                        atomicLongFieldUpdater = CoroutineScheduler.f32983h;
                                        j10 = atomicLongFieldUpdater.get(coroutineScheduler5);
                                        i10 = this.indexInArray;
                                        this.nextParkedWorker = coroutineScheduler5.f32993g.b((int) (j10 & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(coroutineScheduler5, j10, ((2097152 + j10) & (-2097152)) | ((long) i10)));
                                }
                            }
                            z11 = z11;
                        } else {
                            if (z12) {
                                h(WorkerState.PARKING);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f33000e);
                                this.f33000e = 0L;
                                break;
                            }
                            z12 = true;
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            h(WorkerState.TERMINATED);
        }
    }

    static {
        new a(null);
        f32983h = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack$volatile");
        f32984i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState$volatile");
        f32985j = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated$volatile");
        f32986k = new C("NOT_IN_STACK");
    }

    public CoroutineScheduler(int i10, int i11, long j10, @NotNull String str) {
        this.f32987a = i10;
        this.f32988b = i11;
        this.f32989c = j10;
        this.f32990d = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(p183l7.i.h("Core pool size ", i10, " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(android.support.v4.media.session.c.e(i11, i10, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(p183l7.i.h("Max pool size ", i11, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f32991e = new Ae.c();
        this.f32992f = new Ae.c();
        this.f32993g = new x<>((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
    }

    public /* synthetic */ CoroutineScheduler(int i10, int i11, long j10, String str, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, (i12 & 4) != 0 ? i.f198e : j10, (i12 & 8) != 0 ? i.f194a : str);
    }

    public static /* synthetic */ void e(CoroutineScheduler coroutineScheduler, Runnable runnable, boolean z10, int i10) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        coroutineScheduler.b(runnable, false, z10);
    }

    public final int a() {
        synchronized (this.f32993g) {
            try {
                if (f32985j.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f32984i;
                long j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 & 2097151);
                int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.f32987a) {
                    return 0;
                }
                if (i10 >= this.f32988b) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 <= 0 || this.f32993g.b(i12) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i12);
                this.f32993g.c(i12, cVar);
                if (i12 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i13 = i11 + 1;
                cVar.start();
                return i13;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(@NotNull Runnable runnable, boolean z10, boolean z11) {
        g hVar;
        WorkerState workerState;
        i.f199f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof g) {
            hVar = (g) runnable;
            hVar.f191a = jNanoTime;
            hVar.f192b = z10;
        } else {
            hVar = new h(runnable, jNanoTime, z10);
        }
        boolean z12 = hVar.f192b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f32984i;
        long jAddAndGet = z12 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !Intrinsics.a(CoroutineScheduler.this, this)) {
            cVar = null;
        }
        if (cVar != null && (workerState = cVar.f32998c) != WorkerState.TERMINATED && (hVar.f192b || workerState != WorkerState.BLOCKING)) {
            cVar.f33002g = true;
            k kVar = cVar.f32996a;
            if (z11) {
                hVar = kVar.a(hVar);
            } else {
                kVar.getClass();
                g gVar = (g) k.f201b.getAndSet(kVar, hVar);
                hVar = gVar == null ? null : kVar.a(gVar);
            }
        }
        if (hVar != null) {
            if (!(hVar.f192b ? this.f32992f.a(hVar) : this.f32991e.a(hVar))) {
                throw new RejectedExecutionException(p246p8.a.h(this.f32990d, " was terminated", new StringBuilder()));
            }
        }
        if (z12) {
            if (l() || k(jAddAndGet)) {
                return;
            }
            l();
            return;
        }
        if (l() || k(atomicLongFieldUpdater.get(this))) {
            return;
        }
        l();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i10;
        g gVarD;
        if (f32985j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
            if (cVar == null || !Intrinsics.a(CoroutineScheduler.this, this)) {
                cVar = null;
            }
            synchronized (this.f32993g) {
                i10 = (int) (f32984i.get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    c cVarB = this.f32993g.b(i11);
                    Intrinsics.c(cVarB);
                    c cVar2 = cVarB;
                    if (cVar2 != cVar) {
                        while (cVar2.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar2);
                            cVar2.join(10000L);
                        }
                        k kVar = cVar2.f32996a;
                        Ae.c cVar3 = this.f32992f;
                        kVar.getClass();
                        g gVar = (g) k.f201b.getAndSet(kVar, null);
                        if (gVar != null) {
                            cVar3.a(gVar);
                        }
                        while (true) {
                            g gVarB = kVar.b();
                            if (gVarB == null) {
                                break;
                            } else {
                                cVar3.a(gVarB);
                            }
                        }
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f32992f.b();
            this.f32991e.b();
            while (true) {
                if (cVar != null) {
                    gVarD = cVar.a(true);
                    if (gVarD == null) {
                        gVarD = this.f32991e.d();
                        if (gVarD == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    gVarD = this.f32991e.d();
                    if (gVarD == null && (gVarD = this.f32992f.d()) == null) {
                        break;
                    }
                }
                try {
                    gVarD.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (cVar != null) {
                cVar.h(WorkerState.TERMINATED);
            }
            f32983h.set(this, 0L);
            f32984i.set(this, 0L);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NotNull Runnable command) {
        e(this, command, false, 6);
    }

    public final void j(@NotNull c cVar, int i10, int i11) {
        while (true) {
            long j10 = f32983h.get(this);
            int i12 = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object nextParkedWorker = cVar.getNextParkedWorker();
                    while (true) {
                        if (nextParkedWorker == f32986k) {
                            i12 = -1;
                            break;
                        }
                        if (nextParkedWorker == null) {
                            i12 = 0;
                            break;
                        }
                        c cVar2 = (c) nextParkedWorker;
                        int indexInArray = cVar2.getIndexInArray();
                        if (indexInArray != 0) {
                            i12 = indexInArray;
                            break;
                        }
                        nextParkedWorker = cVar2.getNextParkedWorker();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                if (f32983h.compareAndSet(this, j10, ((long) i12) | j11)) {
                    return;
                }
            }
        }
    }

    public final boolean k(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f32987a;
        if (i10 < i11) {
            int iA = a();
            if (iA == 1 && i11 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean l() {
        C c10;
        int indexInArray;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f32983h;
            long j10 = atomicLongFieldUpdater.get(this);
            c cVarB = this.f32993g.b((int) (2097151 & j10));
            if (cVarB == null) {
                cVarB = null;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                Object nextParkedWorker = cVarB.getNextParkedWorker();
                while (true) {
                    c10 = f32986k;
                    if (nextParkedWorker == c10) {
                        indexInArray = -1;
                        break;
                    }
                    if (nextParkedWorker == null) {
                        indexInArray = 0;
                        break;
                    }
                    c cVar = (c) nextParkedWorker;
                    indexInArray = cVar.getIndexInArray();
                    if (indexInArray != 0) {
                        break;
                    }
                    nextParkedWorker = cVar.getNextParkedWorker();
                }
                if (indexInArray >= 0 && atomicLongFieldUpdater.compareAndSet(this, j10, j11 | ((long) indexInArray))) {
                    cVarB.g(c10);
                }
            }
            if (cVarB == null) {
                return false;
            }
            if (c.f32995i.compareAndSet(cVarB, -1, 0)) {
                LockSupport.unpark(cVarB);
                return true;
            }
        }
    }

    @NotNull
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        x<c> xVar = this.f32993g;
        int iA = xVar.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            c cVarB = xVar.b(i15);
            if (cVarB != null) {
                k kVar = cVarB.f32996a;
                kVar.getClass();
                int i16 = k.f201b.get(kVar) != null ? (k.f202c.get(kVar) - k.f203d.get(kVar)) + 1 : k.f202c.get(kVar) - k.f203d.get(kVar);
                int i17 = b.f32994a[cVarB.f32998c.ordinal()];
                if (i17 == 1) {
                    i12++;
                } else if (i17 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i17 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i16);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i17 == 4) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i16);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i17 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i14++;
                }
            }
        }
        long j10 = f32984i.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.f32990d);
        sb5.append('@');
        sb5.append(J.d(this));
        sb5.append("[Pool Size {core = ");
        int i18 = this.f32987a;
        sb5.append(i18);
        sb5.append(", max = ");
        sb5.append(this.f32988b);
        sb5.append("}, Worker States {CPU = ");
        sb5.append(i10);
        sb5.append(", blocking = ");
        sb5.append(i11);
        sb5.append(", parked = ");
        sb5.append(i12);
        sb5.append(", dormant = ");
        sb5.append(i13);
        sb5.append(", terminated = ");
        sb5.append(i14);
        sb5.append("}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.f32991e.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.f32992f.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j10));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j10) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i18 - ((int) ((j10 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
