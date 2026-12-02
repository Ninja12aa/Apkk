package K;

import B0.RunnableC0053p;
import O2.AbstractC0161a6;
import O2.O0;
import a0.n;
import d3.InterfaceFutureC0908a;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class i {
    public static Object a(Future future) {
        AbstractC1394c.f("Future was expected to be done, " + future, future.isDone());
        return b(future);
    }

    public static Object b(Future future) {
        Object obj;
        boolean z3 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static k c(Object obj) {
        if (obj == null) {
            return k.f1612M;
        }
        return new k(0, obj);
    }

    public static InterfaceFutureC0908a d(InterfaceFutureC0908a interfaceFutureC0908a) {
        interfaceFutureC0908a.getClass();
        if (interfaceFutureC0908a.isDone()) {
            return interfaceFutureC0908a;
        }
        return AbstractC0161a6.a(new g(interfaceFutureC0908a, 0));
    }

    public static void e(InterfaceFutureC0908a interfaceFutureC0908a, a0.i iVar) {
        f(true, interfaceFutureC0908a, iVar, O0.a());
    }

    public static void f(boolean z3, InterfaceFutureC0908a interfaceFutureC0908a, a0.i iVar, J.a aVar) {
        interfaceFutureC0908a.getClass();
        iVar.getClass();
        aVar.getClass();
        interfaceFutureC0908a.a(new h(interfaceFutureC0908a, 0, new Q3.c(10, iVar)), aVar);
        if (z3) {
            RunnableC0053p runnableC0053p = new RunnableC0053p(5, interfaceFutureC0908a);
            J.a a6 = O0.a();
            n nVar = iVar.f5386c;
            if (nVar != null) {
                nVar.a(runnableC0053p, a6);
            }
        }
    }

    public static b g(InterfaceFutureC0908a interfaceFutureC0908a, a aVar, Executor executor) {
        b bVar = new b(aVar, interfaceFutureC0908a);
        interfaceFutureC0908a.a(bVar, executor);
        return bVar;
    }
}
