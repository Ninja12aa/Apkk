package N3;

import B3.e;
import B3.f;
import C6.c;
import J.d;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.internal.stats.zzb;
import com.google.android.gms.internal.stats.zzh;
import com.google.android.gms.internal.stats.zzi;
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

/* loaded from: classes.dex */
public final class a {

    /* renamed from: n, reason: collision with root package name */
    public static final long f4702n = TimeUnit.DAYS.toMillis(366);

    /* renamed from: o, reason: collision with root package name */
    public static volatile ScheduledExecutorService f4703o = null;

    /* renamed from: p, reason: collision with root package name */
    public static final Object f4704p = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f4705a;

    /* renamed from: b, reason: collision with root package name */
    public final PowerManager.WakeLock f4706b;

    /* renamed from: c, reason: collision with root package name */
    public int f4707c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f4708d;

    /* renamed from: e, reason: collision with root package name */
    public long f4709e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f4710f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4711g;

    /* renamed from: h, reason: collision with root package name */
    public zzb f4712h;

    /* renamed from: i, reason: collision with root package name */
    public final B3.a f4713i;

    /* renamed from: j, reason: collision with root package name */
    public final String f4714j;

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f4715k;
    public final AtomicInteger l;
    public final ScheduledExecutorService m;

    public a(Context context) {
        boolean z8;
        String packageName = context.getPackageName();
        this.f4705a = new Object();
        this.f4707c = 0;
        this.f4710f = new HashSet();
        this.f4711g = true;
        this.f4713i = B3.a.f423a;
        this.f4715k = new HashMap();
        this.l = new AtomicInteger(0);
        D.e("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f4712h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f4714j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f4714j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new zzi(sb.toString());
        }
        this.f4706b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = f.f434a;
        synchronized (f.class) {
            Boolean bool = f.f436c;
            if (bool != null) {
                z8 = bool.booleanValue();
            } else {
                z8 = d.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                f.f436c = Boolean.valueOf(z8);
            }
        }
        if (z8) {
            int i9 = e.f433a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfo = D3.d.a(context).f16552a.getPackageManager().getApplicationInfo(packageName, 0);
                    if (applicationInfo == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i10 = applicationInfo.uid;
                        workSource = new WorkSource();
                        Method method2 = f.f435b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i10), packageName);
                            } catch (Exception e9) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e9);
                            }
                        } else {
                            Method method3 = f.f434a;
                            if (method3 != null) {
                                try {
                                    method3.invoke(workSource, Integer.valueOf(i10));
                                } catch (Exception e10) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e10);
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f4706b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e11) {
                    Log.wtf("WakeLock", e11.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorService = f4703o;
        if (scheduledExecutorService == null) {
            synchronized (f4704p) {
                try {
                    scheduledExecutorService = f4703o;
                    if (scheduledExecutorService == null) {
                        zzh.zza();
                        scheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f4703o = scheduledExecutorService;
                    }
                } finally {
                }
            }
        }
        this.m = scheduledExecutorService;
    }

    public final void a(long j9) {
        this.l.incrementAndGet();
        long max = Math.max(Math.min(Long.MAX_VALUE, f4702n), 1L);
        if (j9 > 0) {
            max = Math.min(j9, max);
        }
        synchronized (this.f4705a) {
            try {
                if (!b()) {
                    this.f4712h = zzb.zza(false, null);
                    this.f4706b.acquire();
                    this.f4713i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f4707c++;
                if (this.f4711g) {
                    TextUtils.isEmpty(null);
                }
                b bVar = (b) this.f4715k.get(null);
                if (bVar == null) {
                    bVar = new b();
                    this.f4715k.put(null, bVar);
                }
                bVar.f4716a++;
                this.f4713i.getClass();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                long j10 = Long.MAX_VALUE - elapsedRealtime > max ? elapsedRealtime + max : Long.MAX_VALUE;
                if (j10 > this.f4709e) {
                    this.f4709e = j10;
                    ScheduledFuture scheduledFuture = this.f4708d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f4708d = this.m.schedule(new c(this, 4), max, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z8;
        synchronized (this.f4705a) {
            z8 = this.f4707c > 0;
        }
        return z8;
    }

    public final void c() {
        if (this.l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f4714j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f4705a) {
            try {
                if (this.f4711g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f4715k.containsKey(null)) {
                    b bVar = (b) this.f4715k.get(null);
                    if (bVar != null) {
                        int i9 = bVar.f4716a - 1;
                        bVar.f4716a = i9;
                        if (i9 == 0) {
                            this.f4715k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f4714j).concat(" counter does not exist"));
                }
                e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        HashSet hashSet = this.f4710f;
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
        synchronized (this.f4705a) {
            try {
                if (b()) {
                    if (this.f4711g) {
                        int i9 = this.f4707c - 1;
                        this.f4707c = i9;
                        if (i9 > 0) {
                            return;
                        }
                    } else {
                        this.f4707c = 0;
                    }
                    d();
                    Iterator it = this.f4715k.values().iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).f4716a = 0;
                    }
                    this.f4715k.clear();
                    ScheduledFuture scheduledFuture = this.f4708d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f4708d = null;
                        this.f4709e = 0L;
                    }
                    if (this.f4706b.isHeld()) {
                        try {
                            try {
                                this.f4706b.release();
                                if (this.f4712h != null) {
                                    this.f4712h = null;
                                }
                            } catch (RuntimeException e9) {
                                if (!e9.getClass().equals(RuntimeException.class)) {
                                    throw e9;
                                }
                                Log.e("WakeLock", String.valueOf(this.f4714j).concat(" failed to release!"), e9);
                                if (this.f4712h != null) {
                                    this.f4712h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f4712h != null) {
                                this.f4712h = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f4714j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
