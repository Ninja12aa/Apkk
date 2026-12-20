package p316te;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.n;
import p395ye.C;
import p395ye.C3395h;
import p395ye.C3396i;
import p395ye.z;

/* JADX INFO: renamed from: te.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020!H\u0002J\b\u0010,\u001a\u00020!H\u0001J\u0015\u00100\u001a\n\u0018\u000101j\u0004\u0018\u0001`2H\u0016¢\u0006\u0002\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\u0017H\u0010¢\u0006\u0002\b5J\u001f\u00106\u001a\u00020*2\b\u00107\u001a\u0004\u0018\u00010\u00172\u0006\u00108\u001a\u000209H\u0010¢\u0006\u0002\b:J\u0010\u0010;\u001a\u00020!2\u0006\u00108\u001a\u000209H\u0002J\u0012\u0010<\u001a\u00020!2\b\u00108\u001a\u0004\u0018\u000109H\u0016J\u0015\u0010=\u001a\u00020*2\u0006\u00108\u001a\u000209H\u0000¢\u0006\u0002\b>J\u0017\u0010?\u001a\u00020*2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020*0AH\u0082\bJ\u0018\u0010B\u001a\u00020*2\u0006\u0010C\u001a\u00020D2\b\u00108\u001a\u0004\u0018\u000109J\u001e\u0010E\u001a\u00020*2\n\u0010F\u001a\u0006\u0012\u0002\b\u00030G2\b\u00108\u001a\u0004\u0018\u000109H\u0002Jn\u0010H\u001a\u00020*\"\u0004\b\u0001\u0010I2K\u0010J\u001aG\u0012\u0013\u0012\u001109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011HI¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020*0K2\u0006\u00108\u001a\u0002092\u0006\u0010N\u001a\u0002HI¢\u0006\u0002\u0010OJ\u0010\u0010P\u001a\u0002092\u0006\u0010Q\u001a\u00020RH\u0016J\b\u0010S\u001a\u00020!H\u0002J\b\u0010T\u001a\u00020!H\u0002J\n\u0010U\u001a\u0004\u0018\u00010\u0017H\u0001J\n\u0010V\u001a\u0004\u0018\u00010\u0019H\u0002J\r\u0010W\u001a\u00020*H\u0000¢\u0006\u0002\bXJ\u001b\u0010Y\u001a\u00020*2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00028\u00000[H\u0016¢\u0006\u0002\u0010\\J:\u0010]\u001a\u00020*2\u0006\u0010N\u001a\u00028\u00002#\u0010J\u001a\u001f\u0012\u0013\u0012\u001109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020*\u0018\u00010^H\u0016¢\u0006\u0002\u0010_Jn\u0010]\u001a\u00020*\"\b\b\u0001\u0010I*\u00028\u00002\u0006\u0010N\u001a\u0002HI2M\u0010J\u001aI\u0012\u0013\u0012\u001109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011HI¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020*\u0018\u00010KH\u0016¢\u0006\u0002\u0010`J\u001c\u0010a\u001a\u00020*2\n\u0010F\u001a\u0006\u0012\u0002\b\u00030G2\u0006\u0010b\u001a\u00020\nH\u0016J1\u0010a\u001a\u00020*2'\u0010C\u001a#\u0012\u0015\u0012\u0013\u0018\u000109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0004\u0012\u00020*0^j\u0002`cH\u0016J\u0015\u0010d\u001a\u00020*2\u0006\u0010C\u001a\u00020DH\u0000¢\u0006\u0002\beJ\u0010\u0010f\u001a\u00020*2\u0006\u0010C\u001a\u00020\u0017H\u0002J\u001a\u0010g\u001a\u00020*2\u0006\u0010C\u001a\u00020\u00172\b\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010h\u001a\u00020*2\u0006\u0010i\u001a\u00020\nH\u0002J\u0086\u0001\u0010j\u001a\u0004\u0018\u00010\u0017\"\u0004\b\u0001\u0010I2\u0006\u0010\u001d\u001a\u00020k2\u0006\u0010l\u001a\u0002HI2\u0006\u0010\t\u001a\u00020\n2M\u0010J\u001aI\u0012\u0013\u0012\u001109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011HI¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020*\u0018\u00010K2\b\u0010m\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010nJv\u0010o\u001a\u00020*\"\u0004\b\u0001\u0010I2\u0006\u0010l\u001a\u0002HI2\u0006\u0010\t\u001a\u00020\n2O\b\u0002\u0010J\u001aI\u0012\u0013\u0012\u001109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011HI¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020*\u0018\u00010KH\u0000¢\u0006\u0004\bp\u0010qJv\u0010r\u001a\u0004\u0018\u00010s\"\u0004\b\u0001\u0010I2\u0006\u0010l\u001a\u0002HI2\b\u0010m\u001a\u0004\u0018\u00010\u00172M\u0010J\u001aI\u0012\u0013\u0012\u001109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011HI¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020*\u0018\u00010KH\u0002¢\u0006\u0002\u0010tJ\u0012\u0010u\u001a\u00020v2\b\u0010l\u001a\u0004\u0018\u00010\u0017H\u0002J\b\u0010w\u001a\u00020*H\u0002J\r\u0010x\u001a\u00020*H\u0000¢\u0006\u0002\byJ!\u0010T\u001a\u0004\u0018\u00010\u00172\u0006\u0010N\u001a\u00028\u00002\b\u0010m\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0002\u0010zJz\u0010T\u001a\u0004\u0018\u00010\u0017\"\b\b\u0001\u0010I*\u00028\u00002\u0006\u0010N\u001a\u0002HI2\b\u0010m\u001a\u0004\u0018\u00010\u00172M\u0010J\u001aI\u0012\u0013\u0012\u001109¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(8\u0012\u0013\u0012\u0011HI¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(N\u0012\u0013\u0012\u00110\u0010¢\u0006\f\bL\u0012\b\bM\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020*\u0018\u00010KH\u0016¢\u0006\u0002\u0010{J\u0012\u0010|\u001a\u0004\u0018\u00010\u00172\u0006\u0010}\u001a\u000209H\u0016J\u0010\u0010~\u001a\u00020*2\u0006\u0010\u007f\u001a\u00020\u0017H\u0016J\u001c\u0010\u0080\u0001\u001a\u00020**\u00030\u0081\u00012\u0006\u0010N\u001a\u00028\u0000H\u0016¢\u0006\u0003\u0010\u0082\u0001J\u0016\u0010\u0083\u0001\u001a\u00020**\u00030\u0081\u00012\u0006\u0010}\u001a\u000209H\u0016J\"\u0010\u0084\u0001\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0010¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u0001092\b\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0010¢\u0006\u0003\b\u0088\u0001J\t\u0010\u0089\u0001\u001a\u00020&H\u0016J\t\u0010\u008a\u0001\u001a\u00020&H\u0014R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\t\u0010\u0013\u001a\u00020\u0014X\u0082\u0004R\u0011\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0082\u0004R\u0011\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0016X\u0082\u0004R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"R\u0014\u0010#\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\"R\u0014\u0010%\u001a\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001c\u0010-\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u0006\u008b\u0001"}, d2 = {"Lkotlinx/coroutines/CancellableContinuationImpl;", "T", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/Waiter;", "delegate", "Lkotlin/coroutines/Continuation;", "resumeMode", "", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "_decisionAndIndex", "Lkotlinx/atomicfu/AtomicInt;", "_state", "Lkotlinx/atomicfu/AtomicRef;", "", "_parentHandle", "Lkotlinx/coroutines/DisposableHandle;", "parentHandle", "getParentHandle", "()Lkotlinx/coroutines/DisposableHandle;", "state", "getState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "isActive", "", "()Z", "isCompleted", "isCancelled", "stateDebugRepresentation", "", "getStateDebugRepresentation", "()Ljava/lang/String;", "initCancellability", "", "isReusable", "resetStateReusable", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "()Ljava/lang/StackTraceElement;", "takeState", "takeState$kotlinx_coroutines_core", "cancelCompletedResult", "takenState", "cause", "", "cancelCompletedResult$kotlinx_coroutines_core", "cancelLater", "cancel", "parentCancelled", "parentCancelled$kotlinx_coroutines_core", "callCancelHandlerSafely", "block", "Lkotlin/Function0;", "callCancelHandler", "handler", "Lkotlinx/coroutines/CancelHandler;", "callSegmentOnCancellation", "segment", "Lkotlinx/coroutines/internal/Segment;", "callOnCancellation", "R", "onCancellation", "Lkotlin/Function3;", "Lkotlin/ParameterName;", Constants.NAME, "value", "(Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Ljava/lang/Object;)V", "getContinuationCancellationCause", "parent", "Lkotlinx/coroutines/Job;", "trySuspend", "tryResume", "getResult", "installParentHandle", "releaseClaimedReusableContinuation", "releaseClaimedReusableContinuation$kotlinx_coroutines_core", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "resume", "Lkotlin/Function1;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "invokeOnCancellation", "index", "Lkotlinx/coroutines/CompletionHandler;", "invokeOnCancellationInternal", "invokeOnCancellationInternal$kotlinx_coroutines_core", "invokeOnCancellationImpl", "multipleHandlersError", "dispatchResume", "mode", "resumedState", "Lkotlinx/coroutines/NotCompleted;", "proposedUpdate", "idempotent", "(Lkotlinx/coroutines/NotCompleted;Ljava/lang/Object;ILkotlin/jvm/functions/Function3;Ljava/lang/Object;)Ljava/lang/Object;", "resumeImpl", "resumeImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function3;)V", "tryResumeImpl", "Lkotlinx/coroutines/internal/Symbol;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/internal/Symbol;", "alreadyResumedError", "", "detachChildIfNonReusable", "detachChild", "detachChild$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "tryResumeWithException", io.flutter.plugins.firebase.crashlytics.Constants.EXCEPTION, "completeResume", "token", "resumeUndispatched", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getExceptionalResult", "getExceptionalResult$kotlinx_coroutines_core", "toString", "nameString", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class C3289l<T> extends U<T> implements InterfaceC3285j<T>, d, Z0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f36324f = AtomicIntegerFieldUpdater.newUpdater(C3289l.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36325g = AtomicReferenceFieldUpdater.newUpdater(C3289l.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f36326h = AtomicReferenceFieldUpdater.newUpdater(C3289l.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b<T> f36327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f36328e;

    /* JADX WARN: Multi-variable type inference failed */
    public C3289l(@NotNull b<? super T> bVar, int i10) {
        super(i10);
        this.f36327d = bVar;
        this.f36328e = bVar.getF36282c();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C3269b.f36286a;
    }

    public static Object D(G0 g10, Object obj, int i10, n nVar) {
        if ((obj instanceof C3308v) || !V.a(i10)) {
            return obj;
        }
        if (nVar != null || (g10 instanceof InterfaceC3283i)) {
            return new C3306u(obj, g10 instanceof InterfaceC3283i ? (InterfaceC3283i) g10 : null, nVar, null, null, 16, null);
        }
        return obj;
    }

    public static void z(G0 g10, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + g10 + ", already has " + obj).toString());
    }

    @NotNull
    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        b<T> bVar = this.f36327d;
        Throwable th = null;
        C3395h c3395h = bVar instanceof C3395h ? (C3395h) bVar : null;
        if (c3395h != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3395h.f38088h;
                Object obj = atomicReferenceFieldUpdater.get(c3395h);
                C c10 = C3396i.f38094b;
                if (obj != c10) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c3395h, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c3395h) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c3395h, c10, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c3395h) == c10);
            }
            if (th == null) {
                return;
            }
            m();
            s(th);
        }
    }

    public final <R> void C(R r10, int i10, @Nullable n<? super Throwable, ? super R, ? super CoroutineContext, Unit> nVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36325g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof G0)) {
                if (obj instanceof C3293n) {
                    C3293n c3293n = (C3293n) obj;
                    c3293n.getClass();
                    if (C3293n.f36331c.compareAndSet(c3293n, 0, 1)) {
                        if (nVar != null) {
                            k(nVar, c3293n.f36350a, r10);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + r10).toString());
            }
            Object objD = D((G0) obj, r10, i10, nVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, objD)) {
                    if (!y()) {
                        m();
                    }
                    n(i10);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final C E(n nVar, Object obj) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36325g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof G0)) {
                boolean z10 = obj2 instanceof C3306u;
                return null;
            }
            Object objD = D((G0) obj2, obj, this.f36270c, nVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objD)) {
                    if (!y()) {
                        m();
                    }
                    return C3291m.f36330a;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // p316te.U
    public final void a(@NotNull CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36325g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof G0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C3308v) {
                return;
            }
            if (!(obj instanceof C3306u)) {
                C3306u c3306u = new C3306u(obj, null, null, null, cancellationException, 14, null);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3306u)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C3306u c3306u2 = (C3306u) obj;
            if (c3306u2.f36348e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C3306u c3306uA = C3306u.a(c3306u2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c3306uA)) {
                    InterfaceC3283i interfaceC3283i = c3306u2.f36345b;
                    if (interfaceC3283i != null) {
                        j(interfaceC3283i, cancellationException);
                    }
                    n<Throwable, R, CoroutineContext, Unit> nVar = c3306u2.f36346c;
                    if (nVar != 0) {
                        k(nVar, cancellationException, c3306u2.f36344a);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    @Override // p316te.U
    @NotNull
    public final b<T> b() {
        return this.f36327d;
    }

    @Override // p316te.Z0
    public final void c(@NotNull z<?> zVar, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f36324f;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        x(zVar);
    }

    @Override // p316te.InterfaceC3285j
    public final void d(@Nullable n nVar, Object obj) {
        C(obj, this.f36270c, nVar);
    }

    @Override // p316te.U
    @Nullable
    public final Throwable e(@Nullable Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p316te.U
    public final <T> T f(@Nullable Object obj) {
        return obj instanceof C3306u ? (T) ((C3306u) obj).f36344a : obj;
    }

    @Override // p077ed.d
    @Nullable
    public final d getCallerFrame() {
        b<T> bVar = this.f36327d;
        if (bVar instanceof d) {
            return (d) bVar;
        }
        return null;
    }

    @Override // p045cd.b
    @NotNull
    /* JADX INFO: renamed from: getContext, reason: from getter */
    public final CoroutineContext getF36282c() {
        return this.f36328e;
    }

    @Override // p316te.InterfaceC3285j
    public final void h(@NotNull C c10, Unit unit) {
        b<T> bVar = this.f36327d;
        C3395h c3395h = bVar instanceof C3395h ? (C3395h) bVar : null;
        C(unit, (c3395h != null ? c3395h.f38089d : null) == c10 ? 4 : this.f36270c, null);
    }

    @Override // p316te.U
    @Nullable
    public final Object i() {
        return f36325g.get(this);
    }

    public final void j(@NotNull InterfaceC3283i interfaceC3283i, @Nullable Throwable th) {
        try {
            interfaceC3283i.b(th);
        } catch (Throwable th2) {
            E.a(new C3310w("Exception in invokeOnCancellation handler for " + this, th2), this.f36328e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void k(@NotNull n<? super Throwable, ? super R, ? super CoroutineContext, Unit> nVar, @NotNull Throwable th, R r10) {
        CoroutineContext coroutineContext = this.f36328e;
        try {
            nVar.a(th, r10, coroutineContext);
        } catch (Throwable th2) {
            E.a(new C3310w("Exception in resume onCancellation handler for " + this, th2), coroutineContext);
        }
    }

    public final void l(z<?> zVar, Throwable th) {
        CoroutineContext coroutineContext = this.f36328e;
        int i10 = f36324f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            zVar.h(coroutineContext, i10);
        } catch (Throwable th2) {
            E.a(new C3310w("Exception in invokeOnCancellation handler for " + this, th2), coroutineContext);
        }
    }

    public final void m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36326h;
        Z z10 = (Z) atomicReferenceFieldUpdater.get(this);
        if (z10 == null) {
            return;
        }
        z10.dispose();
        atomicReferenceFieldUpdater.set(this, F0.f36252a);
    }

    public final void n(int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f36324f;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z10 = i10 == 4;
                b<T> bVar = this.f36327d;
                if (z10 || !(bVar instanceof C3395h) || V.a(i10) != V.a(this.f36270c)) {
                    V.b(this, bVar, z10);
                    return;
                }
                C3395h c3395h = (C3395h) bVar;
                C c10 = c3395h.f38089d;
                CoroutineContext f36328e = c3395h.f38090e.getF36282c();
                if (C3396i.c(c10, f36328e)) {
                    C3396i.b(c10, f36328e, this);
                    return;
                }
                P0.f36260a.getClass();
                AbstractC3274d0 abstractC3274d0A = P0.a();
                if (abstractC3274d0A.g1()) {
                    abstractC3274d0A.e1(this);
                    return;
                }
                abstractC3274d0A.f1(true);
                try {
                    V.b(this, bVar, true);
                    do {
                    } while (abstractC3274d0A.i1());
                } catch (Throwable th) {
                    try {
                        g(th);
                    } finally {
                        abstractC3274d0A.d1(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 1073741824 + (536870911 & i11)));
    }

    @NotNull
    public Throwable o(@NotNull C3311w0 c3311w0) {
        return c3311w0.o();
    }

    @Override // p316te.InterfaceC3285j
    @Nullable
    public final C p(@NotNull Throwable th) {
        return E(null, new C3308v(th, false, 2, null));
    }

    @Override // p316te.InterfaceC3285j
    @Nullable
    public final C q(@Nullable n nVar, Object obj) {
        return E(nVar, obj);
    }

    @Nullable
    public final Object r() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        boolean zY = y();
        do {
            atomicIntegerFieldUpdater = f36324f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zY) {
                    B();
                }
                Object obj = f36325g.get(this);
                if (obj instanceof C3308v) {
                    throw ((C3308v) obj).f36350a;
                }
                if (V.a(this.f36270c)) {
                    InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) this.f36328e.j(InterfaceC3301r0.f36340i3);
                    if (interfaceC3301r0 != null && !interfaceC3301r0.a()) {
                        CancellationException cancellationExceptionO = interfaceC3301r0.o();
                        a(cancellationExceptionO);
                        throw cancellationExceptionO;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        if (((Z) f36326h.get(this)) == null) {
            u();
        }
        if (zY) {
            B();
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // p045cd.b
    public final void resumeWith(@NotNull Object result) {
        Throwable thB = Result.b(result);
        if (thB != null) {
            result = new C3308v(thB, false, 2, null);
        }
        C(result, this.f36270c, null);
    }

    @Override // p316te.InterfaceC3285j
    public final boolean s(@Nullable Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36325g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof G0)) {
                return false;
            }
            C3293n c3293n = new C3293n(this, th, (obj instanceof InterfaceC3283i) || (obj instanceof z));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c3293n)) {
                    G0 g10 = (G0) obj;
                    if (g10 instanceof InterfaceC3283i) {
                        j((InterfaceC3283i) obj, th);
                    } else if (g10 instanceof z) {
                        l((z) obj, th);
                    }
                    if (!y()) {
                        m();
                    }
                    n(this.f36270c);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public final void t() {
        Z zU = u();
        if (zU == null || (f36325g.get(this) instanceof G0)) {
            return;
        }
        zU.dispose();
        f36326h.set(this, F0.f36252a);
    }

    @NotNull
    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A());
        sb2.append('(');
        sb2.append(J.g(this.f36327d));
        sb2.append("){");
        Object obj = f36325g.get(this);
        if (obj instanceof G0) {
            str = "Active";
        } else {
            str = obj instanceof C3293n ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(J.d(this));
        return sb2.toString();
    }

    public final Z u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) this.f36328e.j(InterfaceC3301r0.f36340i3);
        if (interfaceC3301r0 == null) {
            return null;
        }
        Z zF = J.f(interfaceC3301r0, true, new C3295o(this));
        do {
            atomicReferenceFieldUpdater = f36326h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, zF)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return zF;
    }

    @Override // p316te.InterfaceC3285j
    public final void v(@NotNull Object obj) {
        n(this.f36270c);
    }

    public final void w(@NotNull Function1<? super Throwable, Unit> function1) {
        x(new InterfaceC3283i.a(function1));
    }

    public final void x(G0 g10) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f36325g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C3269b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, g10)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if ((obj instanceof InterfaceC3283i) || (obj instanceof z)) {
                z(g10, obj);
                throw null;
            }
            if (obj instanceof C3308v) {
                C3308v c3308v = (C3308v) obj;
                c3308v.getClass();
                if (!C3308v.f36349b.compareAndSet(c3308v, 0, 1)) {
                    z(g10, obj);
                    throw null;
                }
                if (obj instanceof C3293n) {
                    if (!(obj instanceof C3308v)) {
                        c3308v = null;
                    }
                    Throwable th = c3308v != null ? c3308v.f36350a : null;
                    if (g10 instanceof InterfaceC3283i) {
                        j((InterfaceC3283i) g10, th);
                        return;
                    } else {
                        l((z) g10, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C3306u)) {
                if (g10 instanceof z) {
                    return;
                }
                C3306u c3306u = new C3306u(obj, (InterfaceC3283i) g10, null, null, null, 28, null);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3306u)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C3306u c3306u2 = (C3306u) obj;
            if (c3306u2.f36345b != null) {
                z(g10, obj);
                throw null;
            }
            if (g10 instanceof z) {
                return;
            }
            InterfaceC3283i interfaceC3283i = (InterfaceC3283i) g10;
            Throwable th2 = c3306u2.f36348e;
            if (th2 != null) {
                j(interfaceC3283i, th2);
                return;
            }
            C3306u c3306uA = C3306u.a(c3306u2, interfaceC3283i, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3306uA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    public final boolean y() {
        if (this.f36270c == 2) {
            b<T> bVar = this.f36327d;
            Intrinsics.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (C3395h.f38088h.get((C3395h) bVar) != null) {
                return true;
            }
        }
        return false;
    }
}
