package p148j5;

import D5.c;
import D5.d;
import D5.e;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import p227o5.C3129f;
import p227o5.C3130g;
import p227o5.ServiceConnectionC3124a;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ServiceConnectionC3124a f30534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f30535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f30537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f30538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f30539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f30540g;

    /* JADX INFO: renamed from: j5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
    public static final class C0371a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f30542b;

        @Deprecated
        public C0371a(String str, boolean z10) {
            this.f30541a = str;
            this.f30542b = z10;
        }

        @NonNull
        public final String toString() {
            String str = this.f30541a;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 7);
            sb2.append("{");
            sb2.append(str);
            sb2.append("}");
            sb2.append(this.f30542b);
            return sb2.toString();
        }
    }

    public a(@NonNull Context context) {
        this(context, 30000L, false, false);
    }

    @VisibleForTesting
    public a(@NonNull Context context, long j10, boolean z10, boolean z11) {
        Context applicationContext;
        this.f30537d = new Object();
        C3247p.h(context);
        if (z10 && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        this.f30539f = context;
        this.f30536c = false;
        this.f30540g = j10;
    }

    @NonNull
    public static C0371a a(@NonNull Context context) {
        a aVar = new a(context, -1L, true, false);
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            aVar.c();
            C0371a c0371aE = aVar.e();
            aVar.d(c0371aE, SystemClock.elapsedRealtime() - jElapsedRealtime, null);
            aVar.b();
            return c0371aE;
        } catch (Throwable th) {
            try {
                aVar.d(null, -1L, th);
                throw th;
            } catch (Throwable th2) {
                aVar.b();
                throw th2;
            }
        }
    }

    public final void b() {
        C3247p.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f30539f == null || this.f30534a == null) {
                    return;
                }
                try {
                    if (this.f30536c) {
                        p355w5.a.b().c(this.f30539f, this.f30534a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f30536c = false;
                this.f30535b = null;
                this.f30534a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @VisibleForTesting
    public final void c() {
        C3247p.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f30536c) {
                    b();
                }
                Context context = this.f30539f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int iC = C3129f.f33903b.c(context, 12451000);
                    if (iC != 0 && iC != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    ServiceConnectionC3124a serviceConnectionC3124a = new ServiceConnectionC3124a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!p355w5.a.b().a(context, intent, serviceConnectionC3124a, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f30534a = serviceConnectionC3124a;
                        try {
                            IBinder iBinderA = serviceConnectionC3124a.a(TimeUnit.MILLISECONDS);
                            int i10 = d.f1145e;
                            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f30535b = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new c(iBinderA);
                            this.f30536c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } catch (Throwable th2) {
                        throw new IOException(th2);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new C3130g(9);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @VisibleForTesting
    public final void d(C0371a c0371a, long j10, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap map = new HashMap();
            map.put("app_context", "1");
            if (c0371a != null) {
                map.put("limit_ad_tracking", true != c0371a.f30542b ? "0" : "1");
                String str = c0371a.f30541a;
                if (str != null) {
                    map.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                map.put("error", th.getClass().getName());
            }
            map.put("tag", "AdvertisingIdClient");
            map.put("time_spent", Long.toString(j10));
            new b(this, map).start();
        }
    }

    public final C0371a e() {
        C0371a c0371a;
        C3247p.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f30536c) {
                    synchronized (this.f30537d) {
                        c cVar = this.f30538e;
                        if (cVar == null || !cVar.f30547d) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.f30536c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e10) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e10);
                    }
                }
                C3247p.h(this.f30534a);
                C3247p.h(this.f30535b);
                try {
                    c0371a = new C0371a(this.f30535b.zzc(), this.f30535b.zze());
                } catch (RemoteException e11) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e11);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f30537d) {
            c cVar2 = this.f30538e;
            if (cVar2 != null) {
                cVar2.f30546c.countDown();
                try {
                    this.f30538e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j10 = this.f30540g;
            if (j10 > 0) {
                this.f30538e = new c(this, j10);
            }
        }
        return c0371a;
    }

    public final void finalize() throws Throwable {
        b();
        super.finalize();
    }
}
