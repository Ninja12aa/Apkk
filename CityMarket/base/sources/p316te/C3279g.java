package p316te;

import J5.w5;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.a;
import p045cd.b;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.d;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.E;
import p395ye.y;

/* JADX INFO: renamed from: te.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3279g {
    @NotNull
    public static final C3304t a(Object obj) {
        C3304t c3304t = new C3304t(null);
        c3304t.W(obj);
        return c3304t;
    }

    public static C3304t b() {
        return new C3304t(null);
    }

    public static N0 c() {
        return new N0(null);
    }

    public static N d(G g10, CoroutineContext coroutineContext, CoroutineStart coroutineStart, Function2 function2, int i10) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f31215a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineContext coroutineContextB = B.b(g10, coroutineContext);
        N a10 = coroutineStart.isLazy() ? new A0(coroutineContextB, function2) : new N(coroutineContextB, true);
        coroutineStart.invoke(function2, a10, a10);
        return a10;
    }

    public static L0 e(G g10, C c10, CoroutineStart coroutineStart, Function2 function2, int i10) {
        CoroutineContext coroutineContext = c10;
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f31215a;
        }
        if ((i10 & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        CoroutineContext coroutineContextB = B.b(g10, coroutineContext);
        L0 b10 = coroutineStart.isLazy() ? new B0(coroutineContextB, function2) : new L0(coroutineContextB, true);
        coroutineStart.invoke(function2, b10, b10);
        return b10;
    }

    public static Object f(Function2 function2) {
        return g(EmptyCoroutineContext.f31215a, function2);
    }

    public static final Object g(@NotNull CoroutineContext coroutineContext, @NotNull Function2 function2) throws Throwable {
        AbstractC3274d0 abstractC3274d0A;
        CoroutineContext coroutineContextB;
        long jH1;
        if (((d) coroutineContext.j(d.f31213f3)) == null) {
            P0.f36260a.getClass();
            abstractC3274d0A = P0.a();
            coroutineContextB = B.b(C3288k0.f36323a, coroutineContext.k(abstractC3274d0A));
        } else {
            P0.f36260a.getClass();
            abstractC3274d0A = P0.f36261b.get();
            coroutineContextB = B.b(C3288k0.f36323a, coroutineContext);
        }
        C3275e c3275e = new C3275e(coroutineContextB, Thread.currentThread(), abstractC3274d0A);
        CoroutineStart.DEFAULT.invoke(function2, c3275e, c3275e);
        AbstractC3274d0 abstractC3274d0 = c3275e.f36305e;
        if (abstractC3274d0 != null) {
            int i10 = AbstractC3274d0.f36300f;
            abstractC3274d0.f1(false);
        }
        while (true) {
            if (abstractC3274d0 != null) {
                try {
                    jH1 = abstractC3274d0.h1();
                } catch (Throwable th) {
                    if (abstractC3274d0 != null) {
                        int i11 = AbstractC3274d0.f36300f;
                        abstractC3274d0.d1(false);
                    }
                    throw th;
                }
            } else {
                jH1 = Long.MAX_VALUE;
            }
            if (c3275e.B0()) {
                break;
            }
            LockSupport.parkNanos(c3275e, jH1);
            if (Thread.interrupted()) {
                c3275e.z(new InterruptedException());
            }
        }
        if (abstractC3274d0 != null) {
            int i12 = AbstractC3274d0.f36300f;
            abstractC3274d0.d1(false);
        }
        Object objA = C3317z0.a(C3311w0.f36352a.get(c3275e));
        C3308v c3308v = objA instanceof C3308v ? (C3308v) objA : null;
        if (c3308v == null) {
            return objA;
        }
        throw c3308v.f36350a;
    }

    @Nullable
    public static final Object h(@NotNull CoroutineContext coroutineContext, @NotNull Function2 function2, @NotNull b frame) {
        Object objA;
        CoroutineContext f36282c = frame.getF36282c();
        CoroutineContext coroutineContextK = !((Boolean) coroutineContext.q0(Boolean.FALSE, new a(1))).booleanValue() ? f36282c.k(coroutineContext) : B.a(f36282c, coroutineContext, false);
        J.c(coroutineContextK);
        if (coroutineContextK == f36282c) {
            y yVar = new y(coroutineContextK, frame);
            objA = w5.f(yVar, true, yVar, function2);
        } else {
            d.a aVar = d.f31213f3;
            if (Intrinsics.a(coroutineContextK.j(aVar), f36282c.j(aVar))) {
                X0 x10 = new X0(coroutineContextK, frame);
                CoroutineContext coroutineContext2 = x10.f36282c;
                Object objC = E.c(coroutineContext2, null);
                try {
                    Object objF = w5.f(x10, true, x10, function2);
                    E.a(coroutineContext2, objC);
                    objA = objF;
                } catch (Throwable th) {
                    E.a(coroutineContext2, objC);
                    throw th;
                }
            } else {
                T t10 = new T(coroutineContextK, frame);
                ze.a.a(function2, t10, t10);
                while (true) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = T.f36268e;
                    int i10 = atomicIntegerFieldUpdater.get(t10);
                    if (i10 != 0) {
                        if (i10 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objA = C3317z0.a(C3311w0.f36352a.get(t10));
                        if (!(objA instanceof C3308v)) {
                            break;
                        }
                        throw ((C3308v) objA).f36350a;
                    }
                    if (atomicIntegerFieldUpdater.compareAndSet(t10, 0, 1)) {
                        objA = CoroutineSingletons.COROUTINE_SUSPENDED;
                        break;
                    }
                }
            }
        }
        if (objA == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objA;
    }
}
