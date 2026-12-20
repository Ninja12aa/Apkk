package com.onesignal.common.threading;

import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p316te.C3284i0;

/* JADX INFO: compiled from: LazyDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/onesignal/common/threading/r;", "Lcom/onesignal/common/threading/f;", "<init>", "()V", "a", "b", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class r implements InterfaceC2644f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f25708l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f25709a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f25710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f25711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final b f25712d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final b f25713e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final b f25714f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f25715g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f25716h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f25717i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f25718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final AtomicReference<Thread> f25719k;

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/common/threading/r$a;", "", "<init>", "()V", "", "PREWARM_JOIN_MS", "J", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/common/threading/r$b;", "Lcom/onesignal/common/threading/d;", "Lcom/onesignal/common/threading/Lane;", "lane", "<init>", "(Lcom/onesignal/common/threading/r;Lcom/onesignal/common/threading/Lane;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class b implements InterfaceC2642d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Lane f25720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final SynchronizedLazyImpl f25721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final SynchronizedLazyImpl f25722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ r f25723d;

        /* JADX INFO: compiled from: LazyDispatcherPools.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/C;", "invoke", "()Lte/C;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class a extends Lambda implements Function0<p316te.C> {
            public a() {
                super(0);
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final p316te.C invoke() {
                p316te.C cFallbackDispatcher;
                b bVar = b.this;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) bVar.f25721b.getValue();
                Lane lane = bVar.f25720a;
                if (threadPoolExecutor == null) {
                    cFallbackDispatcher = lane.fallbackDispatcher();
                } else {
                    try {
                        cFallbackDispatcher = new C3284i0(threadPoolExecutor);
                    } catch (Throwable th) {
                        z.f25743a.d("lazy " + lane + " fell back", th);
                        cFallbackDispatcher = lane.fallbackDispatcher();
                    }
                }
                C.f25610a.getClass();
                C.c(lane);
                return cFallbackDispatcher;
            }
        }

        /* JADX INFO: renamed from: com.onesignal.common.threading.r$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyDispatcherPools.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ThreadPoolExecutor;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C0296b extends Lambda implements Function0<ThreadPoolExecutor> {
            public C0296b() {
                super(0);
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final ThreadPoolExecutor invoke() {
                b bVar = b.this;
                Lane lane = bVar.f25720a;
                r rVar = bVar.f25723d;
                if (rVar.f25709a.get()) {
                    return null;
                }
                try {
                    C2645g.f25675a.getClass();
                    AtomicBoolean atomicBoolean = rVar.f25709a;
                    if (atomicBoolean.get()) {
                        return null;
                    }
                    ThreadPoolExecutor threadPoolExecutorA = C2643e.a(lane);
                    if (atomicBoolean.get()) {
                        threadPoolExecutorA.shutdownNow();
                    }
                    if (threadPoolExecutorA.isShutdown()) {
                        return null;
                    }
                    return threadPoolExecutorA;
                } catch (Throwable th) {
                    z.f25743a.d("lazy " + lane + " fell back", th);
                    C2645g.f25675a.getClass();
                    return null;
                }
            }
        }

        public b(@NotNull r rVar, Lane lane) {
            Intrinsics.checkNotNullParameter(lane, "lane");
            this.f25723d = rVar;
            this.f25720a = lane;
            this.f25721b = kotlin.m.b(new C0296b());
            this.f25722c = kotlin.m.b(new a());
        }

        @Override // com.onesignal.common.threading.InterfaceC2642d
        @NotNull
        public final p316te.C C0() {
            int i10 = r.f25708l;
            this.f25723d.getClass();
            return (p316te.C) r.g(this.f25722c);
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class c extends Lambda implements Function0<p316te.G> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return p316te.H.a(CoroutineContext.Element.a.c(r.this.f25711c.C0(), C3279g.c()));
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function0<p316te.G> {
        public d() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return p316te.H.a(CoroutineContext.Element.a.c(r.this.f25713e.C0(), C3279g.c()));
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class e extends Lambda implements Function0<p316te.G> {
        public e() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return p316te.H.a(CoroutineContext.Element.a.c(r.this.f25710b.C0(), C3279g.c()));
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class f extends Lambda implements Function0<p316te.G> {
        public f() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return r.this.a();
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class g extends Lambda implements Function0<p316te.G> {
        public g() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return r.this.e();
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class h extends Lambda implements Function0<p316te.G> {
        public h() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return r.this.b();
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class i extends Lambda implements Function0<p316te.G> {
        public i() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return r.this.c();
        }
    }

    /* JADX INFO: compiled from: LazyDispatcherPools.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lte/G;", "invoke", "()Lte/G;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class j extends Lambda implements Function0<p316te.G> {
        public j() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p316te.G invoke() {
            return p316te.H.a(CoroutineContext.Element.a.c(r.this.f25712d.C0(), C3279g.c()));
        }
    }

    static {
        new a(null);
    }

    public r() {
        b bVar = new b(this, Lane.IO);
        this.f25710b = bVar;
        this.f25711c = new b(this, Lane.DEFAULT);
        this.f25712d = new b(this, Lane.SERIAL_IO);
        this.f25713e = new b(this, Lane.INGRESS);
        this.f25714f = bVar;
        this.f25715g = kotlin.m.b(new e());
        this.f25716h = kotlin.m.b(new c());
        this.f25717i = kotlin.m.b(new j());
        this.f25718j = kotlin.m.b(new d());
        this.f25719k = new AtomicReference<>(null);
    }

    public static Object g(SynchronizedLazyImpl synchronizedLazyImpl) {
        boolean zA;
        if (synchronizedLazyImpl.a()) {
            return synchronizedLazyImpl.getValue();
        }
        C c10 = C.f25610a;
        s block = new s(synchronizedLazyImpl);
        c10.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            zA = Intrinsics.a(Looper.myLooper(), Looper.getMainLooper());
        } catch (RuntimeException unused) {
            zA = false;
        }
        if (!zA || C.f25626q) {
            return block.f25734a.getValue();
        }
        C.f25626q = true;
        try {
            return C.f25625p.b(block);
        } finally {
            C.f25626q = false;
        }
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G a() {
        return (p316te.G) g(this.f25718j);
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G b() {
        return (p316te.G) g(this.f25716h);
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G c() {
        return (p316te.G) g(this.f25717i);
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    public final void d() {
        AtomicBoolean atomicBoolean = this.f25709a;
        if (atomicBoolean.get()) {
            return;
        }
        Thread thread = new Thread(new F.E(this, 25), "OneSignal-prewarm");
        thread.setDaemon(true);
        thread.setPriority(5);
        AtomicReference<Thread> atomicReference = this.f25719k;
        while (!atomicReference.compareAndSet(null, thread)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        if (atomicBoolean.get()) {
            while (!atomicReference.compareAndSet(thread, null) && atomicReference.get() == thread) {
            }
            return;
        }
        try {
            C2645g.f25675a.getClass();
            thread.start();
        } catch (Throwable th) {
            while (!atomicReference.compareAndSet(thread, null) && atomicReference.get() == thread) {
            }
            throw th;
        }
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final p316te.G e() {
        return (p316te.G) g(this.f25715g);
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    @NotNull
    public final InterfaceC2642d f() {
        return this.f25714f;
    }

    public final void h(Function0 function0) {
        p316te.G g10;
        Object objA;
        C2645g.f25675a.getClass();
        AtomicBoolean atomicBoolean = this.f25709a;
        if (atomicBoolean.get()) {
            return;
        }
        try {
            g10 = (p316te.G) function0.invoke();
        } catch (Throwable th) {
            if (!atomicBoolean.get()) {
                z.f25743a.d("lazy prewarm failed", th);
            }
            g10 = null;
        }
        if (g10 == null) {
            return;
        }
        if (atomicBoolean.get()) {
            try {
                Result.a aVar = Result.f10350b;
                p316te.H.b(g10);
                Unit unit = Unit.f31176a;
                return;
            } catch (Throwable th2) {
                Result.a aVar2 = Result.f10350b;
                kotlin.q.a(th2);
                return;
            }
        }
        try {
            Result.a aVar3 = Result.f10350b;
            objA = C3279g.e(g10, null, null, new t(null), 3);
        } catch (Throwable th3) {
            Result.a aVar4 = Result.f10350b;
            objA = kotlin.q.a(th3);
        }
        Throwable thB = Result.b(objA);
        if (thB == null || atomicBoolean.get()) {
            return;
        }
        z.f25743a.d("lazy prewarm failed", thB);
    }

    @Override // com.onesignal.common.threading.InterfaceC2644f
    public final void shutdown() {
        Object objA;
        this.f25709a.set(true);
        Thread andSet = this.f25719k.getAndSet(null);
        if (andSet != null) {
            andSet.interrupt();
            try {
                Result.a aVar = Result.f10350b;
                andSet.join(250L);
                objA = Unit.f31176a;
            } catch (Throwable th) {
                Result.a aVar2 = Result.f10350b;
                objA = kotlin.q.a(th);
            }
            Result.a(objA);
        }
        for (kotlin.l lVar : p174kotlin.collections.p.g(this.f25715g, this.f25716h, this.f25717i, this.f25718j)) {
            if (lVar.a()) {
                try {
                    Result.a aVar3 = Result.f10350b;
                    p316te.H.b((p316te.G) lVar.getValue());
                    Unit unit = Unit.f31176a;
                } catch (Throwable th2) {
                    Result.a aVar4 = Result.f10350b;
                    kotlin.q.a(th2);
                }
            }
        }
        Iterator it = p174kotlin.collections.p.g(this.f25710b, this.f25711c, this.f25712d, this.f25713e).iterator();
        while (it.hasNext()) {
            SynchronizedLazyImpl synchronizedLazyImpl = ((b) it.next()).f25721b;
            if (synchronizedLazyImpl.a()) {
                try {
                    Result.a aVar5 = Result.f10350b;
                    ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) synchronizedLazyImpl.getValue();
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdownNow();
                    }
                } catch (Throwable th3) {
                    Result.a aVar6 = Result.f10350b;
                    kotlin.q.a(th3);
                }
            }
        }
    }
}
