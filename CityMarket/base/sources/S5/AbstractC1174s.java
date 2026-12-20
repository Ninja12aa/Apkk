package S5;

import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC1691i5;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1174s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile HandlerC1691i5 f7561d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X3 f7562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f7563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f7564c;

    public AbstractC1174s(X3 x10) {
        C3247p.h(x10);
        this.f7562a = x10;
        this.f7563b = new r(this, x10);
    }

    public abstract void a();

    public final void b(long j10) {
        d();
        if (j10 >= 0) {
            X3 x10 = this.f7562a;
            x10.d().getClass();
            this.f7564c = System.currentTimeMillis();
            if (e().postDelayed(this.f7563b, j10)) {
                return;
            }
            x10.c().f6995f.b(Long.valueOf(j10), "Failed to schedule delayed post. time");
        }
    }

    public final boolean c() {
        return this.f7564c != 0;
    }

    public final void d() {
        this.f7564c = 0L;
        e().removeCallbacks(this.f7563b);
    }

    public final Handler e() {
        HandlerC1691i5 handlerC1691i5;
        if (f7561d != null) {
            return f7561d;
        }
        synchronized (AbstractC1174s.class) {
            try {
                if (f7561d == null) {
                    f7561d = new HandlerC1691i5(this.f7562a.f().getMainLooper());
                }
                handlerC1691i5 = f7561d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handlerC1691i5;
    }
}
