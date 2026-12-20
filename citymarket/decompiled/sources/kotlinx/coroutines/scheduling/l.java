package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.x;
import kotlinx.coroutines.internal.z;

/* loaded from: classes3.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final long f30422a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f30423b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f30424c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f30425d;

    /* renamed from: e, reason: collision with root package name */
    public static g f30426e;

    /* renamed from: f, reason: collision with root package name */
    public static final i f30427f;

    /* renamed from: g, reason: collision with root package name */
    public static final i f30428g;

    static {
        long e10;
        int b10;
        int d10;
        int d11;
        long e11;
        e10 = z.e("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f30422a = e10;
        b10 = ea.g.b(x.a(), 2);
        d10 = z.d("kotlinx.coroutines.scheduler.core.pool.size", b10, 1, 0, 8, null);
        f30423b = d10;
        d11 = z.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f30424c = d11;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e11 = z.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f30425d = timeUnit.toNanos(e11);
        f30426e = e.f30412a;
        f30427f = new j(0);
        f30428g = new j(1);
    }
}
