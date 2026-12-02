package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Delay;
import x5.x;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d extends x5.r implements Runnable, Delay {

    /* renamed from: f, reason: collision with root package name */
    private final x5.r f13420f;

    /* renamed from: g, reason: collision with root package name */
    private final int f13421g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ Delay f13422h;

    /* renamed from: i, reason: collision with root package name */
    private final g f13423i;

    /* renamed from: j, reason: collision with root package name */
    private final Object f13424j;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public d(x5.r rVar, int i6) {
        Delay delay;
        this.f13420f = rVar;
        this.f13421g = i6;
        if (rVar instanceof Delay) {
            delay = (Delay) rVar;
        } else {
            delay = null;
        }
        this.f13422h = delay == null ? x.a() : delay;
        this.f13423i = new g(false);
        this.f13424j = new Object();
    }

    private final boolean v0(Runnable runnable) {
        this.f13423i.a(runnable);
        if (this.runningWorkers >= this.f13421g) {
            return true;
        }
        return false;
    }

    private final boolean w0() {
        synchronized (this.f13424j) {
            if (this.runningWorkers >= this.f13421g) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // x5.r
    public void m0(CoroutineContext coroutineContext, Runnable runnable) {
        if (!v0(runnable) && w0()) {
            this.f13420f.m0(this, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x002a, code lost:
    
        r1 = r4.f13424j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
    
        if (r4.f13423i.c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        r4.runningWorkers++;
        r2 = g5.r.f11914a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003b, code lost:
    
        monitor-exit(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x003c, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Object obj;
        while (true) {
            int i6 = 0;
            while (true) {
                Runnable runnable = (Runnable) this.f13423i.d();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (Throwable th) {
                    x5.t.a(kotlin.coroutines.c.f13341b, th);
                }
                i6++;
                if (i6 >= 16 && this.f13420f.t0(this)) {
                    this.f13420f.m0(this, this);
                    return;
                }
            }
        }
    }
}
