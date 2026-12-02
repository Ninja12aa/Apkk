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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    private final zaj f14690a;

    /* renamed from: h, reason: collision with root package name */
    private final Handler f14697h;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f14691b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f14692c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f14693d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f14694e = false;

    /* renamed from: f, reason: collision with root package name */
    private final AtomicInteger f14695f = new AtomicInteger(0);

    /* renamed from: g, reason: collision with root package name */
    private boolean f14696g = false;

    /* renamed from: i, reason: collision with root package name */
    private final Object f14698i = new Object();

    public r(Looper looper, zaj zajVar) {
        this.f14690a = zajVar;
        this.f14697h = new f2.l(looper, this);
    }

    public final void a() {
        this.f14694e = false;
        this.f14695f.incrementAndGet();
    }

    public final void b() {
        this.f14694e = true;
    }

    public final void c(ConnectionResult connectionResult) {
        e.e(this.f14697h, "onConnectionFailure must only be called on the Handler thread");
        this.f14697h.removeMessages(1);
        synchronized (this.f14698i) {
            try {
                ArrayList arrayList = new ArrayList(this.f14693d);
                int i6 = this.f14695f.get();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = (GoogleApiClient.OnConnectionFailedListener) obj;
                    if (this.f14694e && this.f14695f.get() == i6) {
                        if (this.f14693d.contains(onConnectionFailedListener)) {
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
        e.e(this.f14697h, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f14698i) {
            try {
                e.q(!this.f14696g);
                this.f14697h.removeMessages(1);
                this.f14696g = true;
                e.q(this.f14692c.isEmpty());
                ArrayList arrayList = new ArrayList(this.f14691b);
                int i6 = this.f14695f.get();
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) obj;
                    if (!this.f14694e || !this.f14690a.a() || this.f14695f.get() != i6) {
                        break;
                    } else if (!this.f14692c.contains(connectionCallbacks)) {
                        connectionCallbacks.onConnected(bundle);
                    }
                }
                this.f14692c.clear();
                this.f14696g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i6) {
        e.e(this.f14697h, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.f14697h.removeMessages(1);
        synchronized (this.f14698i) {
            try {
                this.f14696g = true;
                ArrayList arrayList = new ArrayList(this.f14691b);
                int i7 = this.f14695f.get();
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) obj;
                    if (!this.f14694e || this.f14695f.get() != i7) {
                        break;
                    } else if (this.f14691b.contains(connectionCallbacks)) {
                        connectionCallbacks.onConnectionSuspended(i6);
                    }
                }
                this.f14692c.clear();
                this.f14696g = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        e.m(connectionCallbacks);
        synchronized (this.f14698i) {
            try {
                if (this.f14691b.contains(connectionCallbacks)) {
                    Log.w("GmsClientEvents", "registerConnectionCallbacks(): listener " + String.valueOf(connectionCallbacks) + " is already registered");
                } else {
                    this.f14691b.add(connectionCallbacks);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f14690a.a()) {
            Handler handler = this.f14697h;
            handler.sendMessage(handler.obtainMessage(1, connectionCallbacks));
        }
    }

    public final void g(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        e.m(onConnectionFailedListener);
        synchronized (this.f14698i) {
            try {
                if (this.f14693d.contains(onConnectionFailedListener)) {
                    Log.w("GmsClientEvents", "registerConnectionFailedListener(): listener " + String.valueOf(onConnectionFailedListener) + " is already registered");
                } else {
                    this.f14693d.add(onConnectionFailedListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        e.m(onConnectionFailedListener);
        synchronized (this.f14698i) {
            try {
                if (!this.f14693d.remove(onConnectionFailedListener)) {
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
            synchronized (this.f14698i) {
                try {
                    if (this.f14694e && this.f14690a.a() && this.f14691b.contains(connectionCallbacks)) {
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
