package com.onesignal.core.services;

import android.app.job.JobParameters;
import android.app.job.JobService;
import com.onesignal.common.threading.z;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p025b9.f;
import p077ed.c;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;
import p316te.L0;

/* JADX INFO: compiled from: SyncJobService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/onesignal/core/services/SyncJobService;", "Landroid/app/job/JobService;", "<init>", "()V", "a", "RunState", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SyncJobService extends JobService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicReference<a> f25799a = new AtomicReference<>();

    /* JADX INFO: compiled from: SyncJobService.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/core/services/SyncJobService$RunState;", "", "(Ljava/lang/String;I)V", "RUNNING", "STOPPED", "FINISHED", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum RunState {
        RUNNING,
        STOPPED,
        FINISHED;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<RunState> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SyncJobService.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/core/services/SyncJobService$a;", "", "Landroid/app/job/JobParameters;", Constants.PARAMETERS, "<init>", "(Landroid/app/job/JobParameters;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final JobParameters f25800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f25801b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final AtomicReference<RunState> f25802c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final AtomicReference<InterfaceC3301r0> f25803d;

        public a(@NotNull JobParameters parameters) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f25800a = parameters;
            this.f25801b = parameters.getJobId();
            this.f25802c = new AtomicReference<>(RunState.RUNNING);
            this.f25803d = new AtomicReference<>();
        }
    }

    /* JADX INFO: compiled from: SyncJobService.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.core.services.SyncJobService$onStartJob$job$1", f = "SyncJobService.kt", l = {70}, m = "invokeSuspend")
    public static final class b extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25804a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f25806c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, p045cd.b<? super b> bVar) {
            super(1, bVar);
            this.f25806c = aVar;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return SyncJobService.this.new b(this.f25806c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25804a;
            if (i10 == 0) {
                q.b(obj);
                this.f25804a = 1;
                if (SyncJobService.a(SyncJobService.this, this.f25806c, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x018b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0193  */
    /* JADX WARN: Code duplicated, block: B:117:0x019a  */
    /* JADX WARN: Code duplicated, block: B:130:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[LOOP:0: B:66:0x010e->B:131:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[LOOP:2: B:89:0x014b->B:137:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:? A[LOOP:4: B:106:0x017c->B:143:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x016e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[LOOP:6: B:41:0x0099->B:149:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0091 A[Catch: all -> 0x00c0, Exception -> 0x00c3, CancellationException -> 0x00c9, TRY_LEAVE, TryCatch #7 {CancellationException -> 0x00c9, Exception -> 0x00c3, all -> 0x00c0, blocks: (B:64:0x00f2, B:37:0x0089, B:39:0x0091, B:61:0x00cf), top: B:126:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf A[Catch: all -> 0x00c0, Exception -> 0x00c3, CancellationException -> 0x00c9, TRY_ENTER, TryCatch #7 {CancellationException -> 0x00c9, Exception -> 0x00c3, all -> 0x00c0, blocks: (B:64:0x00f2, B:37:0x0089, B:39:0x0091, B:61:0x00cf), top: B:126:0x0089 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:72:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0129  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:95:0x015a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0166  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(SyncJobService syncJobService, a aVar, c cVar) throws Throwable {
        com.onesignal.core.services.a aVar2;
        Throwable th;
        a aVar3;
        int i10;
        AtomicReference<RunState> atomicReference;
        RunState runState;
        RunState runState2;
        AtomicReference<a> atomicReference2;
        SyncJobService syncJobService2;
        Exception e10;
        Object obj;
        p279r9.a aVar4;
        Unit unit;
        AtomicReference<RunState> atomicReference3;
        RunState runState3;
        RunState runState4;
        AtomicReference<a> atomicReference4;
        AtomicReference<RunState> atomicReference5;
        RunState runState5;
        RunState runState6;
        AtomicReference<a> atomicReference6;
        SyncJobService syncJobService3;
        AtomicReference<RunState> atomicReference7;
        RunState runState7;
        RunState runState8;
        AtomicReference<a> atomicReference8;
        syncJobService.getClass();
        if (cVar instanceof com.onesignal.core.services.a) {
            aVar2 = (com.onesignal.core.services.a) cVar;
            int i11 = aVar2.f25813g;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar2.f25813g = i11 - Integer.MIN_VALUE;
            } else {
                aVar2 = new com.onesignal.core.services.a(syncJobService, cVar);
            }
        } else {
            aVar2 = new com.onesignal.core.services.a(syncJobService, cVar);
        }
        Object obj2 = aVar2.f25811e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar2.f25813g;
        try {
            if (i12 == 0) {
                q.b(obj2);
                try {
                    aVar2.f25807a = syncJobService;
                    aVar2.f25808b = aVar;
                    aVar2.f25810d = 0;
                    aVar2.f25813g = 1;
                    Object objF = f.f(syncJobService, aVar2);
                    if (objF == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    obj = objF;
                    aVar3 = aVar;
                    i10 = 0;
                    syncJobService = syncJobService;
                    if (!((Boolean) obj).booleanValue()) {
                        unit = Unit.f31176a;
                        atomicReference3 = aVar3.f25802c;
                        runState3 = RunState.RUNNING;
                        runState4 = RunState.FINISHED;
                        while (!atomicReference3.compareAndSet(runState3, runState4)) {
                            if (atomicReference3.get() != runState3) {
                                return unit;
                            }
                        }
                        atomicReference4 = syncJobService.f25799a;
                        while (!atomicReference4.compareAndSet(aVar3, null)) {
                        }
                        syncJobService.jobFinished(aVar3.f25800a, i10 != 0);
                        return unit;
                    }
                    f.f16367a.getClass();
                    aVar4 = (p279r9.a) f.d().g(p279r9.a.class);
                    aVar2.f25807a = syncJobService;
                    aVar2.f25808b = aVar3;
                    aVar2.f25809c = aVar4;
                    aVar2.f25810d = i10;
                    aVar2.f25813g = 2;
                    if (aVar4.c(aVar2) == coroutineSingletons) {
                        syncJobService3 = syncJobService;
                        return coroutineSingletons;
                    }
                    syncJobService3 = syncJobService;
                    boolean zB = aVar4.getF35836d();
                    aVar4.a();
                    S9.a.b("LollipopSyncRunnable:JobFinished needsJobReschedule: " + zB);
                    atomicReference7 = aVar3.f25802c;
                    runState7 = RunState.RUNNING;
                    runState8 = RunState.FINISHED;
                    while (!atomicReference7.compareAndSet(runState7, runState8)) {
                        if (atomicReference7.get() != runState7) {
                        }
                    }
                    atomicReference8 = syncJobService3.f25799a;
                    while (!atomicReference8.compareAndSet(aVar3, null)) {
                    }
                    syncJobService3.jobFinished(aVar3.f25800a, zB);
                } catch (CancellationException e11) {
                    throw e11;
                } catch (Exception e12) {
                    syncJobService2 = syncJobService;
                    e10 = e12;
                    S9.a.c("SyncJobService background execution failed", e10);
                    atomicReference5 = aVar.f25802c;
                    runState5 = RunState.RUNNING;
                    runState6 = RunState.FINISHED;
                    while (!atomicReference5.compareAndSet(runState5, runState6)) {
                        if (atomicReference5.get() != runState5) {
                            return Unit.f31176a;
                        }
                    }
                    atomicReference6 = syncJobService2.f25799a;
                    while (!atomicReference6.compareAndSet(aVar, null)) {
                    }
                    syncJobService2.jobFinished(aVar.f25800a, true);
                    return Unit.f31176a;
                } catch (Throwable th2) {
                    th = th2;
                    aVar3 = aVar;
                    i10 = 0;
                    atomicReference = aVar3.f25802c;
                    runState = RunState.RUNNING;
                    runState2 = RunState.FINISHED;
                    while (!atomicReference.compareAndSet(runState, runState2)) {
                        if (atomicReference.get() == runState) {
                            throw th;
                        }
                    }
                    atomicReference2 = syncJobService.f25799a;
                    while (!atomicReference2.compareAndSet(aVar3, null)) {
                    }
                    syncJobService.jobFinished(aVar3.f25800a, i10 != 0);
                    throw th;
                }
            } else if (i12 == 1) {
                int i13 = aVar2.f25810d;
                aVar = aVar2.f25808b;
                SyncJobService syncJobService4 = aVar2.f25807a;
                try {
                    q.b(obj2);
                    i10 = i13;
                    syncJobService = syncJobService4;
                    obj = obj2;
                    aVar3 = aVar;
                    try {
                        if (!((Boolean) obj).booleanValue()) {
                            unit = Unit.f31176a;
                            atomicReference3 = aVar3.f25802c;
                            runState3 = RunState.RUNNING;
                            runState4 = RunState.FINISHED;
                            while (!atomicReference3.compareAndSet(runState3, runState4)) {
                                if (atomicReference3.get() != runState3) {
                                    return unit;
                                }
                            }
                            atomicReference4 = syncJobService.f25799a;
                            while (!atomicReference4.compareAndSet(aVar3, null) && atomicReference4.get() == aVar3) {
                            }
                            syncJobService.jobFinished(aVar3.f25800a, i10 != 0);
                            return unit;
                        }
                        f.f16367a.getClass();
                        aVar4 = (p279r9.a) f.d().g(p279r9.a.class);
                        aVar2.f25807a = syncJobService;
                        aVar2.f25808b = aVar3;
                        aVar2.f25809c = aVar4;
                        aVar2.f25810d = i10;
                        aVar2.f25813g = 2;
                        if (aVar4.c(aVar2) == coroutineSingletons) {
                            syncJobService3 = syncJobService;
                            return coroutineSingletons;
                        }
                        syncJobService3 = syncJobService;
                        boolean zB2 = aVar4.getF35836d();
                        aVar4.a();
                        S9.a.b("LollipopSyncRunnable:JobFinished needsJobReschedule: " + zB2);
                        atomicReference7 = aVar3.f25802c;
                        runState7 = RunState.RUNNING;
                        runState8 = RunState.FINISHED;
                        while (!atomicReference7.compareAndSet(runState7, runState8)) {
                            if (atomicReference7.get() != runState7) {
                            }
                        }
                        atomicReference8 = syncJobService3.f25799a;
                        while (!atomicReference8.compareAndSet(aVar3, null)) {
                        }
                        syncJobService3.jobFinished(aVar3.f25800a, zB2);
                    } catch (CancellationException e13) {
                        throw e13;
                    } catch (Exception e14) {
                        syncJobService2 = syncJobService;
                        e10 = e14;
                        aVar = aVar3;
                        S9.a.c("SyncJobService background execution failed", e10);
                        atomicReference5 = aVar.f25802c;
                        runState5 = RunState.RUNNING;
                        runState6 = RunState.FINISHED;
                        while (!atomicReference5.compareAndSet(runState5, runState6)) {
                            if (atomicReference5.get() != runState5) {
                            }
                        }
                        atomicReference6 = syncJobService2.f25799a;
                        while (!atomicReference6.compareAndSet(aVar, null)) {
                        }
                        syncJobService2.jobFinished(aVar.f25800a, true);
                    } catch (Throwable th3) {
                        th = th3;
                        atomicReference = aVar3.f25802c;
                        runState = RunState.RUNNING;
                        runState2 = RunState.FINISHED;
                        while (!atomicReference.compareAndSet(runState, runState2)) {
                            if (atomicReference.get() == runState) {
                                throw th;
                            }
                        }
                        atomicReference2 = syncJobService.f25799a;
                        while (!atomicReference2.compareAndSet(aVar3, null)) {
                        }
                        syncJobService.jobFinished(aVar3.f25800a, i10 != 0);
                        throw th;
                    }
                } catch (CancellationException e15) {
                    throw e15;
                } catch (Exception e16) {
                    e10 = e16;
                    syncJobService2 = syncJobService4;
                    S9.a.c("SyncJobService background execution failed", e10);
                    atomicReference5 = aVar.f25802c;
                    runState5 = RunState.RUNNING;
                    runState6 = RunState.FINISHED;
                    while (!atomicReference5.compareAndSet(runState5, runState6)) {
                        if (atomicReference5.get() != runState5) {
                            return Unit.f31176a;
                        }
                    }
                    atomicReference6 = syncJobService2.f25799a;
                    while (!atomicReference6.compareAndSet(aVar, null) && atomicReference6.get() == aVar) {
                    }
                    syncJobService2.jobFinished(aVar.f25800a, true);
                    return Unit.f31176a;
                } catch (Throwable th4) {
                    th = th4;
                    aVar3 = aVar;
                    i10 = i13;
                    syncJobService = syncJobService4;
                    atomicReference = aVar3.f25802c;
                    runState = RunState.RUNNING;
                    runState2 = RunState.FINISHED;
                    while (!atomicReference.compareAndSet(runState, runState2)) {
                        if (atomicReference.get() == runState) {
                            throw th;
                        }
                    }
                    atomicReference2 = syncJobService.f25799a;
                    while (!atomicReference2.compareAndSet(aVar3, null) && atomicReference2.get() == aVar3) {
                    }
                    syncJobService.jobFinished(aVar3.f25800a, i10 != 0);
                    throw th;
                }
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i14 = aVar2.f25810d;
                p279r9.a aVar5 = aVar2.f25809c;
                a aVar6 = aVar2.f25808b;
                SyncJobService syncJobService5 = aVar2.f25807a;
                try {
                    q.b(obj2);
                    aVar4 = aVar5;
                    aVar3 = aVar6;
                    syncJobService3 = syncJobService5;
                    syncJobService3 = syncJobService;
                    boolean zB3 = aVar4.getF35836d();
                    aVar4.a();
                    S9.a.b("LollipopSyncRunnable:JobFinished needsJobReschedule: " + zB3);
                    atomicReference7 = aVar3.f25802c;
                    runState7 = RunState.RUNNING;
                    runState8 = RunState.FINISHED;
                    while (!atomicReference7.compareAndSet(runState7, runState8)) {
                        if (atomicReference7.get() != runState7) {
                        }
                    }
                    atomicReference8 = syncJobService3.f25799a;
                    while (!atomicReference8.compareAndSet(aVar3, null) && atomicReference8.get() == aVar3) {
                    }
                    syncJobService3.jobFinished(aVar3.f25800a, zB3);
                } catch (CancellationException e17) {
                    throw e17;
                } catch (Exception e18) {
                    e10 = e18;
                    aVar = aVar6;
                    syncJobService2 = syncJobService5;
                    S9.a.c("SyncJobService background execution failed", e10);
                    atomicReference5 = aVar.f25802c;
                    runState5 = RunState.RUNNING;
                    runState6 = RunState.FINISHED;
                    while (!atomicReference5.compareAndSet(runState5, runState6)) {
                        if (atomicReference5.get() != runState5) {
                        }
                    }
                    atomicReference6 = syncJobService2.f25799a;
                    while (!atomicReference6.compareAndSet(aVar, null)) {
                    }
                    syncJobService2.jobFinished(aVar.f25800a, true);
                } catch (Throwable th5) {
                    th = th5;
                    aVar3 = aVar6;
                    i10 = i14;
                    syncJobService = syncJobService5;
                    atomicReference = aVar3.f25802c;
                    runState = RunState.RUNNING;
                    runState2 = RunState.FINISHED;
                    while (!atomicReference.compareAndSet(runState, runState2)) {
                        if (atomicReference.get() == runState) {
                            throw th;
                        }
                    }
                    atomicReference2 = syncJobService.f25799a;
                    while (!atomicReference2.compareAndSet(aVar3, null)) {
                    }
                    syncJobService.jobFinished(aVar3.f25800a, i10 != 0);
                    throw th;
                }
            }
            return Unit.f31176a;
        } catch (Throwable th6) {
            th = th6;
            aVar3 = aVar;
            syncJobService = aVar2;
            i10 = 1;
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(@NotNull JobParameters jobParameters) {
        Intrinsics.checkNotNullParameter(jobParameters, "jobParameters");
        z.f25743a.f(this);
        a aVar = new a(jobParameters);
        a andSet = this.f25799a.getAndSet(aVar);
        if (andSet != null) {
            AtomicReference<RunState> atomicReference = andSet.f25802c;
            RunState runState = RunState.RUNNING;
            RunState runState2 = RunState.STOPPED;
            while (!atomicReference.compareAndSet(runState, runState2) && atomicReference.get() == runState) {
            }
            InterfaceC3301r0 interfaceC3301r0 = andSet.f25803d.get();
            if (interfaceC3301r0 != null) {
                InterfaceC3301r0.a aVar2 = InterfaceC3301r0.f36340i3;
                interfaceC3301r0.b(null);
            }
        }
        z zVar = z.f25743a;
        b bVar = new b(aVar, null);
        zVar.getClass();
        L0 l0C = z.c(bVar);
        aVar.f25803d.set(l0C);
        if (aVar.f25802c.get() != RunState.STOPPED) {
            return true;
        }
        InterfaceC3301r0.a aVar3 = InterfaceC3301r0.f36340i3;
        l0C.b(null);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002b A[EDGE_INSN: B:12:0x002b->B:13:0x002c BREAK  A[LOOP:0: B:7:0x001d->B:28:?]] */
    @Override // android.app.job.JobService
    public final boolean onStopJob(@NotNull JobParameters jobParameters) {
        boolean z10;
        AtomicReference<InterfaceC3301r0> atomicReference;
        InterfaceC3301r0 interfaceC3301r0;
        Intrinsics.checkNotNullParameter(jobParameters, "jobParameters");
        AtomicReference<a> atomicReference2 = this.f25799a;
        a aVar = atomicReference2.get();
        if (aVar == null) {
            z10 = false;
            break;
        }
        if (aVar.f25801b != jobParameters.getJobId()) {
            z10 = false;
            break;
        }
        AtomicReference<RunState> atomicReference3 = aVar.f25802c;
        RunState runState = RunState.RUNNING;
        RunState runState2 = RunState.STOPPED;
        while (true) {
            if (atomicReference3.compareAndSet(runState, runState2)) {
                z10 = true;
                break;
            }
            if (atomicReference3.get() != runState) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            while (!atomicReference2.compareAndSet(aVar, null) && atomicReference2.get() == aVar) {
            }
            if (aVar != null && (atomicReference = aVar.f25803d) != null && (interfaceC3301r0 = atomicReference.get()) != null) {
                InterfaceC3301r0.a aVar2 = InterfaceC3301r0.f36340i3;
                interfaceC3301r0.b(null);
            }
        }
        return z10;
    }
}
