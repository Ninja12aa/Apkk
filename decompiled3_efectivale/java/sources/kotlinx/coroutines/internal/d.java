package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.Delay;
import x5.x;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d extends x5.r implements Runnable, Delay {

    /* renamed from: f, reason: collision with root package name */
    private final x5.r f13417f;

    /* renamed from: g, reason: collision with root package name */
    private final int f13418g;

    /* renamed from: h, reason: collision with root package name */
    private final /* synthetic */ Delay f13419h;

    /* renamed from: i, reason: collision with root package name */
    private final g f13420i;

    /* renamed from: j, reason: collision with root package name */
    private final Object f13421j;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public d(x5.r rVar, int i6) {
        Delay delay;
        this.f13417f = rVar;
        this.f13418g = i6;
        if (rVar instanceof Delay) {
            delay = (Delay) rVar;
        } else {
            delay = null;
        }
        this.f13419h = delay == null ? x.a() : delay;
        this.f13420i = new g(false);
        this.f13421j = new Object();
    }

    private final boolean v0(Runnable runnable) {
        this.f13420i.a(runnable);
        if (this.runningWorkers >= this.f13418g) {
            return true;
        }
        return false;
    }

    private final boolean w0() {
        synchronized (this.f13421j) {
            if (this.runningWorkers >= this.f13418g) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // x5.r
    public void m0(CoroutineContext coroutineContext, Runnable runnable) {
        if (!v0(runnable) && w0()) {
            this.f13417f.m0(this, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x002a, code lost:
    
        r1 = r4.f13421j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
    
        if (r4.f13420i.c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        r4.runningWorkers++;
        r2 = g5.r.f11911a;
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
                Runnable runnable = (Runnable) this.f13420i.d();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (Throwable th) {
                    x5.t.a(kotlin.coroutines.c.f13338b, th);
                }
                i6++;
                if (i6 >= 16 && this.f13417f.t0(this)) {
                    this.f13417f.m0(this, this);
                    return;
                }
            }
        }
    }
}
