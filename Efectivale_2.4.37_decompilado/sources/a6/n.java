package a6;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.connection.RealCall;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: c, reason: collision with root package name */
    private Runnable f315c;

    /* renamed from: d, reason: collision with root package name */
    private ExecutorService f316d;

    /* renamed from: a, reason: collision with root package name */
    private int f313a = 64;

    /* renamed from: b, reason: collision with root package name */
    private int f314b = 5;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque f317e = new ArrayDeque();

    /* renamed from: f, reason: collision with root package name */
    private final ArrayDeque f318f = new ArrayDeque();

    /* renamed from: g, reason: collision with root package name */
    private final ArrayDeque f319g = new ArrayDeque();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f320a;

        /* renamed from: b, reason: collision with root package name */
        private final Runnable f321b;

        public a(List list, Runnable runnable) {
            s5.h.f(list, "callsToExecute");
            this.f320a = list;
            this.f321b = runnable;
        }

        public final List a() {
            return this.f320a;
        }

        public final Runnable b() {
            return this.f321b;
        }
    }

    private final RealCall.AsyncCall d(String str) {
        Iterator it = this.f318f.iterator();
        s5.h.e(it, "iterator(...)");
        while (it.hasNext()) {
            RealCall.AsyncCall asyncCall = (RealCall.AsyncCall) it.next();
            if (s5.h.a(asyncCall.getHost(), str)) {
                return asyncCall;
            }
        }
        Iterator it2 = this.f317e.iterator();
        s5.h.e(it2, "iterator(...)");
        while (it2.hasNext()) {
            RealCall.AsyncCall asyncCall2 = (RealCall.AsyncCall) it2.next();
            if (s5.h.a(asyncCall2.getHost(), str)) {
                return asyncCall2;
            }
        }
        return null;
    }

    private final void g(RealCall.AsyncCall asyncCall, RealCall realCall, RealCall.AsyncCall asyncCall2) {
        Runnable runnable;
        a aVar;
        RealCall.AsyncCall d6;
        _UtilJvmKt.assertLockNotHeld(this);
        boolean isShutdown = c().isShutdown();
        synchronized (this) {
            if (realCall != null) {
                try {
                    if (!this.f319g.remove(realCall)) {
                        throw new IllegalStateException("Call wasn't in-flight!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (asyncCall2 != null) {
                asyncCall2.getCallsPerHost().decrementAndGet();
                if (!this.f318f.remove(asyncCall2)) {
                    throw new IllegalStateException("Call wasn't in-flight!");
                }
            }
            if (asyncCall != null) {
                this.f317e.add(asyncCall);
                if (!asyncCall.getCall().getForWebSocket() && (d6 = d(asyncCall.getHost())) != null) {
                    asyncCall.reuseCallsPerHostFrom(d6);
                }
            }
            if ((realCall != null || asyncCall2 != null) && ((isShutdown || this.f318f.isEmpty()) && this.f319g.isEmpty())) {
                runnable = this.f315c;
            } else {
                runnable = null;
            }
            if (isShutdown) {
                List T = kotlin.collections.m.T(this.f317e);
                this.f317e.clear();
                aVar = new a(T, runnable);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.f317e.iterator();
                s5.h.e(it, "iterator(...)");
                while (it.hasNext()) {
                    RealCall.AsyncCall asyncCall3 = (RealCall.AsyncCall) it.next();
                    if (this.f318f.size() >= this.f313a) {
                        break;
                    }
                    if (asyncCall3.getCallsPerHost().get() < this.f314b) {
                        it.remove();
                        asyncCall3.getCallsPerHost().incrementAndGet();
                        s5.h.c(asyncCall3);
                        arrayList.add(asyncCall3);
                        this.f318f.add(asyncCall3);
                    }
                }
                aVar = new a(arrayList, runnable);
            }
        }
        int size = aVar.a().size();
        boolean z6 = true;
        for (int i6 = 0; i6 < size; i6++) {
            RealCall.AsyncCall asyncCall4 = (RealCall.AsyncCall) aVar.a().get(i6);
            if (asyncCall4 == asyncCall) {
                z6 = false;
            } else {
                asyncCall4.getCall().getEventListener$okhttp().m(asyncCall4.getCall(), this);
            }
            if (isShutdown) {
                RealCall.AsyncCall.failRejected$okhttp$default(asyncCall4, null, 1, null);
            } else {
                asyncCall4.executeOn(c());
            }
        }
        if (z6 && asyncCall != null) {
            asyncCall.getCall().getEventListener$okhttp().n(asyncCall.getCall(), this);
        }
        Runnable b7 = aVar.b();
        if (b7 != null) {
            b7.run();
        }
    }

    static /* synthetic */ void h(n nVar, RealCall.AsyncCall asyncCall, RealCall realCall, RealCall.AsyncCall asyncCall2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            asyncCall = null;
        }
        if ((i6 & 2) != 0) {
            realCall = null;
        }
        if ((i6 & 4) != 0) {
            asyncCall2 = null;
        }
        nVar.g(asyncCall, realCall, asyncCall2);
    }

    public final void a(RealCall.AsyncCall asyncCall) {
        s5.h.f(asyncCall, "call");
        h(this, asyncCall, null, null, 6, null);
    }

    public final synchronized boolean b(RealCall realCall) {
        s5.h.f(realCall, "call");
        return this.f319g.add(realCall);
    }

    public final synchronized ExecutorService c() {
        ExecutorService executorService;
        try {
            if (this.f316d == null) {
                this.f316d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), _UtilJvmKt.threadFactory(_UtilJvmKt.okHttpName + " Dispatcher", false));
            }
            executorService = this.f316d;
            s5.h.c(executorService);
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final void e(RealCall.AsyncCall asyncCall) {
        s5.h.f(asyncCall, "call");
        h(this, null, null, asyncCall, 3, null);
    }

    public final void f(RealCall realCall) {
        s5.h.f(realCall, "call");
        h(this, null, realCall, null, 5, null);
    }
}
