package p316te;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.d;
import p395ye.E;
import p395ye.y;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0012\u001a\u00020\u000eJ\b\u0010\u0013\u001a\u00020\u0010H\u0016J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\u0016\u001a\u00020\u0010H\u0002R\"\u0010\t\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lkotlinx/coroutines/UndispatchedCoroutine;", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "context", "Lkotlin/coroutines/CoroutineContext;", "uCont", "Lkotlin/coroutines/Continuation;", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "threadStateToRecover", "Ljava/lang/ThreadLocal;", "Lkotlin/Pair;", "", "threadLocalIsSet", "", "saveThreadContext", "", "oldValue", "clearThreadContext", "afterCompletionUndispatched", "afterResume", "state", "clearThreadLocal", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class X0<T> extends y<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final ThreadLocal<Pair<CoroutineContext, Object>> f36279e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public X0(@NotNull CoroutineContext coroutineContext, @NotNull b<? super T> bVar) {
        Y0 y10 = Y0.f36281a;
        super(coroutineContext.j(y10) == null ? coroutineContext.k(y10) : coroutineContext, bVar);
        this.f36279e = new ThreadLocal<>();
        if (bVar.getF37585b().j(d.f31213f3) instanceof C) {
            return;
        }
        Object objC = E.c(coroutineContext, null);
        E.a(coroutineContext, objC);
        w0(coroutineContext, objC);
    }

    @Override // p395ye.y
    public final void t0() {
        v0();
    }

    public final boolean u0() {
        boolean z10 = this.threadLocalIsSet && this.f36279e.get() == null;
        this.f36279e.remove();
        return !z10;
    }

    public final void v0() {
        if (this.threadLocalIsSet) {
            Pair<CoroutineContext, Object> pair = this.f36279e.get();
            if (pair != null) {
                E.a(pair.f31174a, pair.f31175b);
            }
            this.f36279e.remove();
        }
    }

    public final void w0(@NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        this.threadLocalIsSet = true;
        this.f36279e.set(new Pair<>(coroutineContext, obj));
    }

    @Override // p395ye.y, p316te.C3311w0
    public final void x(@Nullable Object obj) {
        v0();
        Object objA = C3312x.a(obj);
        b<T> bVar = this.f38126d;
        CoroutineContext f36282c = bVar.getF37585b();
        Object objC = E.c(f36282c, null);
        X0<?> x0C = objC != E.f38071a ? B.c(bVar, f36282c, objC) : null;
        try {
            bVar.resumeWith(objA);
            Unit unit = Unit.f31176a;
        } finally {
            if (x0C == null || x0C.u0()) {
                E.a(f36282c, objC);
            }
        }
    }
}
