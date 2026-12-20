package p395ye;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.z;
import p316te.J;

/* JADX INFO: compiled from: LockFreeLinkedList.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\bH\u0002J\u0019\u0010\u0016\u001a\u00060\u0000j\u0002`\u00112\n\u0010\u0017\u001a\u00060\u0000j\u0002`\u0011H\u0082\u0010J\u0012\u0010\u0018\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u0011J\u001a\u0010\u001a\u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u00112\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001cJ \u0010 \u001a\u00020\u000b2\n\u0010\u0019\u001a\u00060\u0000j\u0002`\u00112\n\u0010\r\u001a\u00060\u0000j\u0002`\u0011H\u0001J\b\u0010!\u001a\u00020\u000bH\u0016J\u0010\u0010\"\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0011H\u0001J\u0014\u0010#\u001a\u00020\u001e2\n\u0010\r\u001a\u00060\u0000j\u0002`\u0011H\u0002J\u0011\u0010$\u001a\n\u0018\u00010\u0000j\u0004\u0018\u0001`\u0011H\u0082\u0010J%\u0010%\u001a\u00020\u001e2\n\u0010&\u001a\u00060\u0000j\u0002`\u00112\n\u0010\r\u001a\u00060\u0000j\u0002`\u0011H\u0000¢\u0006\u0002\b'J\b\u0010(\u001a\u00020)H\u0016R\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004R\u000f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005X\u0082\u0004R\u0011\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u0004R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0011\u0010\r\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0010\u001a\u00060\u0000j\u0002`\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0014\u001a\u00060\u0000j\u0002`\u00118F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006*"}, d2 = {"Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "", "<init>", "()V", "_next", "Lkotlinx/atomicfu/AtomicRef;", "_prev", "_removedRef", "Lkotlinx/coroutines/internal/Removed;", "removed", "isRemoved", "", "()Z", "next", "getNext", "()Ljava/lang/Object;", "nextNode", "Lkotlinx/coroutines/internal/Node;", "getNextNode", "()Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "prevNode", "getPrevNode", "findPrevNonRemoved", "current", "addOneIfEmpty", "node", "addLast", "permissionsBitmask", "", "close", "", "forbiddenElementsBit", "addNext", "remove", "removeOrNext", "finishAdd", "correctPrev", "validateNode", "prev", "validateNode$kotlinx_coroutines_core", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38106a = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38107b = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f38108c = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean d(@NotNull o oVar, int i10) {
        while (true) {
            o oVarE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38107b;
            if (oVarE == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    oVarE = (o) obj;
                    if (!oVarE.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(oVarE);
                }
            }
            if (oVarE instanceof m) {
                return (((m) oVarE).f38105d & i10) == 0 && oVarE.d(oVar, i10);
            }
            atomicReferenceFieldUpdater.set(oVar, oVarE);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f38106a;
            atomicReferenceFieldUpdater2.set(oVar, this);
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(oVarE, this, oVar)) {
                    oVar.f(this);
                    return true;
                }
            } while (atomicReferenceFieldUpdater2.get(oVarE) == this);
        }
    }

    public final o e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f38107b;
            o oVar = (o) atomicReferenceFieldUpdater2.get(this);
            o oVar2 = oVar;
            while (true) {
                o oVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = f38106a;
                    obj = atomicReferenceFieldUpdater.get(oVar2);
                    if (obj == this) {
                        if (oVar == oVar2) {
                            return oVar2;
                        }
                        while (!atomicReferenceFieldUpdater2.compareAndSet(this, oVar, oVar2)) {
                            if (atomicReferenceFieldUpdater2.get(this) != oVar) {
                                break;
                            }
                        }
                        return oVar2;
                    }
                    if (h()) {
                        return null;
                    }
                    if (!(obj instanceof w)) {
                        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        oVar3 = oVar2;
                        oVar2 = (o) obj;
                    } else {
                        if (oVar3 != null) {
                            break;
                        }
                        oVar2 = (o) atomicReferenceFieldUpdater2.get(oVar2);
                    }
                }
                o oVar4 = ((w) obj).f38125a;
                while (!atomicReferenceFieldUpdater.compareAndSet(oVar3, oVar2, oVar4)) {
                    if (atomicReferenceFieldUpdater.get(oVar3) != oVar2) {
                        break;
                    }
                }
                oVar2 = oVar3;
            }
        }
    }

    public final void f(o oVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f38107b;
            o oVar2 = (o) atomicReferenceFieldUpdater.get(oVar);
            if (f38106a.get(this) != oVar) {
                return;
            }
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(oVar, oVar2, this)) {
                    if (h()) {
                        oVar.e();
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(oVar) == oVar2);
        }
    }

    @NotNull
    public final o g() {
        o oVar;
        Object obj = f38106a.get(this);
        w wVar = obj instanceof w ? (w) obj : null;
        if (wVar != null && (oVar = wVar.f38125a) != null) {
            return oVar;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (o) obj;
    }

    public boolean h() {
        return f38106a.get(this) instanceof w;
    }

    @NotNull
    public String toString() {
        return new z(this) { // from class: ye.o.a
            @Override // p174kotlin.jvm.internal.z, p174kotlin.reflect.k
            public final Object l() {
                return this.receiver.getClass().getSimpleName();
            }
        } + '@' + J.d(this);
    }
}
