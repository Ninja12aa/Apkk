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

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: r, reason: collision with root package name */
    private static final long f14552r = TimeUnit.DAYS.toMillis(366);

    /* renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f14553s = null;

    /* renamed from: t, reason: collision with root package name */
    private static final Object f14554t = new Object();

    /* renamed from: u, reason: collision with root package name */
    private static volatile zzd f14555u = new c();

    /* renamed from: a, reason: collision with root package name */
    private final Object f14556a;

    /* renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f14557b;

    /* renamed from: c, reason: collision with root package name */
    private int f14558c;

    /* renamed from: d, reason: collision with root package name */
    private Future f14559d;

    /* renamed from: e, reason: collision with root package name */
    private long f14560e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f14561f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14562g;

    /* renamed from: h, reason: collision with root package name */
    private int f14563h;

    /* renamed from: i, reason: collision with root package name */
    k2.b f14564i;

    /* renamed from: j, reason: collision with root package name */
    private Clock f14565j;

    /* renamed from: k, reason: collision with root package name */
    private WorkSource f14566k;

    /* renamed from: l, reason: collision with root package name */
    private final String f14567l;

    /* renamed from: m, reason: collision with root package name */
    private final String f14568m;

    /* renamed from: n, reason: collision with root package name */
    private final Context f14569n;

    /* renamed from: o, reason: collision with root package name */
    private final Map f14570o;

    /* renamed from: p, reason: collision with root package name */
    private AtomicInteger f14571p;

    /* renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f14572q;

    public a(Context context, int i6, String str) {
        String str2;
        String packageName = context.getPackageName();
        this.f14556a = new Object();
        this.f14558c = 0;
        this.f14561f = new HashSet();
        this.f14562g = true;
        this.f14565j = g.c();
        this.f14570o = new HashMap();
        this.f14571p = new AtomicInteger(0);
        e.n(context, "WakeLock: context must not be null");
        e.h(str, "WakeLock: wakeLockName must not be empty");
        this.f14569n = context.getApplicationContext();
        this.f14568m = str;
        this.f14564i = null;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String valueOf = String.valueOf(str);
            if (valueOf.length() != 0) {
                str2 = "*gcore*:".concat(valueOf);
            } else {
                str2 = new String("*gcore*:");
            }
            this.f14567l = str2;
        } else {
            this.f14567l = str;
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null) {
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(i6, str);
            this.f14557b = newWakeLock;
            if (q.c(context)) {
                WorkSource b7 = q.b(context, o.a(packageName) ? context.getPackageName() : packageName);
                this.f14566k = b7;
                if (b7 != null) {
                    i(newWakeLock, b7);
                }
            }
            ScheduledExecutorService scheduledExecutorService = f14553s;
            if (scheduledExecutorService == null) {
                synchronized (f14554t) {
                    try {
                        scheduledExecutorService = f14553s;
                        if (scheduledExecutorService == null) {
                            k2.g.a();
                            scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                            f14553s = scheduledExecutorService;
                        }
                    } finally {
                    }
                }
            }
            this.f14572q = scheduledExecutorService;
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new h(sb.toString());
    }

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.f14556a) {
            try {
                if (!aVar.b()) {
                    return;
                }
                Log.e("WakeLock", String.valueOf(aVar.f14567l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                aVar.g();
                if (!aVar.b()) {
                    return;
                }
                aVar.f14558c = 1;
                aVar.h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f14562g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (!this.f14561f.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f14561f);
            this.f14561f.clear();
            if (arrayList.size() <= 0) {
                return;
            }
            android.support.v4.media.session.a.a(arrayList.get(0));
            throw null;
        }
    }

    private final void h(int i6) {
        synchronized (this.f14556a) {
            try {
                if (!b()) {
                    return;
                }
                if (this.f14562g) {
                    int i7 = this.f14558c - 1;
                    this.f14558c = i7;
                    if (i7 > 0) {
                        return;
                    }
                } else {
                    this.f14558c = 0;
                }
                g();
                Iterator it = this.f14570o.values().iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f14574a = 0;
                }
                this.f14570o.clear();
                Future future = this.f14559d;
                if (future != null) {
                    future.cancel(false);
                    this.f14559d = null;
                    this.f14560e = 0L;
                }
                this.f14563h = 0;
                if (this.f14557b.isHeld()) {
                    try {
                        try {
                            this.f14557b.release();
                            if (this.f14564i != null) {
                                this.f14564i = null;
                            }
                        } catch (RuntimeException e6) {
                            if (e6.getClass().equals(RuntimeException.class)) {
                                Log.e("WakeLock", String.valueOf(this.f14567l).concat(" failed to release!"), e6);
                                if (this.f14564i != null) {
                                    this.f14564i = null;
                                }
                            } else {
                                throw e6;
                            }
                        }
                    } catch (Throwable th) {
                        if (this.f14564i != null) {
                            this.f14564i = null;
                        }
                        throw th;
                    }
                } else {
                    Log.e("WakeLock", String.valueOf(this.f14567l).concat(" should be held!"));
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
        this.f14571p.incrementAndGet();
        long j7 = Long.MAX_VALUE;
        long max = Math.max(Math.min(Long.MAX_VALUE, f14552r), 1L);
        if (j6 > 0) {
            max = Math.min(j6, max);
        }
        synchronized (this.f14556a) {
            try {
                c cVar = null;
                if (!b()) {
                    this.f14564i = k2.b.b(false, null);
                    this.f14557b.acquire();
                    this.f14565j.b();
                }
                this.f14558c++;
                this.f14563h++;
                f(null);
                d dVar = (d) this.f14570o.get(null);
                if (dVar == null) {
                    dVar = new d(cVar);
                    this.f14570o.put(null, dVar);
                }
                dVar.f14574a++;
                long b7 = this.f14565j.b();
                if (Long.MAX_VALUE - b7 > max) {
                    j7 = b7 + max;
                }
                if (j7 > this.f14560e) {
                    this.f14560e = j7;
                    Future future = this.f14559d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f14559d = this.f14572q.schedule(new Runnable() { // from class: s2.b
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
        synchronized (this.f14556a) {
            if (this.f14558c > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    public void c() {
        if (this.f14571p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f14567l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f14556a) {
            try {
                f(null);
                if (this.f14570o.containsKey(null)) {
                    d dVar = (d) this.f14570o.get(null);
                    if (dVar != null) {
                        int i6 = dVar.f14574a - 1;
                        dVar.f14574a = i6;
                        if (i6 == 0) {
                            this.f14570o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f14567l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z6) {
        synchronized (this.f14556a) {
            this.f14562g = z6;
        }
    }
}
