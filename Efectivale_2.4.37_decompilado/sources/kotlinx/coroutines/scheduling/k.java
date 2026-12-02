package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.internal.o;
import kotlinx.coroutines.internal.q;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final long f13493a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f13494b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f13495c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f13496d;

    /* renamed from: e, reason: collision with root package name */
    public static g f13497e;

    /* renamed from: f, reason: collision with root package name */
    public static final TaskContext f13498f;

    /* renamed from: g, reason: collision with root package name */
    public static final TaskContext f13499g;

    static {
        long e6;
        int d6;
        int d7;
        long e7;
        e6 = q.e("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, null);
        f13493a = e6;
        d6 = q.d("kotlinx.coroutines.scheduler.core.pool.size", v5.d.b(o.a(), 2), 1, 0, 8, null);
        f13494b = d6;
        d7 = q.d("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        f13495c = d7;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e7 = q.e("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, null);
        f13496d = timeUnit.toNanos(e7);
        f13497e = e.f13483a;
        f13498f = new i(0);
        f13499g = new i(1);
    }
}
