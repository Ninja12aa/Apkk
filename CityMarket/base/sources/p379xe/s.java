package p379xe;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.a;
import p045cd.b;
import p077ed.c;
import p077ed.d;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.h;
import p316te.J;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u00032\u00020\u0004B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u001d\u0010\u0018\u001a\u00020\u00192\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001bH\u0014¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0014H\u0016J\u0016\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010 J%\u0010\u001e\u001a\u0004\u0018\u00010\u00192\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u001f\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\"J'\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010&J\u001a\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0019H\u0002R\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u00020\u00108\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lkotlinx/coroutines/flow/internal/SafeCollector;", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/coroutines/jvm/internal/ContinuationImpl;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "collector", "collectContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;)V", "callerFrame", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "getStackTraceElement", "Ljava/lang/StackTraceElement;", "collectContextSize", "", "lastEmissionContext", "completion_", "Lkotlin/coroutines/Continuation;", "", "context", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "invokeSuspend", "", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)Ljava/lang/Object;", "releaseIntercepted", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uCont", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)Ljava/lang/Object;", "checkContext", "currentContext", "previousContext", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "exceptionTransparencyViolated", Constants.EXCEPTION, "Lkotlinx/coroutines/flow/internal/DownstreamExceptionContext;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s<T> extends c implements InterfaceC3326f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3326f<T> f37576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f37577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public CoroutineContext f37579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public b<? super Unit> f37580e;

    /* JADX WARN: Multi-variable type inference failed */
    public s(@NotNull InterfaceC3326f<? super T> interfaceC3326f, @NotNull CoroutineContext coroutineContext) {
        super(p.f37572a, EmptyCoroutineContext.f31215a);
        this.f37576a = interfaceC3326f;
        this.f37577b = coroutineContext;
        this.f37578c = ((Number) coroutineContext.q0(0, new a(2))).intValue();
    }

    public final Object b(b<? super Unit> bVar, T t10) {
        CoroutineContext f36282c = bVar.getF36282c();
        J.c(f36282c);
        CoroutineContext coroutineContext = this.f37579d;
        if (coroutineContext != f36282c) {
            if (coroutineContext instanceof n) {
                throw new IllegalStateException(h.b("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((n) coroutineContext).f37571b + ", but then emission attempt of value '" + t10 + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) f36282c.q0(0, new K3.a(this, 1))).intValue() != this.f37578c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f37577b + ",\n\t\tbut emission happened in " + f36282c + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f37579d = f36282c;
        }
        this.f37580e = bVar;
        t.a aVar = t.f37581a;
        InterfaceC3326f<T> interfaceC3326f = this.f37576a;
        Intrinsics.d(interfaceC3326f, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        aVar.getClass();
        Object objEmit = interfaceC3326f.emit(t10, this);
        if (!Intrinsics.a(objEmit, CoroutineSingletons.COROUTINE_SUSPENDED)) {
            this.f37580e = null;
        }
        return objEmit;
    }

    @Override // p363we.InterfaceC3326f
    @Nullable
    public final Object emit(T t10, @NotNull b<? super Unit> frame) {
        try {
            Object objB = b(frame, t10);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objB == coroutineSingletons) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            return objB == coroutineSingletons ? objB : Unit.f31176a;
        } catch (Throwable th) {
            this.f37579d = new n(th, frame.getF36282c());
            throw th;
        }
    }

    @Override // p077ed.a, p077ed.d
    @Nullable
    public final d getCallerFrame() {
        b<? super Unit> bVar = this.f37580e;
        if (bVar instanceof d) {
            return (d) bVar;
        }
        return null;
    }

    @Override // p077ed.c, p045cd.b
    @NotNull
    /* JADX INFO: renamed from: getContext */
    public final CoroutineContext getF36282c() {
        CoroutineContext coroutineContext = this.f37579d;
        return coroutineContext == null ? EmptyCoroutineContext.f31215a : coroutineContext;
    }

    @Override // p077ed.a
    @Nullable
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p077ed.a
    @NotNull
    public final Object invokeSuspend(@NotNull Object result) {
        Throwable thB = Result.b(result);
        if (thB != null) {
            this.f37579d = new n(thB, getF36282c());
        }
        b<? super Unit> bVar = this.f37580e;
        if (bVar != null) {
            bVar.resumeWith(result);
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
