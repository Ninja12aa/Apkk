package a3;

import B.AbstractC0025m0;
import B0.RunnableC0053p;
import C2.d;
import C2.e;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import d0.c;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0670a {

    /* renamed from: n, reason: collision with root package name */
    public static final long f5459n = TimeUnit.DAYS.toMillis(366);

    /* renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f5460o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final Object f5461p = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f5462a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f5463b;

    /* renamed from: c, reason: collision with root package name */
    public int f5464c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f5465d;

    /* renamed from: e, reason: collision with root package name */
    public long f5466e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f5467f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5468g;

    /* renamed from: h, reason: collision with root package name */
    public R2.a f5469h;

    /* renamed from: i, reason: collision with root package name */
    public final C2.a f5470i;
    public final String j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f5471k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f5472l;

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f5473m;

    public C0670a(Context context) {
        boolean z3;
        boolean z4;
        String str;
        String packageName = context.getPackageName();
        this.f5462a = new Object();
        this.f5464c = 0;
        this.f5467f = new HashSet();
        this.f5468g = true;
        this.f5470i = C2.a.f683a;
        this.f5471k = new HashMap();
        this.f5472l = new AtomicInteger(0);
        v.e("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f5469h = null;
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            if ("wake:com.google.firebase.iid.WakeLockHolder".length() != 0) {
                str = "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder");
            } else {
                str = new String("*gcore*:");
            }
            this.j = str;
        } else {
            this.j = "wake:com.google.firebase.iid.WakeLockHolder";
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager != null) {
            this.f5463b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
            Method method = e.f693a;
            synchronized (e.class) {
                Boolean bool = e.f697e;
                if (bool != null) {
                    z3 = bool.booleanValue();
                } else {
                    if (c.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    e.f697e = Boolean.valueOf(z3);
                }
            }
            if (z3) {
                int i6 = d.f692a;
                if (packageName != null && !packageName.trim().isEmpty()) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                packageName = z4 ? context.getPackageName() : packageName;
                if (context.getPackageManager() != null && packageName != null) {
                    try {
                        ApplicationInfo applicationInfo = E2.c.a(context).f899a.getPackageManager().getApplicationInfo(packageName, 0);
                        if (applicationInfo == null) {
                            Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                        } else {
                            int i7 = applicationInfo.uid;
                            workSource = new WorkSource();
                            e.a(workSource, i7, packageName);
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                    }
                }
                if (workSource != null) {
                    try {
                        this.f5463b.setWorkSource(workSource);
                    } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e5) {
                        Log.wtf("WakeLock", e5.toString());
                    }
                }
            }
            ScheduledExecutorService scheduledExecutorService = f5460o;
            if (scheduledExecutorService == null) {
                synchronized (f5461p) {
                    try {
                        scheduledExecutorService = f5460o;
                        if (scheduledExecutorService == null) {
                            scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                            f5460o = scheduledExecutorService;
                        }
                    } finally {
                    }
                }
            }
            this.f5473m = scheduledExecutorService;
            return;
        }
        StringBuilder sb = new StringBuilder(29);
        sb.append((CharSequence) "expected a non-null reference", 0, 29);
        throw new RuntimeException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(long j) {
        this.f5472l.incrementAndGet();
        long j6 = Long.MAX_VALUE;
        long max = Math.max(Math.min(Long.MAX_VALUE, f5459n), 1L);
        if (j > 0) {
            max = Math.min(j, max);
        }
        synchronized (this.f5462a) {
            try {
                if (!b()) {
                    this.f5469h = R2.a.f3922H;
                    this.f5463b.acquire();
                    this.f5470i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f5464c++;
                if (this.f5468g) {
                    TextUtils.isEmpty(null);
                }
                C0671b c0671b = (C0671b) this.f5471k.get(null);
                C0671b c0671b2 = c0671b;
                if (c0671b == null) {
                    Object obj = new Object();
                    this.f5471k.put(null, obj);
                    c0671b2 = obj;
                }
                c0671b2.f5474a++;
                this.f5470i.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (Long.MAX_VALUE - elapsedRealtime > max) {
                    j6 = elapsedRealtime + max;
                }
                if (j6 > this.f5466e) {
                    this.f5466e = j6;
                    ScheduledFuture scheduledFuture = this.f5465d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f5465d = this.f5473m.schedule(new RunnableC0053p(11, this), max, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z3;
        synchronized (this.f5462a) {
            if (this.f5464c > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    public final void c() {
        if (this.f5472l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f5462a) {
            try {
                if (this.f5468g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f5471k.containsKey(null)) {
                    C0671b c0671b = (C0671b) this.f5471k.get(null);
                    if (c0671b != null) {
                        int i6 = c0671b.f5474a - 1;
                        c0671b.f5474a = i6;
                        if (i6 == 0) {
                            this.f5471k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.j).concat(" counter does not exist"));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f5467f;
        if (!hashSet.isEmpty()) {
            ArrayList arrayList = new ArrayList(hashSet);
            hashSet.clear();
            if (arrayList.size() <= 0) {
            } else {
                throw AbstractC0025m0.g(arrayList, 0);
            }
        }
    }

    public final void e() {
        synchronized (this.f5462a) {
            try {
                if (!b()) {
                    return;
                }
                if (this.f5468g) {
                    int i6 = this.f5464c - 1;
                    this.f5464c = i6;
                    if (i6 > 0) {
                        return;
                    }
                } else {
                    this.f5464c = 0;
                }
                d();
                Iterator it = this.f5471k.values().iterator();
                while (it.hasNext()) {
                    ((C0671b) it.next()).f5474a = 0;
                }
                this.f5471k.clear();
                ScheduledFuture scheduledFuture = this.f5465d;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    this.f5465d = null;
                    this.f5466e = 0L;
                }
                if (this.f5463b.isHeld()) {
                    try {
                        try {
                            this.f5463b.release();
                            if (this.f5469h != null) {
                                this.f5469h = null;
                            }
                        } catch (RuntimeException e5) {
                            if (e5.getClass().equals(RuntimeException.class)) {
                                Log.e("WakeLock", String.valueOf(this.j).concat(" failed to release!"), e5);
                                if (this.f5469h != null) {
                                    this.f5469h = null;
                                }
                            } else {
                                throw e5;
                            }
                        }
                    } catch (Throwable th) {
                        if (this.f5469h != null) {
                            this.f5469h = null;
                        }
                        throw th;
                    }
                } else {
                    Log.e("WakeLock", String.valueOf(this.j).concat(" should be held!"));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
