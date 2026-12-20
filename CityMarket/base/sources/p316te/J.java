package p316te;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.coroutines.CoroutineContext;
import p395ye.C;
import p395ye.C3395h;
import p395ye.C3396i;

/* JADX INFO: compiled from: DebugStrings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class J {
    public static C3305t0 a() {
        return new C3305t0(null);
    }

    public static final void b(@NotNull CoroutineContext coroutineContext, @Nullable CancellationException cancellationException) {
        InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) coroutineContext.j(InterfaceC3301r0.f36340i3);
        if (interfaceC3301r0 != null) {
            interfaceC3301r0.b(cancellationException);
        }
    }

    public static final void c(@NotNull CoroutineContext coroutineContext) {
        InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) coroutineContext.j(InterfaceC3301r0.f36340i3);
        if (interfaceC3301r0 != null && !interfaceC3301r0.a()) {
            throw interfaceC3301r0.o();
        }
    }

    @NotNull
    public static final String d(@NotNull Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    @NotNull
    public static final C3289l e(@NotNull b bVar) {
        C3289l c3289l;
        C3289l c3289l2;
        if (!(bVar instanceof C3395h)) {
            return new C3289l(bVar, 1);
        }
        C3395h c3395h = (C3395h) bVar;
        c3395h.getClass();
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C3395h.f38088h;
            Object obj = atomicReferenceFieldUpdater.get(c3395h);
            c3289l = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c3395h, C3396i.f38094b);
                c3289l2 = null;
                break;
            }
            if (obj instanceof C3289l) {
                C c10 = C3396i.f38094b;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(c3395h, obj, c10)) {
                        c3289l2 = (C3289l) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(c3395h) == obj);
            } else if (obj != C3396i.f38094b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c3289l2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C3289l.f36325g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c3289l2);
            if (!(obj2 instanceof C3306u) || ((C3306u) obj2).f36347d == null) {
                C3289l.f36324f.set(c3289l2, 536870911);
                atomicReferenceFieldUpdater2.set(c3289l2, C3269b.f36286a);
                c3289l = c3289l2;
            } else {
                c3289l2.m();
            }
            if (c3289l != null) {
                return c3289l;
            }
        }
        return new C3289l(bVar, 2);
    }

    @NotNull
    public static final Z f(@NotNull InterfaceC3301r0 interfaceC3301r0, boolean z10, @NotNull AbstractC3309v0 abstractC3309v0) {
        return interfaceC3301r0 instanceof C3311w0 ? ((C3311w0) interfaceC3301r0).U(z10, abstractC3309v0) : interfaceC3301r0.s0(abstractC3309v0.j(), z10, new C3307u0(abstractC3309v0));
    }

    @NotNull
    public static final String g(@NotNull b bVar) {
        Object objA;
        if (bVar instanceof C3395h) {
            return ((C3395h) bVar).toString();
        }
        try {
            Result.a aVar = Result.f10350b;
            objA = bVar + '@' + d(bVar);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        if (Result.b(objA) != null) {
            objA = bVar.getClass().getName() + '@' + d(bVar);
        }
        return (String) objA;
    }
}
