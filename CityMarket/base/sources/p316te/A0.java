package p316te;

import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p045cd.b;
import p061dd.a;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function2;
import p395ye.C3396i;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B8\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u000f\u001a\u00020\u000eH\u0014R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/LazyDeferredCoroutine;", "T", "Lkotlinx/coroutines/DeferredCoroutine;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)V", "continuation", "", "onStart", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class A0<T> extends N<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b<Unit> f36244d;

    public A0(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super G, ? super b<? super T>, ? extends Object> function2) {
        super(coroutineContext, false);
        this.f36244d = a.a(function2, this, this);
    }

    @Override // p316te.C3311w0
    public final void d0() throws Throwable {
        try {
            b bVarB = a.b(this.f36244d);
            Result.a aVar = Result.f10350b;
            C3396i.a(bVarB, Unit.f31176a);
        } catch (Throwable th) {
            th = th;
            if (th instanceof S) {
                th = ((S) th).f36266a;
            }
            Result.a aVar2 = Result.f10350b;
            resumeWith(q.a(th));
            throw th;
        }
    }
}
