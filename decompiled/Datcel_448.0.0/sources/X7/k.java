package X7;

import J2.D;
import V7.w;
import java.util.concurrent.TimeUnit;
import org.apache.tika.pipes.PipesConfigBase;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f7629a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f7630b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f7631c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f7632d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f7633e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f7634f;

    /* renamed from: g, reason: collision with root package name */
    public static final D f7635g;

    /* renamed from: h, reason: collision with root package name */
    public static final D f7636h;

    static {
        String str;
        int i9 = w.f7156a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f7629a = str;
        f7630b = V7.a.i("kotlinx.coroutines.scheduler.resolution.ns", PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH, 1L, Long.MAX_VALUE);
        int i10 = w.f7156a;
        if (i10 < 2) {
            i10 = 2;
        }
        f7631c = V7.a.j(i10, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f7632d = V7.a.j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f7633e = TimeUnit.SECONDS.toNanos(V7.a.i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f7634f = g.f7624a;
        f7635g = new D(0);
        f7636h = new D(1);
    }
}
