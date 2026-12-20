package p363we;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3289l;
import p316te.InterfaceC3301r0;
import p379xe.b;
import p379xe.d;
import p379xe.o;
import p379xe.r;
import p395ye.C;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\b\u0012\u0004\u0012\u0002H\u00010\u0006B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\bH\u0002J\u0015\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010 J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020\"H\u0016J\u001c\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0096@¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u0003H\u0014J\u001d\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030,2\u0006\u0010-\u001a\u00020\u000eH\u0014¢\u0006\u0002\u0010.J&\u0010/\u001a\b\u0012\u0004\u0012\u00028\u0000002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u000205H\u0016R\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fX\u0082\u0004R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\nR\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u00066"}, d2 = {"Lkotlinx/coroutines/flow/StateFlowImpl;", "T", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/StateFlowSlot;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "initialState", "", "<init>", "(Ljava/lang/Object;)V", "_state", "Lkotlinx/atomicfu/AtomicRef;", "sequence", "", "value", "getValue", "()Ljava/lang/Object;", "setValue", "compareAndSet", "", "expect", "update", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "updateState", "expectedState", "newState", "replayCache", "", "getReplayCache", "()Ljava/util/List;", "tryEmit", "(Ljava/lang/Object;)Z", "emit", "", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetReplayCache", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSlot", "createSlotArray", "", "size", "(I)[Lkotlinx/coroutines/flow/StateFlowSlot;", "fuse", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class V<T> extends b<X> implements F<T>, InterfaceC3325e, o<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36996f = AtomicReferenceFieldUpdater.newUpdater(V.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36997e;

    /* JADX INFO: compiled from: StateFlow.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", l = {389, 401, 406}, m = "collect", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public InterfaceC3326f f36998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public X f36999b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public InterfaceC3301r0 f37000c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f37001d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f37002e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f37003f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ V<T> f37004g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f37005h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(V<T> v10, p045cd.b<? super a> bVar) {
            super(bVar);
            this.f37004g = v10;
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37003f = obj;
            this.f37005h |= Integer.MIN_VALUE;
            return this.f37004g.collect(null, this);
        }
    }

    public V(@NotNull Object obj) {
        this._state$volatile = obj;
    }

    @Override // p379xe.o
    @NotNull
    public final InterfaceC3325e<T> b(@NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        C c10 = W.f37006a;
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? M.c(this, coroutineContext, i10, bufferOverflow) : this;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:14:0x0032, B:37:0x0088, B:39:0x0090, B:42:0x0097, B:43:0x009b, B:45:0x009e, B:55:0x00bf, B:58:0x00cf, B:47:0x00a4, B:51:0x00ab, B:21:0x0049, B:24:0x0052, B:36:0x0079), top: B:65:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:14:0x0032, B:37:0x0088, B:39:0x0090, B:42:0x0097, B:43:0x009b, B:45:0x009e, B:55:0x00bf, B:58:0x00cf, B:47:0x00a4, B:51:0x00ab, B:21:0x0049, B:24:0x0052, B:36:0x0079), top: B:65:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a4 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:14:0x0032, B:37:0x0088, B:39:0x0090, B:42:0x0097, B:43:0x009b, B:45:0x009e, B:55:0x00bf, B:58:0x00cf, B:47:0x00a4, B:51:0x00ab, B:21:0x0049, B:24:0x0052, B:36:0x0079), top: B:65:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:14:0x0032, B:37:0x0088, B:39:0x0090, B:42:0x0097, B:43:0x009b, B:45:0x009e, B:55:0x00bf, B:58:0x00cf, B:47:0x00a4, B:51:0x00ab, B:21:0x0049, B:24:0x0052, B:36:0x0079), top: B:65:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2, types: [xe.d] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6, types: [we.X] */
    /* JADX WARN: Type inference failed for: r5v7, types: [we.X] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [we.f] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [we.f] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00ce -> B:37:0x0088). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x00df -> B:37:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:39:0x0090
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p363we.InterfaceC3325e
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object collect(@org.jetbrains.annotations.NotNull p363we.InterfaceC3326f<? super T> r10, @org.jetbrains.annotations.NotNull p045cd.b<?> r11) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p363we.V.collect(we.f, cd.b):java.lang.Object");
    }

    @Override // p379xe.b
    public final d d() {
        return new X();
    }

    @Override // p363we.E
    public final void e() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // p363we.InterfaceC3326f
    @Nullable
    public final Object emit(T t10, @NotNull p045cd.b<? super Unit> bVar) {
        setValue(t10);
        return Unit.f31176a;
    }

    @Override // p363we.E
    public final boolean f(T t10) {
        setValue(t10);
        return true;
    }

    @Override // p379xe.b
    public final d[] g() {
        return new X[2];
    }

    @Override // p363we.F
    public final T getValue() {
        C c10 = r.f37575a;
        T t10 = (T) f36996f.get(this);
        if (t10 == c10) {
            return null;
        }
        return t10;
    }

    public final boolean j(T t10, T t11) {
        if (t10 == null) {
            t10 = (T) r.f37575a;
        }
        if (t11 == null) {
            t11 = (T) r.f37575a;
        }
        return k(t10, t11);
    }

    public final boolean k(Object obj, Object obj2) {
        int i10;
        Object obj3;
        C c10;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36996f;
            Object obj4 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !Intrinsics.a(obj4, obj)) {
                return false;
            }
            if (Intrinsics.a(obj4, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.f36997e;
            if ((i11 & 1) != 0) {
                this.f36997e = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f36997e = i12;
            Object obj5 = this.f37526a;
            Unit unit = Unit.f31176a;
            while (true) {
                X[] xArr = (X[]) obj5;
                if (xArr != null) {
                    for (X x10 : xArr) {
                        if (x10 != null) {
                            AtomicReference<Object> atomicReference = x10.f37008a;
                            while (true) {
                                Object obj6 = atomicReference.get();
                                if (obj6 == null || obj6 == (c10 = W.f37007b)) {
                                    break;
                                }
                                C c11 = W.f37006a;
                                if (obj6 != c11) {
                                    do {
                                        if (atomicReference.compareAndSet(obj6, c11)) {
                                            Unit unit2 = Unit.f31176a;
                                            Result.a aVar = Result.f10350b;
                                            ((C3289l) obj6).resumeWith(unit2);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj6);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj6, c10)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj6);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f36997e;
                    if (i10 == i12) {
                        this.f36997e = i12 + 1;
                        return true;
                    }
                    obj3 = this.f37526a;
                    Unit unit3 = Unit.f31176a;
                }
                obj5 = obj3;
                i12 = i10;
            }
        }
    }

    @Override // p363we.F
    public final void setValue(T t10) {
        if (t10 == null) {
            t10 = (T) r.f37575a;
        }
        k(null, t10);
    }
}
