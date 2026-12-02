package d4;

import com.google.firebase.installations.m;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class e {

    /* renamed from: d, reason: collision with root package name */
    private static final long f11620d = TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    private static final long f11621e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    private final m f11622a = m.c();

    /* renamed from: b, reason: collision with root package name */
    private long f11623b;

    /* renamed from: c, reason: collision with root package name */
    private int f11624c;

    private synchronized long a(int i6) {
        if (!c(i6)) {
            return f11620d;
        }
        return (long) Math.min(Math.pow(2.0d, this.f11624c) + this.f11622a.e(), f11621e);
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
        this.f11624c = 0;
    }

    public synchronized boolean b() {
        boolean z6;
        if (this.f11624c != 0) {
            if (this.f11622a.a() <= this.f11623b) {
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
        this.f11624c++;
        this.f11623b = this.f11622a.a() + a(i6);
    }
}
