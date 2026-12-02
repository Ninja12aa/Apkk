package K3;

import I3.l;
import io.sentry.util.g;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final long f1677d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    public static final long f1678e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    public final l f1679a;

    /* renamed from: b, reason: collision with root package name */
    public long f1680b;

    /* renamed from: c, reason: collision with root package name */
    public int f1681c;

    /* JADX WARN: Type inference failed for: r0v4, types: [io.sentry.util.g, java.lang.Object] */
    public e() {
        if (g.f10401L == null) {
            Pattern pattern = l.f1502c;
            g.f10401L = new Object();
        }
        g gVar = g.f10401L;
        if (l.f1503d == null) {
            l.f1503d = new l(gVar);
        }
        this.f1679a = l.f1503d;
    }

    public final synchronized boolean a() {
        boolean z3;
        if (this.f1681c != 0) {
            this.f1679a.f1504a.getClass();
            if (System.currentTimeMillis() <= this.f1680b) {
                z3 = false;
            }
        }
        z3 = true;
        return z3;
    }

    public final synchronized void b(int i6) {
        long min;
        if ((i6 < 200 || i6 >= 300) && i6 != 401 && i6 != 404) {
            this.f1681c++;
            synchronized (this) {
                if (i6 != 429 && (i6 < 500 || i6 >= 600)) {
                    min = f1677d;
                } else {
                    double pow = Math.pow(2.0d, this.f1681c);
                    this.f1679a.getClass();
                    min = (long) Math.min(pow + ((long) (Math.random() * 1000.0d)), f1678e);
                }
                this.f1679a.f1504a.getClass();
                this.f1680b = System.currentTimeMillis() + min;
            }
            return;
        }
        synchronized (this) {
            this.f1681c = 0;
        }
        return;
    }
}
