package p316te;

import Ae.g;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.C3395h;
import p395ye.E;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\f\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\f\u001a\u0004\u0018\u00010\rH ¢\u0006\u0002\b\u000eJ\u001f\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0010¢\u0006\u0002\b\u0014J\u001f\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0010¢\u0006\u0002\b\u001aJ\u0006\u0010\u001b\u001a\u00020\u0010J\u0015\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u001eR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX \u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u001f"}, d2 = {"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", "", "<init>", "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "takeState", "", "takeState$kotlinx_coroutines_core", "cancelCompletedResult", "", "takenState", "cause", "", "cancelCompletedResult$kotlinx_coroutines_core", "getSuccessfulResult", "state", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getExceptionalResult", "getExceptionalResult$kotlinx_coroutines_core", "run", "handleFatalException", Constants.EXCEPTION, "handleFatalException$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class U<T> extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36270c;

    public U(int i10) {
        this.f36270c = i10;
    }

    public void a(@NotNull CancellationException cancellationException) {
    }

    @NotNull
    public abstract b<T> b();

    @Nullable
    public Throwable e(@Nullable Object obj) {
        C3308v c3308v = obj instanceof C3308v ? (C3308v) obj : null;
        if (c3308v != null) {
            return c3308v.f36350a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T f(@Nullable Object obj) {
        return obj;
    }

    public final void g(@NotNull Throwable th) {
        E.a(new I("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), b().getF37585b());
    }

    @Nullable
    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b<T> bVarB = b();
            Intrinsics.d(bVarB, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            C3395h c3395h = (C3395h) bVarB;
            b<T> bVar = c3395h.f38090e;
            Object obj = c3395h.f38092g;
            CoroutineContext f37585b = bVar.getF37585b();
            Object objC = E.c(f37585b, obj);
            InterfaceC3301r0 interfaceC3301r0 = null;
            X0<?> x0C = objC != E.f38071a ? B.c(bVar, f37585b, objC) : null;
            try {
                CoroutineContext f37585b2 = bVar.getF37585b();
                Object objI = i();
                Throwable thE = e(objI);
                if (thE == null && V.a(this.f36270c)) {
                    interfaceC3301r0 = (InterfaceC3301r0) f37585b2.j(InterfaceC3301r0.f36340i3);
                }
                if (interfaceC3301r0 != null && !interfaceC3301r0.a()) {
                    CancellationException cancellationExceptionO = interfaceC3301r0.o();
                    a(cancellationExceptionO);
                    Result.a aVar = Result.f10350b;
                    bVar.resumeWith(q.a(cancellationExceptionO));
                } else if (thE != null) {
                    Result.a aVar2 = Result.f10350b;
                    bVar.resumeWith(q.a(thE));
                } else {
                    Result.a aVar3 = Result.f10350b;
                    bVar.resumeWith(f(objI));
                }
                Unit unit = Unit.f31176a;
            } finally {
                if (x0C == null || x0C.u0()) {
                    E.a(f37585b, objC);
                }
            }
        } catch (S e10) {
            E.a(e10.f36266a, b().getF37585b());
        } catch (Throwable th) {
            g(th);
        }
    }
}
