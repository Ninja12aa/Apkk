package l1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.ads_identifier.zzf;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import t1.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    p1.a f13521a;

    /* renamed from: b, reason: collision with root package name */
    zzf f13522b;

    /* renamed from: c, reason: collision with root package name */
    boolean f13523c;

    /* renamed from: d, reason: collision with root package name */
    final Object f13524d = new Object();

    /* renamed from: e, reason: collision with root package name */
    c f13525e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f13526f;

    /* renamed from: g, reason: collision with root package name */
    final long f13527g;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: l1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0150a {

        /* renamed from: a, reason: collision with root package name */
        private final String f13528a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f13529b;

        public C0150a(String str, boolean z6) {
            this.f13528a = str;
            this.f13529b = z6;
        }

        public String a() {
            return this.f13528a;
        }

        public boolean b() {
            return this.f13529b;
        }

        public String toString() {
            String str = this.f13528a;
            boolean z6 = this.f13529b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
            sb.append("{");
            sb.append(str);
            sb.append("}");
            sb.append(z6);
            return sb.toString();
        }
    }

    public a(Context context, long j6, boolean z6, boolean z7) {
        Context applicationContext;
        e.m(context);
        if (z6 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f13526f = context;
        this.f13523c = false;
        this.f13527g = j6;
    }

    public static C0150a a(Context context) {
        a aVar = new a(context, -1L, true, false);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            aVar.d(false);
            C0150a f6 = aVar.f(-1);
            aVar.e(f6, true, 0.0f, SystemClock.elapsedRealtime() - elapsedRealtime, "", null);
            return f6;
        } finally {
        }
    }

    private final C0150a f(int i6) {
        C0150a c0150a;
        e.l("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f13523c) {
                    synchronized (this.f13524d) {
                        c cVar = this.f13525e;
                        if (cVar == null || !cVar.f13534g) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        d(false);
                        if (!this.f13523c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e6) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e6);
                    }
                }
                e.m(this.f13521a);
                e.m(this.f13522b);
                try {
                    c0150a = new C0150a(this.f13522b.zzc(), this.f13522b.r(true));
                } catch (RemoteException e7) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e7);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g();
        return c0150a;
    }

    private final void g() {
        synchronized (this.f13524d) {
            c cVar = this.f13525e;
            if (cVar != null) {
                cVar.f13533f.countDown();
                try {
                    this.f13525e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j6 = this.f13527g;
            if (j6 > 0) {
                this.f13525e = new c(this, j6);
            }
        }
    }

    public final void c() {
        e.l("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f13526f != null && this.f13521a != null) {
                    try {
                        if (this.f13523c) {
                            z1.a.b().c(this.f13526f, this.f13521a);
                        }
                    } catch (Throwable th) {
                        Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                    }
                    this.f13523c = false;
                    this.f13522b = null;
                    this.f13521a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    protected final void d(boolean z6) {
        e.l("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f13523c) {
                    c();
                }
                Context context = this.f13526f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int j6 = com.google.android.gms.common.b.h().j(context, com.google.android.gms.common.d.f7322a);
                    if (j6 != 0 && j6 != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    p1.a aVar = new p1.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (z1.a.b().a(context, intent, aVar, 1)) {
                            this.f13521a = aVar;
                            try {
                                this.f13522b = e2.e.O(aVar.a(10000L, TimeUnit.MILLISECONDS));
                                this.f13523c = true;
                                if (z6) {
                                    g();
                                }
                            } catch (InterruptedException unused) {
                                throw new IOException("Interrupted exception");
                            } catch (Throwable th) {
                                throw new IOException(th);
                            }
                        } else {
                            throw new IOException("Connection failure");
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new p1.d(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    final boolean e(C0150a c0150a, boolean z6, float f6, long j6, String str, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap hashMap = new HashMap();
            String str2 = "1";
            hashMap.put("app_context", "1");
            if (c0150a != null) {
                if (true != c0150a.b()) {
                    str2 = "0";
                }
                hashMap.put("limit_ad_tracking", str2);
                String a7 = c0150a.a();
                if (a7 != null) {
                    hashMap.put("ad_id_size", Integer.toString(a7.length()));
                }
            }
            if (th != null) {
                hashMap.put("error", th.getClass().getName());
            }
            hashMap.put("tag", "AdvertisingIdClient");
            hashMap.put("time_spent", Long.toString(j6));
            new b(this, hashMap).start();
            return true;
        }
        return false;
    }

    protected final void finalize() {
        c();
        super.finalize();
    }

    public static void b(boolean z6) {
    }
}
