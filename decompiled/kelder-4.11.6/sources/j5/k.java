package j5;

import h5.u;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f10389a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f10390b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f10391c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f10392d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f10393e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f10394f;

    static {
        String str;
        int i5 = u.f9953a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f10389a = str;
        f10390b = h5.b.k("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i6 = u.f9953a;
        if (i6 < 2) {
            i6 = 2;
        }
        f10391c = h5.b.l(i6, "kotlinx.coroutines.scheduler.core.pool.size", 8);
        f10392d = h5.b.l(2097150, "kotlinx.coroutines.scheduler.max.pool.size", 4);
        f10393e = TimeUnit.SECONDS.toNanos(h5.b.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f10394f = g.f10384a;
    }
}
