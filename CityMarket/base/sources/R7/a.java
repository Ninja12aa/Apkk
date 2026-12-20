package R7;

import O7.k;
import S7.b;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RequestLimiter.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f6489d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f6490e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f6491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6493c;

    public a() {
        this.f6491a = k.a();
    }

    public a(k kVar) {
        this.f6491a = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    public final synchronized boolean a() {
        boolean z10;
        if (this.f6493c != 0) {
            ((b) this.f6491a.f5535a).getClass();
            if (System.currentTimeMillis() > this.f6492b) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = true;
        }
        return z10;
    }

    public final synchronized void b(int i10) {
        long jMin;
        if ((i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404) {
            synchronized (this) {
                this.f6493c = 0;
            }
            return;
        }
        this.f6493c++;
        synchronized (this) {
            try {
                if (i10 == 429 || (i10 >= 500 && i10 < 600)) {
                    double dPow = Math.pow(2.0d, this.f6493c);
                    this.f6491a.getClass();
                    jMin = (long) Math.min(dPow + ((long) (Math.random() * 1000.0d)), f6490e);
                } else {
                    jMin = f6489d;
                }
                ((b) this.f6491a.f5535a).getClass();
                this.f6492b = System.currentTimeMillis() + jMin;
            } catch (Throwable th) {
                throw th;
            }
        }
        return;
        throw th;
    }
}
