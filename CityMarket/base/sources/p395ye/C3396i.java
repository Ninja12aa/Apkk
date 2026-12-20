package p395ye;

import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p045cd.b;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p316te.AbstractC3274d0;
import p316te.B;
import p316te.C;
import p316te.C3308v;
import p316te.InterfaceC3301r0;
import p316te.P0;
import p316te.S;
import p316te.X0;

/* JADX INFO: renamed from: ye.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DispatchedContinuation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3396i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C f38093a = new C("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C f38094b = new C("REUSABLE_CLAIMED");

    public static final <T> void a(@NotNull b<? super T> bVar, @NotNull Object obj) {
        if (!(bVar instanceof C3395h)) {
            bVar.resumeWith(obj);
            return;
        }
        C3395h c3395h = (C3395h) bVar;
        Throwable thB = Result.b(obj);
        Object c3308v = thB == null ? obj : new C3308v(thB, false, 2, null);
        C c10 = c3395h.f38089d;
        b<T> bVar2 = c3395h.f38090e;
        if (c(c10, bVar2.getF36328e())) {
            c3395h.f38091f = c3308v;
            c3395h.f36270c = 1;
            b(c3395h.f38089d, bVar2.getF36328e(), c3395h);
            return;
        }
        P0.f36260a.getClass();
        AbstractC3274d0 abstractC3274d0A = P0.a();
        if (abstractC3274d0A.g1()) {
            c3395h.f38091f = c3308v;
            c3395h.f36270c = 1;
            abstractC3274d0A.e1(c3395h);
            return;
        }
        abstractC3274d0A.f1(true);
        try {
            InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) bVar2.getF36328e().j(InterfaceC3301r0.f36340i3);
            if (interfaceC3301r0 == null || interfaceC3301r0.a()) {
                Object obj2 = c3395h.f38092g;
                CoroutineContext f36282c = bVar2.getF36328e();
                Object objC = E.c(f36282c, obj2);
                X0<?> x0C = objC != E.f38071a ? B.c(bVar2, f36282c, objC) : null;
                try {
                    bVar2.resumeWith(obj);
                    Unit unit = Unit.f31176a;
                    if (x0C == null || x0C.u0()) {
                        E.a(f36282c, objC);
                    }
                } catch (Throwable th) {
                    if (x0C == null || x0C.u0()) {
                        E.a(f36282c, objC);
                    }
                    throw th;
                }
            } else {
                c3395h.resumeWith(q.a(interfaceC3301r0.o()));
            }
            while (abstractC3274d0A.i1()) {
            }
        } catch (Throwable th2) {
            try {
                c3395h.g(th2);
            } finally {
                abstractC3274d0A.d1(true);
            }
        }
    }

    public static final void b(@NotNull C c10, @NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        try {
            c10.U0(coroutineContext, runnable);
        } catch (Throwable th) {
            throw new S(th, c10, coroutineContext);
        }
    }

    public static final boolean c(@NotNull C c10, @NotNull CoroutineContext coroutineContext) throws S {
        try {
            return c10.Y0(coroutineContext);
        } catch (Throwable th) {
            throw new S(th, c10, coroutineContext);
        }
    }
}
