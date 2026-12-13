package E5;

import C5.l;
import i4.e;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static final long f2077d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    public static final long f2078e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    public final l f2079a;

    /* renamed from: b, reason: collision with root package name */
    public long f2080b;

    /* renamed from: c, reason: collision with root package name */
    public int f2081c;

    public d() {
        if (e.f12466b == null) {
            Pattern pattern = l.f1142c;
            e.f12466b = new e(4);
        }
        e eVar = e.f12466b;
        if (l.f1143d == null) {
            l.f1143d = new l(eVar);
        }
        this.f2079a = l.f1143d;
    }

    public final synchronized boolean a() {
        boolean z8;
        if (this.f2081c != 0) {
            this.f2079a.f1144a.getClass();
            z8 = System.currentTimeMillis() > this.f2080b;
        }
        return z8;
    }

    public final synchronized void b(int i9) {
        long min;
        if ((i9 >= 200 && i9 < 300) || i9 == 401 || i9 == 404) {
            synchronized (this) {
                this.f2081c = 0;
            }
            return;
        }
        this.f2081c++;
        synchronized (this) {
            if (i9 == 429 || (i9 >= 500 && i9 < 600)) {
                double pow = Math.pow(2.0d, this.f2081c);
                this.f2079a.getClass();
                min = (long) Math.min(pow + ((long) (Math.random() * 1000.0d)), f2078e);
            } else {
                min = f2077d;
            }
            this.f2079a.f1144a.getClass();
            this.f2080b = System.currentTimeMillis() + min;
        }
        return;
    }
}
