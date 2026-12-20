package p316te;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.o;
import p395ye.w;

/* JADX INFO: renamed from: te.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH&R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001c"}, d2 = {"Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/Incomplete;", "<init>", "()V", "job", "Lkotlinx/coroutines/JobSupport;", "getJob", "()Lkotlinx/coroutines/JobSupport;", "setJob", "(Lkotlinx/coroutines/JobSupport;)V", "onCancelling", "", "getOnCancelling", "()Z", "isActive", "list", "Lkotlinx/coroutines/NodeList;", "getList", "()Lkotlinx/coroutines/NodeList;", "dispose", "", "toString", "", "invoke", "cause", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractC3309v0 extends o implements Z, InterfaceC3292m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C3311w0 f36351d;

    @Override // p316te.InterfaceC3292m0
    /* JADX INFO: renamed from: a */
    public final boolean getF36295a() {
        return true;
    }

    @Override // p316te.InterfaceC3292m0
    @Nullable
    /* JADX INFO: renamed from: b */
    public final D0 getF36362a() {
        return null;
    }

    @Override // p316te.Z
    public final void dispose() {
        C3311w0 c3311w0I = i();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3311w0.f36352a;
            Object obj = atomicReferenceFieldUpdater.get(c3311w0I);
            if (obj instanceof AbstractC3309v0) {
                if (obj != this) {
                    return;
                }
                C3272c0 c3272c0 = C3317z0.f36378g;
                while (!atomicReferenceFieldUpdater.compareAndSet(c3311w0I, obj, c3272c0)) {
                    if (atomicReferenceFieldUpdater.get(c3311w0I) != obj) {
                    }
                }
                return;
            }
            if (!(obj instanceof InterfaceC3292m0) || ((InterfaceC3292m0) obj).getF36362a() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = o.f38106a;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof w) {
                    o oVar = ((w) obj2).f38125a;
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                o oVar2 = (o) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = o.f38108c;
                w wVar = (w) atomicReferenceFieldUpdater3.get(oVar2);
                if (wVar == null) {
                    wVar = new w(oVar2);
                    atomicReferenceFieldUpdater3.set(oVar2, wVar);
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, wVar)) {
                        oVar2.e();
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
            }
        }
    }

    @NotNull
    public InterfaceC3301r0 getParent() {
        return i();
    }

    @NotNull
    public final C3311w0 i() {
        C3311w0 c3311w0 = this.f36351d;
        if (c3311w0 != null) {
            return c3311w0;
        }
        Intrinsics.l("job");
        throw null;
    }

    public abstract boolean j();

    public abstract void k(@Nullable Throwable th);

    @Override // p395ye.o
    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + '@' + J.d(this) + "[job@" + J.d(i()) + ']';
    }
}
