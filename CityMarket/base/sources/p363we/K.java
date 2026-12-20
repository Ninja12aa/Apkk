package p363we;

import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.q;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3268a0;
import p316te.C3289l;
import p316te.InterfaceC3301r0;
import p316te.Z;
import p379xe.c;
import p379xe.d;
import p379xe.o;
import p395ye.C;

/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\b\u0012\u0004\u0012\u0002H\u00010\u0006:\u0001iB\u001f\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010,\u001a\u00020-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000/H\u0096@¢\u0006\u0002\u00100J\u0015\u00101\u001a\u0002022\u0006\u00103\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00104J\u0016\u00105\u001a\u0002062\u0006\u00103\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u00107J\u0015\u00108\u001a\u0002022\u0006\u00103\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00104J\u0015\u00109\u001a\u0002022\u0006\u00103\u001a\u00028\u0000H\u0002¢\u0006\u0002\u00104J\b\u0010:\u001a\u000206H\u0002J\u0010\u0010;\u001a\u0002062\u0006\u0010<\u001a\u00020\u0013H\u0002J\u0012\u0010=\u001a\u0002062\b\u0010>\u001a\u0004\u0018\u00010\u0010H\u0002J7\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f2\u0010\u0010@\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000f2\u0006\u0010A\u001a\u00020\b2\u0006\u0010B\u001a\u00020\bH\u0002¢\u0006\u0002\u0010CJ\u0016\u0010D\u001a\u0002062\u0006\u00103\u001a\u00028\u0000H\u0082@¢\u0006\u0002\u00107J\u0010\u0010E\u001a\u0002062\u0006\u0010F\u001a\u00020GH\u0002J\r\u0010H\u001a\u00020\u0013H\u0000¢\u0006\u0002\bIJ%\u0010J\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010K0\u000f2\u0006\u0010L\u001a\u00020\u0013H\u0000¢\u0006\u0004\bM\u0010NJ(\u0010O\u001a\u0002062\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\u0013H\u0002J\b\u0010T\u001a\u000206H\u0002J\u0012\u0010U\u001a\u0004\u0018\u00010\u00102\u0006\u0010V\u001a\u00020\u0003H\u0002J\u0010\u0010W\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u0003H\u0002J\u0012\u0010X\u001a\u0004\u0018\u00010\u00102\u0006\u0010Y\u001a\u00020\u0013H\u0002J\u0016\u0010Z\u001a\u0002062\u0006\u0010V\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010[J1\u0010\\\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010K0\u000f2\u0014\u0010]\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010K0\u000fH\u0002¢\u0006\u0002\u0010^J\b\u0010_\u001a\u00020\u0003H\u0014J\u001d\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f2\u0006\u0010a\u001a\u00020\bH\u0014¢\u0006\u0002\u0010bJ\b\u0010c\u001a\u000206H\u0016J&\u0010d\u001a\b\u0012\u0004\u0012\u00028\u00000e2\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0019R\u0014\u0010!\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0019R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010'\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u0006j"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl;", "T", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlowSlot;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "replay", "", "bufferCapacity", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "<init>", "(IILkotlinx/coroutines/channels/BufferOverflow;)V", "buffer", "", "", "[Ljava/lang/Object;", "replayIndex", "", "minCollectorIndex", "bufferSize", "queueSize", "head", "getHead", "()J", "replaySize", "getReplaySize", "()I", "totalSize", "getTotalSize", "bufferEndIndex", "getBufferEndIndex", "queueEndIndex", "getQueueEndIndex", "replayCache", "", "getReplayCache", "()Ljava/util/List;", "lastReplayedLocked", "getLastReplayedLocked$annotations", "()V", "getLastReplayedLocked", "()Ljava/lang/Object;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryEmit", "", "value", "(Ljava/lang/Object;)Z", "emit", "", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryEmitLocked", "tryEmitNoCollectorsLocked", "dropOldestLocked", "correctCollectorIndexesOnDropOldest", "newHead", "enqueueLocked", "item", "growBuffer", "curBuffer", "curSize", "newSize", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "emitSuspend", "cancelEmitter", "emitter", "Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "updateNewCollectorIndexLocked", "updateNewCollectorIndexLocked$kotlinx_coroutines_core", "updateCollectorIndexLocked", "Lkotlin/coroutines/Continuation;", "oldIndex", "updateCollectorIndexLocked$kotlinx_coroutines_core", "(J)[Lkotlin/coroutines/Continuation;", "updateBufferLocked", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "cleanupTailLocked", "tryTakeValue", "slot", "tryPeekLocked", "getPeekedValueLockedAt", "index", "awaitValue", "(Lkotlinx/coroutines/flow/SharedFlowSlot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findSlotsToResumeLocked", "resumesIn", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "createSlot", "createSlotArray", "size", "(I)[Lkotlinx/coroutines/flow/SharedFlowSlot;", "resetReplayCache", "fuse", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "Emitter", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class K<T> extends p379xe.b<N> implements E<T>, InterfaceC3325e, o<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final BufferOverflow f36951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Object[] f36952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f36953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f36954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f36955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f36956l;

    /* JADX INFO: compiled from: SharedFlow.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\nH\u0016R\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "Lkotlinx/coroutines/DisposableHandle;", "flow", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "index", "", "value", "", "cont", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Lkotlinx/coroutines/flow/SharedFlowImpl;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final K<?> f36957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f36958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Object f36959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final p045cd.b<Unit> f36960d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull K<?> k10, long j10, @Nullable Object obj, @NotNull p045cd.b<? super Unit> bVar) {
            this.f36957a = k10;
            this.f36958b = j10;
            this.f36959c = obj;
            this.f36960d = bVar;
        }

        @Override // p316te.Z
        public final void dispose() {
            K<?> k10 = this.f36957a;
            synchronized (k10) {
                try {
                    if (this.f36958b >= k10.p()) {
                        Object[] objArr = k10.f36952h;
                        Intrinsics.c(objArr);
                        long j10 = this.f36958b;
                        C c10 = M.f36969a;
                        if (objArr[((int) j10) & (objArr.length - 1)] == this) {
                            M.b(objArr, j10, M.f36969a);
                            k10.k();
                        }
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: SharedFlow.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36961a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36961a = iArr;
        }
    }

    public K(int i10, int i11, @NotNull BufferOverflow bufferOverflow) {
        this.f36949e = i10;
        this.f36950f = i11;
        this.f36951g = bufferOverflow;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static CoroutineSingletons l(K k10, InterfaceC3326f interfaceC3326f, p045cd.b bVar) throws Throwable {
        L l9;
        K k11;
        Throwable th;
        N n10;
        InterfaceC3326f interfaceC3326f2;
        InterfaceC3301r0 interfaceC3301r0;
        InterfaceC3326f interfaceC3326f3;
        if (bVar instanceof L) {
            l9 = (L) bVar;
            int i10 = l9.f36968g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l9.f36968g = i10 - Integer.MIN_VALUE;
            } else {
                l9 = new L(k10, bVar);
            }
        } else {
            l9 = new L(k10, bVar);
        }
        Object obj = l9.f36966e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = l9.f36968g;
        if (i11 != 0) {
            if (i11 == 1) {
                n10 = l9.f36964c;
                InterfaceC3326f interfaceC3326f4 = l9.f36963b;
                K k12 = l9.f36962a;
                try {
                    q.b(obj);
                    interfaceC3326f2 = interfaceC3326f4;
                    k10 = k12;
                    try {
                        interfaceC3301r0 = (InterfaceC3301r0) l9.getF36328e().j(InterfaceC3301r0.f36340i3);
                        interfaceC3326f3 = interfaceC3326f2;
                    } catch (Throwable th2) {
                        k11 = k10;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    k11 = k12;
                }
            } else {
                if (i11 != 2 && i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC3301r0 interfaceC3301r1 = l9.f36965d;
                n10 = l9.f36964c;
                InterfaceC3326f interfaceC3326f5 = l9.f36963b;
                k11 = l9.f36962a;
                try {
                    q.b(obj);
                    interfaceC3326f3 = interfaceC3326f5;
                    interfaceC3301r0 = interfaceC3301r1;
                    k10 = k11;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            k11.h(n10);
            throw th;
        }
        q.b(obj);
        N nC = k10.c();
        try {
            if (interfaceC3326f instanceof Z) {
                l9.f36962a = k10;
                l9.f36963b = interfaceC3326f;
                l9.f36964c = nC;
                l9.f36968g = 1;
                if (((Z) interfaceC3326f).a(l9) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            interfaceC3326f2 = interfaceC3326f;
            n10 = nC;
            interfaceC3301r0 = (InterfaceC3301r0) l9.getF36328e().j(InterfaceC3301r0.f36340i3);
            interfaceC3326f3 = interfaceC3326f2;
        } catch (Throwable th5) {
            k11 = k10;
            th = th5;
            n10 = nC;
        }
        while (true) {
            Object objT = k10.t(n10);
            if (objT == M.f36969a) {
                l9.f36962a = k10;
                l9.f36963b = interfaceC3326f3;
                l9.f36964c = n10;
                l9.f36965d = interfaceC3301r0;
                l9.f36968g = 2;
                if (k10.j(n10, l9) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (interfaceC3301r0 != null && !interfaceC3301r0.a()) {
                    throw interfaceC3301r0.o();
                }
                l9.f36962a = k10;
                l9.f36963b = interfaceC3326f3;
                l9.f36964c = n10;
                l9.f36965d = interfaceC3301r0;
                l9.f36968g = 3;
                if (interfaceC3326f3.emit(objT, l9) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        }
    }

    @Override // p379xe.o
    @NotNull
    public final InterfaceC3325e<T> b(@NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        return M.c(this, coroutineContext, i10, bufferOverflow);
    }

    @Override // p363we.InterfaceC3325e
    @Nullable
    public final Object collect(@NotNull InterfaceC3326f<? super T> interfaceC3326f, @NotNull p045cd.b<?> bVar) {
        return l(this, interfaceC3326f, bVar);
    }

    @Override // p379xe.b
    public final d d() {
        return new N();
    }

    @Override // p363we.E
    public final void e() {
        synchronized (this) {
            u(p() + ((long) this.f36955k), this.f36954j, p() + ((long) this.f36955k), p() + ((long) this.f36955k) + ((long) this.f36956l));
            Unit unit = Unit.f31176a;
        }
    }

    @Override // p363we.InterfaceC3326f
    @Nullable
    public final Object emit(T t10, @NotNull p045cd.b<? super Unit> frame) throws Throwable {
        p045cd.b<Unit>[] bVarArrO;
        a aVar;
        if (f(t10)) {
            return Unit.f31176a;
        }
        C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.t();
        p045cd.b<Unit>[] bVarArrO2 = c.f37530a;
        synchronized (this) {
            try {
                if (r(t10)) {
                    Result.a aVar2 = Result.f10350b;
                    c3289l.resumeWith(Unit.f31176a);
                    bVarArrO = o(bVarArrO2);
                    aVar = null;
                } else {
                    a aVar3 = new a(this, ((long) (this.f36955k + this.f36956l)) + p(), t10, c3289l);
                    n(aVar3);
                    this.f36956l++;
                    if (this.f36950f == 0) {
                        bVarArrO2 = o(bVarArrO2);
                    }
                    bVarArrO = bVarArrO2;
                    aVar = aVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            c3289l.x(new C3268a0(aVar));
        }
        for (p045cd.b<Unit> bVar : bVarArrO) {
            if (bVar != null) {
                Result.a aVar4 = Result.f10350b;
                bVar.resumeWith(Unit.f31176a);
            }
        }
        Object objR = c3289l.r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objR == coroutineSingletons) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (objR != coroutineSingletons) {
            objR = Unit.f31176a;
        }
        return objR == coroutineSingletons ? objR : Unit.f31176a;
    }

    @Override // p363we.E
    public final boolean f(T t10) {
        int i10;
        boolean z10;
        p045cd.b<Unit>[] bVarArrO = c.f37530a;
        synchronized (this) {
            if (r(t10)) {
                bVarArrO = o(bVarArrO);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (p045cd.b<Unit> bVar : bVarArrO) {
            if (bVar != null) {
                Result.a aVar = Result.f10350b;
                bVar.resumeWith(Unit.f31176a);
            }
        }
        return z10;
    }

    @Override // p379xe.b
    public final d[] g() {
        return new N[2];
    }

    public final Object j(N n10, L frame) throws Throwable {
        C3289l c3289l = new C3289l(p061dd.a.b(frame), 1);
        c3289l.t();
        synchronized (this) {
            if (s(n10) < 0) {
                n10.f36971b = c3289l;
            } else {
                Result.a aVar = Result.f10350b;
                c3289l.resumeWith(Unit.f31176a);
            }
            Unit unit = Unit.f31176a;
        }
        Object objR = c3289l.r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objR == coroutineSingletons) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == coroutineSingletons ? objR : Unit.f31176a;
    }

    public final void k() {
        if (this.f36950f != 0 || this.f36956l > 1) {
            Object[] objArr = this.f36952h;
            Intrinsics.c(objArr);
            while (this.f36956l > 0) {
                long jP = p();
                int i10 = this.f36955k;
                int i11 = this.f36956l;
                if (objArr[((int) ((jP + ((long) (i10 + i11))) - 1)) & (objArr.length - 1)] != M.f36969a) {
                    return;
                }
                this.f36956l = i11 - 1;
                M.b(objArr, p() + ((long) (this.f36955k + this.f36956l)), null);
            }
        }
    }

    public final void m() {
        Object[] objArr;
        Object[] objArr2 = this.f36952h;
        Intrinsics.c(objArr2);
        M.b(objArr2, p(), null);
        this.f36955k--;
        long jP = p() + 1;
        if (this.f36953i < jP) {
            this.f36953i = jP;
        }
        if (this.f36954j < jP) {
            if (this.f37527b != 0 && (objArr = this.f37526a) != null) {
                for (Object obj : objArr) {
                    if (obj != null) {
                        N n10 = (N) obj;
                        long j10 = n10.f36970a;
                        if (0 <= j10 && j10 < jP) {
                            n10.f36970a = jP;
                        }
                    }
                }
            }
            this.f36954j = jP;
        }
    }

    public final void n(Object obj) {
        int i10 = this.f36955k + this.f36956l;
        Object[] objArrQ = this.f36952h;
        if (objArrQ == null) {
            objArrQ = q(0, 2, null);
        } else if (i10 >= objArrQ.length) {
            objArrQ = q(i10, objArrQ.length * 2, objArrQ);
        }
        M.b(objArrQ, p() + ((long) i10), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [cd.b<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final p045cd.b<Unit>[] o(p045cd.b<Unit>[] bVarArr) {
        Object[] objArr;
        N n10;
        C3289l c3289l;
        int length = bVarArr.length;
        if (this.f37527b != 0 && (objArr = this.f37526a) != null) {
            int length2 = objArr.length;
            int i10 = 0;
            while (i10 < length2) {
                Object obj = objArr[i10];
                if (obj == null || (c3289l = (n10 = (N) obj).f36971b) == null || s(n10) < 0) {
                    bVarArr = bVarArr;
                } else {
                    if (length >= bVarArr.length) {
                        bVarArr = bVarArr;
                        bVarArr = bVarArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) bVarArr, Math.max(2, bVarArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        bVarArr = objArrCopyOf;
                    }
                    bVarArr = bVarArr;
                    bVarArr = bVarArr;
                    ((p045cd.b[]) bVarArr)[length] = c3289l;
                    n10.f36971b = null;
                    length++;
                }
                i10++;
                bVarArr = bVarArr;
            }
            bVarArr = bVarArr;
        }
        return (p045cd.b[]) bVarArr;
    }

    public final long p() {
        return Math.min(this.f36954j, this.f36953i);
    }

    public final Object[] q(int i10, int i11, Object[] objArr) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f36952h = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jP = p();
        for (int i12 = 0; i12 < i10; i12++) {
            long j10 = ((long) i12) + jP;
            M.b(objArr2, j10, objArr[((int) j10) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean r(T t10) {
        int i10 = this.f37527b;
        int i11 = this.f36949e;
        if (i10 == 0) {
            if (i11 != 0) {
                n(t10);
                int i12 = this.f36955k + 1;
                this.f36955k = i12;
                if (i12 > i11) {
                    m();
                }
                this.f36954j = p() + ((long) this.f36955k);
            }
            return true;
        }
        int i13 = this.f36955k;
        int i14 = this.f36950f;
        if (i13 >= i14 && this.f36954j <= this.f36953i) {
            int i15 = b.f36961a[this.f36951g.ordinal()];
            if (i15 == 1) {
                return false;
            }
            if (i15 == 2) {
                return true;
            }
            if (i15 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        n(t10);
        int i16 = this.f36955k + 1;
        this.f36955k = i16;
        if (i16 > i14) {
            m();
        }
        long jP = p() + ((long) this.f36955k);
        long j10 = this.f36953i;
        if (((int) (jP - j10)) > i11) {
            u(j10 + 1, this.f36954j, p() + ((long) this.f36955k), p() + ((long) this.f36955k) + ((long) this.f36956l));
        }
        return true;
    }

    public final long s(N n10) {
        long j10 = n10.f36970a;
        if (j10 < p() + ((long) this.f36955k)) {
            return j10;
        }
        if (this.f36950f <= 0 && j10 <= p() && this.f36956l != 0) {
            return j10;
        }
        return -1L;
    }

    public final Object t(N n10) {
        Object obj;
        p045cd.b<Unit>[] bVarArrV = c.f37530a;
        synchronized (this) {
            try {
                long jS = s(n10);
                if (jS < 0) {
                    obj = M.f36969a;
                } else {
                    long j10 = n10.f36970a;
                    Object[] objArr = this.f36952h;
                    Intrinsics.c(objArr);
                    C c10 = M.f36969a;
                    Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                    if (obj2 instanceof a) {
                        obj2 = ((a) obj2).f36959c;
                    }
                    n10.f36970a = jS + 1;
                    Object obj3 = obj2;
                    bVarArrV = v(j10);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p045cd.b<Unit> bVar : bVarArrV) {
            if (bVar != null) {
                Result.a aVar = Result.f10350b;
                bVar.resumeWith(Unit.f31176a);
            }
        }
        return obj;
    }

    public final void u(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jP = p(); jP < jMin; jP++) {
            Object[] objArr = this.f36952h;
            Intrinsics.c(objArr);
            M.b(objArr, jP, null);
        }
        this.f36953i = j10;
        this.f36954j = j11;
        this.f36955k = (int) (j12 - jMin);
        this.f36956l = (int) (j13 - j12);
    }

    @NotNull
    public final p045cd.b<Unit>[] v(long j10) {
        long j11;
        long j12;
        p045cd.b<Unit>[] bVarArr;
        long j13;
        Object[] objArr;
        long j14 = this.f36954j;
        p045cd.b<Unit>[] bVarArr2 = c.f37530a;
        if (j10 > j14) {
            return bVarArr2;
        }
        long jP = p();
        long j15 = ((long) this.f36955k) + jP;
        int i10 = this.f36950f;
        if (i10 == 0 && this.f36956l > 0) {
            j15++;
        }
        int i11 = 0;
        if (this.f37527b != 0 && (objArr = this.f37526a) != null) {
            for (Object obj : objArr) {
                if (obj != null) {
                    long j16 = ((N) obj).f36970a;
                    if (0 <= j16 && j16 < j15) {
                        j15 = j16;
                    }
                }
            }
        }
        if (j15 <= this.f36954j) {
            return bVarArr2;
        }
        long jP2 = p() + ((long) this.f36955k);
        int iMin = this.f37527b > 0 ? Math.min(this.f36956l, i10 - ((int) (jP2 - j15))) : this.f36956l;
        long j17 = ((long) this.f36956l) + jP2;
        if (iMin > 0) {
            p045cd.b<Unit>[] bVarArr3 = new p045cd.b[iMin];
            Object[] objArr2 = this.f36952h;
            Intrinsics.c(objArr2);
            long j18 = jP2;
            while (true) {
                if (jP2 >= j17) {
                    j11 = j15;
                    j12 = j17;
                    break;
                }
                j11 = j15;
                Object obj2 = objArr2[((int) jP2) & (objArr2.length - 1)];
                C c10 = M.f36969a;
                j12 = j17;
                if (obj2 != c10) {
                    Intrinsics.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) obj2;
                    int i12 = i11 + 1;
                    bVarArr3[i11] = aVar.f36960d;
                    M.b(objArr2, jP2, c10);
                    M.b(objArr2, j18, aVar.f36959c);
                    j13 = 1;
                    j18++;
                    if (i12 >= iMin) {
                        break;
                    }
                    i11 = i12;
                } else {
                    j13 = 1;
                }
                jP2 += j13;
                j15 = j11;
                j17 = j12;
            }
            bVarArr = bVarArr3;
            jP2 = j18;
        } else {
            j11 = j15;
            j12 = j17;
            bVarArr = bVarArr2;
        }
        long jMax = Math.max(this.f36953i, Math.max(jP, jP2 - ((long) this.f36949e)));
        if (i10 == 0 && jMax < j12) {
            Object[] objArr3 = this.f36952h;
            Intrinsics.c(objArr3);
            if (Intrinsics.a(objArr3[((int) jMax) & (objArr3.length - 1)], M.f36969a)) {
                jP2++;
                jMax++;
            }
        }
        long j19 = jP2;
        u(jMax, this.f37527b == 0 ? j19 : j11, j19, j12);
        k();
        return bVarArr.length == 0 ? bVarArr : o(bVarArr);
    }
}
