package t1;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.zaj;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class r implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    private final zaj f14688a;

    /* renamed from: h, reason: collision with root package name */
    private final Handler f14695h;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f14689b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f14690c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f14691d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f14692e = false;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicInteger f14693f = new AtomicInteger(0);

    /* renamed from: g, reason: collision with root package name */
    private boolean f14694g = false;

    /* renamed from: i, reason: collision with root package name */
    private final Object f14696i = new Object();

    public r(Looper looper, zaj zajVar) {
        this.f14688a = zajVar;
        this.f14695h = new f2.l(looper, this);
    }

    public final void a() {
        this.f14692e = false;
        this.f14693f.incrementAndGet();
    }

    public final void b() {
        this.f14692e = true;
    }

    public final void c(ConnectionResult connectionResult) {
        e.e(this.f14695h, "onConnectionFailure must only be called on the Handler thread");
        this.f14695h.removeMessages(1);
        synchronized (this.f14696i) {
            try {
                ArrayList arrayList = new ArrayList(this.f14691d);
                int i6 = this.f14693f.get();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = (GoogleApiClient.OnConnectionFailedListener) obj;
                    if (this.f14692e && this.f14693f.get() == i6) {
                        if (this.f14691d.contains(onConnectionFailedListener)) {
                            onConnectionFailedListener.onConnectionFailed(connectionResult);
                        }
                    }
                    return;
                }
            } finally {
            }
        }
    }

    public final void d(Bundle bundle) {
        e.e(this.f14695h, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f14696i) {
            try {
                e.q(!this.f14694g);
                this.f14695h.removeMessages(1);
                this.f14694g = true;
                e.q(this.f14690c.isEmpty());
                ArrayList arrayList = new ArrayList(this.f14689b);
                int i6 = this.f14693f.get();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) obj;
                    if (!this.f14692e || !this.f14688a.a() || this.f14693f.get() != i6) {
                        break;
                    } else if (!this.f14690c.contains(connectionCallbacks)) {
                        connectionCallbacks.onConnected(bundle);
                    }
                }
                this.f14690c.clear();
                this.f14694g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i6) {
        e.e(this.f14695h, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.f14695h.removeMessages(1);
        synchronized (this.f14696i) {
            try {
                this.f14694g = true;
                ArrayList arrayList = new ArrayList(this.f14689b);
                int i7 = this.f14693f.get();
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) obj;
                    if (!this.f14692e || this.f14693f.get() != i7) {
                        break;
                    } else if (this.f14689b.contains(connectionCallbacks)) {
                        connectionCallbacks.onConnectionSuspended(i6);
                    }
                }
                this.f14690c.clear();
                this.f14694g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        e.m(connectionCallbacks);
        synchronized (this.f14696i) {
            try {
                if (this.f14689b.contains(connectionCallbacks)) {
                    Log.w("GmsClientEvents", "registerConnectionCallbacks(): listener " + String.valueOf(connectionCallbacks) + " is already registered");
                } else {
                    this.f14689b.add(connectionCallbacks);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f14688a.a()) {
            Handler handler = this.f14695h;
            handler.sendMessage(handler.obtainMessage(1, connectionCallbacks));
        }
    }

    public final void g(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        e.m(onConnectionFailedListener);
        synchronized (this.f14696i) {
            try {
                if (this.f14691d.contains(onConnectionFailedListener)) {
                    Log.w("GmsClientEvents", "registerConnectionFailedListener(): listener " + String.valueOf(onConnectionFailedListener) + " is already registered");
                } else {
                    this.f14691d.add(onConnectionFailedListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        e.m(onConnectionFailedListener);
        synchronized (this.f14696i) {
            try {
                if (!this.f14691d.remove(onConnectionFailedListener)) {
                    Log.w("GmsClientEvents", "unregisterConnectionFailedListener(): listener " + String.valueOf(onConnectionFailedListener) + " not found");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 == 1) {
            GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) message.obj;
            synchronized (this.f14696i) {
                try {
                    if (this.f14692e && this.f14688a.a() && this.f14689b.contains(connectionCallbacks)) {
                        connectionCallbacks.onConnected(null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        Log.wtf("GmsClientEvents", "Don't know how to handle message: " + i6, new Exception());
        return false;
    }
}
