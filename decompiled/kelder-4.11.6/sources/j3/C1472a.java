package j3;

import F2.C;
import F4.f;
import L2.c;
import L2.e;
import X2.AbstractC0328t4;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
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

/* renamed from: j3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1472a {

    /* renamed from: n, reason: collision with root package name */
    public static final long f10270n = TimeUnit.DAYS.toMillis(366);

    /* renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f10271o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final Object f10272p = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f10273a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f10274b;

    /* renamed from: c, reason: collision with root package name */
    public int f10275c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f10276d;

    /* renamed from: e, reason: collision with root package name */
    public long f10277e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f10278f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f10279g;

    /* renamed from: h, reason: collision with root package name */
    public Z2.a f10280h;

    /* renamed from: i, reason: collision with root package name */
    public final c f10281i;
    public final String j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f10282k;

    /* renamed from: l, reason: collision with root package name */
    public final AtomicInteger f10283l;

    /* renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f10284m;

    public C1472a(Context context) {
        boolean z2;
        String packageName = context.getPackageName();
        this.f10273a = new Object();
        this.f10275c = 0;
        this.f10278f = new HashSet();
        this.f10279g = true;
        this.f10281i = c.f2334a;
        this.f10282k = new HashMap();
        this.f10283l = new AtomicInteger(0);
        C.f("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f10280h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new f(sb.toString(), 2);
        }
        this.f10274b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = L2.f.f2345a;
        synchronized (L2.f.class) {
            Boolean bool = L2.f.f2349e;
            if (bool != null) {
                z2 = bool.booleanValue();
            } else {
                z2 = AbstractC0328t4.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                L2.f.f2349e = Boolean.valueOf(z2);
            }
        }
        if (z2) {
            int i5 = e.f2344a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo c6 = N2.b.a(context).c(0, packageName);
                    if (c6 == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i6 = c6.uid;
                        workSource = new WorkSource();
                        L2.f.a(workSource, i6, packageName);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f10274b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e6) {
                    Log.wtf("WakeLock", e6.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorService = f10271o;
        if (scheduledExecutorService == null) {
            synchronized (f10272p) {
                try {
                    scheduledExecutorService = f10271o;
                    if (scheduledExecutorService == null) {
                        scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f10271o = scheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.f10284m = scheduledExecutorService;
    }

    public final void a(long j) {
        this.f10283l.incrementAndGet();
        long max = Math.max(Math.min(Long.MAX_VALUE, f10270n), 1L);
        if (j > 0) {
            max = Math.min(j, max);
        }
        synchronized (this.f10273a) {
            try {
                if (!b()) {
                    this.f10280h = Z2.a.f5071S;
                    this.f10274b.acquire();
                    this.f10281i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f10275c++;
                if (this.f10279g) {
                    TextUtils.isEmpty(null);
                }
                C1473b c1473b = (C1473b) this.f10282k.get(null);
                if (c1473b == null) {
                    c1473b = new C1473b();
                    this.f10282k.put(null, c1473b);
                }
                c1473b.f10285a++;
                this.f10281i.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j6 = Long.MAX_VALUE - elapsedRealtime > max ? elapsedRealtime + max : Long.MAX_VALUE;
                if (j6 > this.f10277e) {
                    this.f10277e = j6;
                    ScheduledFuture scheduledFuture = this.f10276d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f10276d = this.f10284m.schedule(new A3.a(22, this), max, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z2;
        synchronized (this.f10273a) {
            z2 = this.f10275c > 0;
        }
        return z2;
    }

    public final void c() {
        if (this.f10283l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f10273a) {
            try {
                if (this.f10279g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f10282k.containsKey(null)) {
                    C1473b c1473b = (C1473b) this.f10282k.get(null);
                    if (c1473b != null) {
                        int i5 = c1473b.f10285a - 1;
                        c1473b.f10285a = i5;
                        if (i5 == 0) {
                            this.f10282k.remove(null);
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
        HashSet hashSet = this.f10278f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public final void e() {
        synchronized (this.f10273a) {
            try {
                if (b()) {
                    if (this.f10279g) {
                        int i5 = this.f10275c - 1;
                        this.f10275c = i5;
                        if (i5 > 0) {
                            return;
                        }
                    } else {
                        this.f10275c = 0;
                    }
                    d();
                    Iterator it = this.f10282k.values().iterator();
                    while (it.hasNext()) {
                        ((C1473b) it.next()).f10285a = 0;
                    }
                    this.f10282k.clear();
                    ScheduledFuture scheduledFuture = this.f10276d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f10276d = null;
                        this.f10277e = 0L;
                    }
                    if (this.f10274b.isHeld()) {
                        try {
                            try {
                                this.f10274b.release();
                                if (this.f10280h != null) {
                                    this.f10280h = null;
                                }
                            } catch (RuntimeException e6) {
                                if (!e6.getClass().equals(RuntimeException.class)) {
                                    throw e6;
                                }
                                Log.e("WakeLock", String.valueOf(this.j).concat(" failed to release!"), e6);
                                if (this.f10280h != null) {
                                    this.f10280h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f10280h != null) {
                                this.f10280h = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
