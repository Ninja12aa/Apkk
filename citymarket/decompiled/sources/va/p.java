package va;

import ab.e;
import com.google.android.gms.common.api.Api;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: c, reason: collision with root package name */
    private Runnable f35094c;

    /* renamed from: d, reason: collision with root package name */
    private ExecutorService f35095d;

    /* renamed from: a, reason: collision with root package name */
    private int f35092a = 64;

    /* renamed from: b, reason: collision with root package name */
    private int f35093b = 5;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque f35096e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque f35097f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    private final ArrayDeque f35098g = new ArrayDeque();

    private final e.a d(String str) {
        Iterator it = this.f35097f.iterator();
        while (it.hasNext()) {
            e.a aVar = (e.a) it.next();
            if (aa.k.a(aVar.d(), str)) {
                return aVar;
            }
        }
        Iterator it2 = this.f35096e.iterator();
        while (it2.hasNext()) {
            e.a aVar2 = (e.a) it2.next();
            if (aa.k.a(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    private final void e(Deque deque, Object obj) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f35094c;
            n9.u uVar = n9.u.f31761a;
        }
        if (h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private final boolean h() {
        int i10;
        boolean z10;
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.f35096e.iterator();
                aa.k.e(it, "readyAsyncCalls.iterator()");
                while (it.hasNext()) {
                    e.a aVar = (e.a) it.next();
                    if (this.f35097f.size() >= this.f35092a) {
                        break;
                    }
                    if (aVar.c().get() < this.f35093b) {
                        it.remove();
                        aVar.c().incrementAndGet();
                        aa.k.e(aVar, "asyncCall");
                        arrayList.add(aVar);
                        this.f35097f.add(aVar);
                    }
                }
                z10 = i() > 0;
                n9.u uVar = n9.u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (i10 = 0; i10 < size; i10++) {
            ((e.a) arrayList.get(i10)).a(c());
        }
        return z10;
    }

    public final void a(e.a aVar) {
        e.a d10;
        aa.k.f(aVar, "call");
        synchronized (this) {
            try {
                this.f35096e.add(aVar);
                if (!aVar.b().m() && (d10 = d(aVar.d())) != null) {
                    aVar.e(d10);
                }
                n9.u uVar = n9.u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        h();
    }

    public final synchronized void b(ab.e eVar) {
        aa.k.f(eVar, "call");
        this.f35098g.add(eVar);
    }

    public final synchronized ExecutorService c() {
        ExecutorService executorService;
        try {
            if (this.f35095d == null) {
                this.f35095d = new ThreadPoolExecutor(0, Api.BaseClientBuilder.API_PRIORITY_OTHER, 60L, TimeUnit.SECONDS, new SynchronousQueue(), wa.c.J(wa.c.f35468i + " Dispatcher", false));
            }
            executorService = this.f35095d;
            aa.k.c(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void f(e.a aVar) {
        aa.k.f(aVar, "call");
        aVar.c().decrementAndGet();
        e(this.f35097f, aVar);
    }

    public final void g(ab.e eVar) {
        aa.k.f(eVar, "call");
        e(this.f35098g, eVar);
    }

    public final synchronized int i() {
        return this.f35097f.size() + this.f35098g.size();
    }
}
