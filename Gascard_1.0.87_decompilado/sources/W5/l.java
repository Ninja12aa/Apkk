package W5;

import U5.u;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5015a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f5016b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f5017c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f5018d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f5019e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f5020f;

    static {
        String str;
        int i6 = u.f4532a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f5015a = str;
        f5016b = U5.b.j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i7 = u.f4532a;
        if (i7 < 2) {
            i7 = 2;
        }
        f5017c = U5.b.k("kotlinx.coroutines.scheduler.core.pool.size", i7, 8);
        f5018d = U5.b.k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 4);
        f5019e = TimeUnit.SECONDS.toNanos(U5.b.j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f5020f = h.f5010a;
    }
}
