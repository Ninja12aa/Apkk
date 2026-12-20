package p316te;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.C;
import p395ye.C3395h;
import p395ye.C3396i;

/* JADX INFO: renamed from: te.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lkotlinx/coroutines/ChildContinuation;", "Lkotlinx/coroutines/JobNode;", "child", "Lkotlinx/coroutines/CancellableContinuationImpl;", "<init>", "(Lkotlinx/coroutines/CancellableContinuationImpl;)V", "onCancelling", "", "getOnCancelling", "()Z", "invoke", "", "cause", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3295o extends AbstractC3309v0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final C3289l<?> f36333e;

    public C3295o(@NotNull C3289l<?> c3289l) {
        this.f36333e = c3289l;
    }

    @Override // p316te.AbstractC3309v0
    public final boolean j() {
        return true;
    }

    @Override // p316te.AbstractC3309v0
    public final void k(@Nullable Throwable th) {
        C3311w0 c3311w0I = i();
        C3289l<?> c3289l = this.f36333e;
        Throwable thO = c3289l.o(c3311w0I);
        if (c3289l.y()) {
            b<?> bVar = c3289l.f36327d;
            Intrinsics.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C3395h c3395h = (C3395h) bVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3395h.f38088h;
                Object obj = atomicReferenceFieldUpdater.get(c3395h);
                C c10 = C3396i.f38094b;
                if (Intrinsics.a(obj, c10)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c3395h, c10, thO)) {
                        if (atomicReferenceFieldUpdater.get(c3395h) != c10) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c3395h, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c3395h) == obj);
                }
            }
        }
        c3289l.s(thO);
        if (c3289l.y()) {
            return;
        }
        c3289l.m();
    }
}
