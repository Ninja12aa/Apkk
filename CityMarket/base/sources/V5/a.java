package V5;

import K5.f;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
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
import p275r5.C3247p;
import p370x5.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-stats@@17.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f8520n = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f8521o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Object f8522p = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f8524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ScheduledFuture f8526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f8528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public K5.a f8530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p370x5.b f8531i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f8532j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f8533k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f8534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ScheduledExecutorService f8535m;

    static {
        new c();
    }

    public a(@NonNull Context context, int i10, @NonNull String str) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f8523a = new Object();
        this.f8525c = 0;
        this.f8528f = new HashSet();
        this.f8529g = true;
        this.f8531i = p370x5.b.f37341a;
        this.f8533k = new HashMap();
        this.f8534l = new AtomicInteger(0);
        C3247p.f(str, "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f8530h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f8532j = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f8532j = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new f(sb2.toString());
        }
        this.f8524b = powerManager.newWakeLock(i10, str);
        Method method = h.f37352a;
        synchronized (h.class) {
            Boolean bool = h.f37356e;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = p270r0.a.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                h.f37356e = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i11 = p370x5.f.f37351a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfoA = p402z5.d.a(context).a(0, packageName);
                    if (applicationInfoA == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i12 = applicationInfoA.uid;
                        workSource = new WorkSource();
                        h.a(workSource, i12, packageName);
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f8524b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e10) {
                    Log.wtf("WakeLock", e10.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f8521o;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f8522p) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f8521o;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        int i13 = K5.e.f4197a;
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f8521o = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f8535m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public final void a(long j10) {
        this.f8534l.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f8520n), 1L);
        if (j10 > 0) {
            jMax = Math.min(j10, jMax);
        }
        synchronized (this.f8523a) {
            try {
                if (!b()) {
                    this.f8530h = K5.a.f4196a;
                    this.f8524b.acquire();
                    this.f8531i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f8525c++;
                if (this.f8529g) {
                    TextUtils.isEmpty(null);
                }
                d dVar = (d) this.f8533k.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f8533k.put(null, dVar);
                }
                dVar.f8537a++;
                this.f8531i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j11 = Long.MAX_VALUE - jElapsedRealtime > jMax ? jElapsedRealtime + jMax : Long.MAX_VALUE;
                if (j11 > this.f8527e) {
                    this.f8527e = j11;
                    ScheduledFuture scheduledFuture = this.f8526d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f8526d = this.f8535m.schedule(new Runnable() { // from class: V5.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a aVar = this.f8536a;
                            synchronized (aVar.f8523a) {
                                try {
                                    if (aVar.b()) {
                                        Log.e("WakeLock", String.valueOf(aVar.f8532j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                                        aVar.d();
                                        if (aVar.b()) {
                                            aVar.f8525c = 1;
                                            aVar.e();
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f8523a) {
            z10 = this.f8525c > 0;
        }
        return z10;
    }

    public final void c() {
        if (this.f8534l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f8532j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f8523a) {
            try {
                if (this.f8529g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f8533k.containsKey(null)) {
                    d dVar = (d) this.f8533k.get(null);
                    if (dVar != null) {
                        int i10 = dVar.f8537a - 1;
                        dVar.f8537a = i10;
                        if (i10 == 0) {
                            this.f8533k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f8532j).concat(" counter does not exist"));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f8528f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        throw null;
    }

    public final void e() {
        synchronized (this.f8523a) {
            try {
                if (b()) {
                    if (this.f8529g) {
                        int i10 = this.f8525c - 1;
                        this.f8525c = i10;
                        if (i10 > 0) {
                            return;
                        }
                    } else {
                        this.f8525c = 0;
                    }
                    d();
                    Iterator it = this.f8533k.values().iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).f8537a = 0;
                    }
                    this.f8533k.clear();
                    ScheduledFuture scheduledFuture = this.f8526d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f8526d = null;
                        this.f8527e = 0L;
                    }
                    if (this.f8524b.isHeld()) {
                        try {
                            try {
                                this.f8524b.release();
                                if (this.f8530h != null) {
                                    this.f8530h = null;
                                }
                            } catch (RuntimeException e10) {
                                if (!e10.getClass().equals(RuntimeException.class)) {
                                    throw e10;
                                }
                                Log.e("WakeLock", String.valueOf(this.f8532j).concat(" failed to release!"), e10);
                                if (this.f8530h != null) {
                                    this.f8530h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f8530h != null) {
                                this.f8530h = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f8532j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
