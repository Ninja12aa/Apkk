package com.google.android.gms.internal.measurement;

import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class F3 {

    /* renamed from: h, reason: collision with root package name */
    public static volatile F3 f6826h;

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f6827a;

    /* renamed from: b, reason: collision with root package name */
    public final AppMeasurementSdk f6828b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6829c;

    /* renamed from: d, reason: collision with root package name */
    public int f6830d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6831e;

    /* renamed from: f, reason: collision with root package name */
    public volatile W2 f6832f;

    /* renamed from: g, reason: collision with root package name */
    public volatile long f6833g;

    public F3(Context context, Bundle bundle) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0977v3(this));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f6827a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f6828b = new AppMeasurementSdk(this);
        this.f6829c = new ArrayList();
        try {
            if (g3.D0.b(context, g3.D0.a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, F3.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f6831e = true;
                    Log.w("FA", "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        c(new C0941r3(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new E3(this));
        }
    }

    public static F3 e(Context context, Bundle bundle) {
        F2.C.h(context);
        if (f6826h == null) {
            synchronized (F3.class) {
                try {
                    if (f6826h == null) {
                        f6826h = new F3(context, bundle == null ? new Bundle() : new Bundle(bundle));
                    }
                } finally {
                }
            }
        }
        return f6826h;
    }

    public final Map a(String str, String str2, boolean z2) {
        T2 t22 = new T2();
        c(new C0876k3(this, str, str2, z2, t22));
        Bundle f6 = t22.f(5000L);
        if (f6 == null || f6.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap hashMap = new HashMap(f6.size());
        for (String str3 : f6.keySet()) {
            Object obj = f6.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                hashMap.put(str3, obj);
            }
        }
        return hashMap;
    }

    public final int b(String str) {
        T2 t22 = new T2();
        c(new C0941r3(this, str, t22));
        Integer num = (Integer) T2.J(t22.f(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final void c(A3 a3) {
        this.f6827a.execute(a3);
    }

    public final void d(Exception exc, boolean z2, boolean z6) {
        this.f6831e |= z2;
        if (z2) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z6) {
            c(new C0941r3(this, "Error with data collection. Data lost.", exc));
        }
        Log.w("FA", "Error with data collection. Data lost.", exc);
    }

    public final void f(g3.F0 f02) {
        F2.C.h(f02);
        ArrayList arrayList = this.f6829c;
        synchronized (arrayList) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                try {
                    if (f02.equals(((Pair) arrayList.get(i5)).first)) {
                        Log.w("FA", "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            C3 c32 = new C3(f02);
            arrayList.add(new Pair(f02, c32));
            if (this.f6832f != null) {
                try {
                    this.f6832f.registerOnMeasurementEventListener(c32);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            c(new C1004y3(this, c32, 0));
        }
    }

    public final List g(String str, String str2) {
        T2 t22 = new T2();
        c(new C0896m3(this, str, str2, t22));
        List list = (List) T2.J(t22.f(5000L), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final long h() {
        T2 t22 = new T2();
        c(new C0959t3(this, t22, 2));
        Long l6 = (Long) T2.J(t22.f(500L), Long.class);
        if (l6 != null) {
            return l6.longValue();
        }
        long nextLong = new Random(System.nanoTime() ^ System.currentTimeMillis()).nextLong();
        int i5 = this.f6830d + 1;
        this.f6830d = i5;
        return nextLong + i5;
    }
}
