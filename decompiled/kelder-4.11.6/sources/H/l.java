package H;

import D.Z;
import X2.AbstractC0329u;
import X2.K3;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public abstract class l {
    public static void a(ListenableFuture listenableFuture, c cVar, Executor executor) {
        cVar.getClass();
        listenableFuture.addListener(new k(0, listenableFuture, cVar), executor);
    }

    public static p b(List list) {
        return new p(new ArrayList(list), true, AbstractC0329u.a());
    }

    public static Object c(ListenableFuture listenableFuture) {
        v0.e.g(listenableFuture.isDone(), "Future was expected to be done, " + listenableFuture);
        return d(listenableFuture);
    }

    public static Object d(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static n e(Object obj) {
        return obj == null ? n.f1756U : new n(0, obj);
    }

    public static ListenableFuture f(ListenableFuture listenableFuture) {
        listenableFuture.getClass();
        return listenableFuture.isDone() ? listenableFuture : K3.a(new h(listenableFuture, 1));
    }

    public static void g(ListenableFuture listenableFuture, androidx.concurrent.futures.k kVar) {
        h(true, listenableFuture, kVar, AbstractC0329u.a());
    }

    public static void h(boolean z2, ListenableFuture listenableFuture, androidx.concurrent.futures.k kVar, G.b bVar) {
        listenableFuture.getClass();
        kVar.getClass();
        bVar.getClass();
        a(listenableFuture, new Z(1, kVar), bVar);
        if (z2) {
            kVar.a(new A3.a(7, listenableFuture), AbstractC0329u.a());
        }
    }

    public static p i(ArrayList arrayList) {
        return new p(new ArrayList(arrayList), false, AbstractC0329u.a());
    }

    public static b j(ListenableFuture listenableFuture, a aVar, Executor executor) {
        b bVar = new b(aVar, listenableFuture);
        listenableFuture.addListener(bVar, executor);
        return bVar;
    }
}
