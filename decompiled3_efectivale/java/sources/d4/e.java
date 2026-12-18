package d4;

import com.google.firebase.installations.m;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class e {

    /* renamed from: d, reason: collision with root package name */
    private static final long f11617d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    private static final long f11618e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    private final m f11619a = m.c();

    /* renamed from: b, reason: collision with root package name */
    private long f11620b;

    /* renamed from: c, reason: collision with root package name */
    private int f11621c;

    private synchronized long a(int i6) {
        if (!c(i6)) {
            return f11617d;
        }
        return (long) Math.min(Math.pow(2.0d, this.f11621c) + this.f11619a.e(), f11618e);
    }

    private static boolean c(int i6) {
        if (i6 != 429) {
            if (i6 < 500 || i6 >= 600) {
                return false;
            }
            return true;
        }
        return true;
    }

    private static boolean d(int i6) {
        if ((i6 < 200 || i6 >= 300) && i6 != 401 && i6 != 404) {
            return false;
        }
        return true;
    }

    private synchronized void e() {
        this.f11621c = 0;
    }

    public synchronized boolean b() {
        boolean z6;
        if (this.f11621c != 0) {
            if (this.f11619a.a() <= this.f11620b) {
                z6 = false;
            }
        }
        z6 = true;
        return z6;
    }

    public synchronized void f(int i6) {
        if (d(i6)) {
            e();
            return;
        }
        this.f11621c++;
        this.f11620b = this.f11619a.a() + a(i6);
    }
}
