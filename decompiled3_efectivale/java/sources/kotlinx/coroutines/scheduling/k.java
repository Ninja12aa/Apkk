package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.o;
import kotlinx.coroutines.internal.q;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final long f13490a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f13491b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f13492c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f13493d;

    /* renamed from: e, reason: collision with root package name */
    public static g f13494e;

    /* renamed from: f, reason: collision with root package name */
    public static final TaskContext f13495f;

    /* renamed from: g, reason: collision with root package name */
    public static final TaskContext f13496g;

    static {
        long e6;
        int d6;
        int d7;
        long e7;
        e6 = q.e("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f13490a = e6;
        d6 = q.d("kotlinx.coroutines.scheduler.core.pool.size", v5.d.b(o.a(), 2), 1, 0, 8, null);
        f13491b = d6;
        d7 = q.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f13492c = d7;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e7 = q.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f13493d = timeUnit.toNanos(e7);
        f13494e = e.f13480a;
        f13495f = new i(0);
        f13496g = new i(1);
    }
}
