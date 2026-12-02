package s2;

import a2.g;
import a2.o;
import a2.q;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.stats.zzd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import k2.h;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: r, reason: collision with root package name */
    private static final long f14554r = TimeUnit.DAYS.toMillis(366);

    /* renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f14555s = null;

    /* renamed from: t, reason: collision with root package name */
    private static final Object f14556t = new Object();

    /* renamed from: u, reason: collision with root package name */
    private static volatile zzd f14557u = new c();

    /* renamed from: a, reason: collision with root package name */
    private final Object f14558a;

    /* renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f14559b;

    /* renamed from: c, reason: collision with root package name */
    private int f14560c;

    /* renamed from: d, reason: collision with root package name */
    private Future f14561d;

    /* renamed from: e, reason: collision with root package name */
    private long f14562e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f14563f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14564g;

    /* renamed from: h, reason: collision with root package name */
    private int f14565h;

    /* renamed from: i, reason: collision with root package name */
    k2.b f14566i;

    /* renamed from: j, reason: collision with root package name */
    private Clock f14567j;

    /* renamed from: k, reason: collision with root package name */
    private WorkSource f14568k;

    /* renamed from: l, reason: collision with root package name */
    private final String f14569l;

    /* renamed from: m, reason: collision with root package name */
    private final String f14570m;

    /* renamed from: n, reason: collision with root package name */
    private final Context f14571n;

    /* renamed from: o, reason: collision with root package name */
    private final Map f14572o;

    /* renamed from: p, reason: collision with root package name */
    private AtomicInteger f14573p;

    /* renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f14574q;

    public a(Context context, int i6, String str) {
        String str2;
        String packageName = context.getPackageName();
        this.f14558a = new Object();
        this.f14560c = 0;
        this.f14563f = new HashSet();
        this.f14564g = true;
        this.f14567j = g.c();
        this.f14572o = new HashMap();
        this.f14573p = new AtomicInteger(0);
        e.n(context, "WakeLock: context must not be null");
        e.h(str, "WakeLock: wakeLockName must not be empty");
        this.f14571n = context.getApplicationContext();
        this.f14570m = str;
        this.f14566i = null;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String valueOf = String.valueOf(str);
            if (valueOf.length() != 0) {
                str2 = "*gcore*:".concat(valueOf);
            } else {
                str2 = new String("*gcore*:");
            }
            this.f14569l = str2;
        } else {
            this.f14569l = str;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null) {
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(i6, str);
            this.f14559b = newWakeLock;
            if (q.c(context)) {
                WorkSource b7 = q.b(context, o.a(packageName) ? context.getPackageName() : packageName);
                this.f14568k = b7;
                if (b7 != null) {
                    i(newWakeLock, b7);
                }
            }
            ScheduledExecutorService scheduledExecutorService = f14555s;
            if (scheduledExecutorService == null) {
                synchronized (f14556t) {
                    try {
                        scheduledExecutorService = f14555s;
                        if (scheduledExecutorService == null) {
                            k2.g.a();
                            scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                            f14555s = scheduledExecutorService;
                        }
                    } finally {
                    }
                }
            }
            this.f14574q = scheduledExecutorService;
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new h(sb.toString());
    }

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.f14558a) {
            try {
                if (!aVar.b()) {
                    return;
                }
                Log.e("WakeLock", String.valueOf(aVar.f14569l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                aVar.g();
                if (!aVar.b()) {
                    return;
                }
                aVar.f14560c = 1;
                aVar.h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f14564g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (!this.f14563f.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f14563f);
            this.f14563f.clear();
            if (arrayList.size() <= 0) {
                return;
            }
            android.support.v4.media.session.a.a(arrayList.get(0));
            throw null;
        }
    }

    private final void h(int i6) {
        synchronized (this.f14558a) {
            try {
                if (!b()) {
                    return;
                }
                if (this.f14564g) {
                    int i7 = this.f14560c - 1;
                    this.f14560c = i7;
                    if (i7 > 0) {
                        return;
                    }
                } else {
                    this.f14560c = 0;
                }
                g();
                Iterator it = this.f14572o.values().iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f14576a = 0;
                }
                this.f14572o.clear();
                Future future = this.f14561d;
                if (future != null) {
                    future.cancel(false);
                    this.f14561d = null;
                    this.f14562e = 0L;
                }
                this.f14565h = 0;
                if (this.f14559b.isHeld()) {
                    try {
                        try {
                            this.f14559b.release();
                            if (this.f14566i != null) {
                                this.f14566i = null;
                            }
                        } catch (RuntimeException e6) {
                            if (e6.getClass().equals(RuntimeException.class)) {
                                Log.e("WakeLock", String.valueOf(this.f14569l).concat(" failed to release!"), e6);
                                if (this.f14566i != null) {
                                    this.f14566i = null;
                                }
                            } else {
                                throw e6;
                            }
                        }
                    } catch (Throwable th) {
                        if (this.f14566i != null) {
                            this.f14566i = null;
                        }
                        throw th;
                    }
                } else {
                    Log.e("WakeLock", String.valueOf(this.f14569l).concat(" should be held!"));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e6) {
            Log.wtf("WakeLock", e6.toString());
        }
    }

    public void a(long j6) {
        this.f14573p.incrementAndGet();
        long j7 = Long.MAX_VALUE;
        long max = Math.max(Math.min(Long.MAX_VALUE, f14554r), 1L);
        if (j6 > 0) {
            max = Math.min(j6, max);
        }
        synchronized (this.f14558a) {
            try {
                c cVar = null;
                if (!b()) {
                    this.f14566i = k2.b.b(false, null);
                    this.f14559b.acquire();
                    this.f14567j.b();
                }
                this.f14560c++;
                this.f14565h++;
                f(null);
                d dVar = (d) this.f14572o.get(null);
                if (dVar == null) {
                    dVar = new d(cVar);
                    this.f14572o.put(null, dVar);
                }
                dVar.f14576a++;
                long b7 = this.f14567j.b();
                if (Long.MAX_VALUE - b7 > max) {
                    j7 = b7 + max;
                }
                if (j7 > this.f14562e) {
                    this.f14562e = j7;
                    Future future = this.f14561d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f14561d = this.f14574q.schedule(new Runnable() { // from class: s2.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(a.this);
                        }
                    }, max, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z6;
        synchronized (this.f14558a) {
            if (this.f14560c > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    public void c() {
        if (this.f14573p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f14569l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f14558a) {
            try {
                f(null);
                if (this.f14572o.containsKey(null)) {
                    d dVar = (d) this.f14572o.get(null);
                    if (dVar != null) {
                        int i6 = dVar.f14576a - 1;
                        dVar.f14576a = i6;
                        if (i6 == 0) {
                            this.f14572o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f14569l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z6) {
        synchronized (this.f14558a) {
            this.f14564g = z6;
        }
    }
}
