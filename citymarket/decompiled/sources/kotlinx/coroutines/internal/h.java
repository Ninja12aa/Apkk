package kotlinx.coroutines.internal;

import ia.g0;
import ia.n0;
import ia.p0;

/* loaded from: classes3.dex */
public final class h extends ia.d0 implements Runnable, p0 {

    /* renamed from: c, reason: collision with root package name */
    private final ia.d0 f30350c;

    /* renamed from: d, reason: collision with root package name */
    private final int f30351d;

    /* renamed from: e, reason: collision with root package name */
    private final /* synthetic */ p0 f30352e;

    /* renamed from: f, reason: collision with root package name */
    private final m f30353f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f30354g;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public h(ia.d0 d0Var, int i10) {
        this.f30350c = d0Var;
        this.f30351d = i10;
        p0 p0Var = d0Var instanceof p0 ? (p0) d0Var : null;
        this.f30352e = p0Var == null ? n0.a() : p0Var;
        this.f30353f = new m(false);
        this.f30354g = new Object();
    }

    private final boolean v(Runnable runnable) {
        this.f30353f.a(runnable);
        return this.runningWorkers >= this.f30351d;
    }

    private final boolean w() {
        synchronized (this.f30354g) {
            if (this.runningWorkers >= this.f30351d) {
                return false;
            }
            this.runningWorkers++;
            return true;
        }
    }

    @Override // ia.d0
    public void g(r9.g gVar, Runnable runnable) {
        if (v(runnable) || !w()) {
            return;
        }
        this.f30350c.g(this, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x002a, code lost:
    
        r1 = r4.f30354g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002c, code lost:
    
        monitor-enter(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x002d, code lost:
    
        r4.runningWorkers--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0039, code lost:
    
        if (r4.f30353f.c() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        r4.runningWorkers++;
        r2 = n9.u.f31761a;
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
            int i10 = 0;
            while (true) {
                Runnable runnable = (Runnable) this.f30353f.d();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (Throwable th) {
                    g0.a(r9.h.f33484a, th);
                }
                i10++;
                if (i10 >= 16 && this.f30350c.i(this)) {
                    this.f30350c.g(this, this);
                    return;
                }
            }
        }
    }
}
