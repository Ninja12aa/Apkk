package y2;

import C2.g;
import C2.h;
import F2.C;
import F2.P;
import Q2.d;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: y2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1893a {

    /* renamed from: a, reason: collision with root package name */
    public C2.a f12643a;

    /* renamed from: b, reason: collision with root package name */
    public d f12644b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12645c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12646d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public C1895c f12647e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f12648f;

    /* renamed from: g, reason: collision with root package name */
    public final long f12649g;

    public C1893a(Context context) {
        C.h(context);
        Context applicationContext = context.getApplicationContext();
        this.f12648f = applicationContext != null ? applicationContext : context;
        this.f12645c = false;
        this.f12649g = -1L;
    }

    public static P a(Context context) {
        C1893a c1893a = new C1893a(context);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            c1893a.c();
            P e6 = c1893a.e();
            d(e6, SystemClock.elapsedRealtime() - elapsedRealtime, null);
            return e6;
        } finally {
        }
    }

    public static void d(P p6, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap hashMap = new HashMap();
            String str = AppEventsConstants.EVENT_PARAM_VALUE_YES;
            hashMap.put("app_context", AppEventsConstants.EVENT_PARAM_VALUE_YES);
            if (p6 != null) {
                if (true != p6.f1530c) {
                    str = AppEventsConstants.EVENT_PARAM_VALUE_NO;
                }
                hashMap.put("limit_ad_tracking", str);
                String str2 = p6.f1529b;
                if (str2 != null) {
                    hashMap.put("ad_id_size", Integer.toString(str2.length()));
                }
            }
            if (th != null) {
                hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, th.getClass().getName());
            }
            hashMap.put(ViewHierarchyConstants.TAG_KEY, "AdvertisingIdClient");
            hashMap.put("time_spent", Long.toString(j));
            new C1894b(hashMap).start();
        }
    }

    public final void b() {
        C.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f12648f == null || this.f12643a == null) {
                    return;
                }
                try {
                    if (this.f12645c) {
                        K2.a.b().c(this.f12648f, this.f12643a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.f12645c = false;
                this.f12644b = null;
                this.f12643a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        C.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f12645c) {
                    b();
                }
                Context context = this.f12648f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int c6 = g.f822b.c(context, 12451000);
                    if (c6 != 0 && c6 != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    C2.a aVar = new C2.a();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!K2.a.b().a(context, intent, aVar, 1)) {
                            throw new IOException("Connection failure");
                        }
                        this.f12643a = aVar;
                        try {
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            IBinder a3 = aVar.a();
                            int i5 = Q2.c.f2945c;
                            IInterface queryLocalInterface = a3.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.f12644b = queryLocalInterface instanceof d ? (d) queryLocalInterface : new Q2.b(a3);
                            this.f12645c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new h(9);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final P e() {
        P p6;
        C.g("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.f12645c) {
                    synchronized (this.f12646d) {
                        C1895c c1895c = this.f12647e;
                        if (c1895c == null || !c1895c.f12654V) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.f12645c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e6) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e6);
                    }
                }
                C.h(this.f12643a);
                C.h(this.f12644b);
                try {
                    Q2.b bVar = (Q2.b) this.f12644b;
                    bVar.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    Parcel d4 = bVar.d(obtain, 1);
                    String readString = d4.readString();
                    d4.recycle();
                    Q2.b bVar2 = (Q2.b) this.f12644b;
                    bVar2.getClass();
                    Parcel obtain2 = Parcel.obtain();
                    obtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i5 = Q2.a.f2943a;
                    obtain2.writeInt(1);
                    Parcel d6 = bVar2.d(obtain2, 2);
                    boolean z2 = d6.readInt() != 0;
                    d6.recycle();
                    p6 = new P(1, readString, z2);
                } catch (RemoteException e7) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e7);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f12646d) {
            C1895c c1895c2 = this.f12647e;
            if (c1895c2 != null) {
                c1895c2.f12653U.countDown();
                try {
                    this.f12647e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.f12649g;
            if (j > 0) {
                this.f12647e = new C1895c(this, j);
            }
        }
        return p6;
    }

    public final void finalize() {
        b();
        super.finalize();
    }
}
