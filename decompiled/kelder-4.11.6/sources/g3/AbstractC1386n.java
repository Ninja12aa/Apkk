package g3;

import android.os.Handler;

/* renamed from: g3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1386n {

    /* renamed from: d, reason: collision with root package name */
    public static volatile R2.f f9658d;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1418y0 f9659a;

    /* renamed from: b, reason: collision with root package name */
    public final H.k f9660b;

    /* renamed from: c, reason: collision with root package name */
    public volatile long f9661c;

    public AbstractC1386n(InterfaceC1418y0 interfaceC1418y0) {
        F2.C.h(interfaceC1418y0);
        this.f9659a = interfaceC1418y0;
        this.f9660b = new H.k(this, interfaceC1418y0);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            InterfaceC1418y0 interfaceC1418y0 = this.f9659a;
            ((L2.c) interfaceC1418y0.o()).getClass();
            this.f9661c = System.currentTimeMillis();
            if (d().postDelayed(this.f9660b, j)) {
                return;
            }
            interfaceC1418y0.f().f9395X.b(Long.valueOf(j), "Failed to schedule delayed post. time");
        }
    }

    public final void c() {
        this.f9661c = 0L;
        d().removeCallbacks(this.f9660b);
    }

    public final Handler d() {
        R2.f fVar;
        if (f9658d != null) {
            return f9658d;
        }
        synchronized (AbstractC1386n.class) {
            try {
                if (f9658d == null) {
                    f9658d = new R2.f(this.f9659a.n().getMainLooper(), 5);
                }
                fVar = f9658d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }
}
