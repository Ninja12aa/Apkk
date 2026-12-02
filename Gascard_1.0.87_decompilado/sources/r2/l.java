package r2;

import O2.RunnableC0225h0;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import io.sentry.util.q;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public int f12517a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Messenger f12518b;

    /* renamed from: c, reason: collision with root package name */
    public q f12519c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f12520d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f12521e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f12522f;

    public l(o oVar) {
        this.f12522f = oVar;
        Handler handler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: r2.k
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v8, types: [r2.n, java.lang.Exception] */
            /* JADX WARN: Type inference failed for: r1v5, types: [r2.n, java.lang.Exception] */
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i6 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Received response to request: " + i6);
                }
                l lVar = l.this;
                synchronized (lVar) {
                    try {
                        m mVar = (m) lVar.f12521e.get(i6);
                        if (mVar == 0) {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i6);
                            return true;
                        }
                        lVar.f12521e.remove(i6);
                        lVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            mVar.b(new Exception("Not supported by GmsCore", null));
                            return true;
                        }
                        switch (mVar.f12527e) {
                            case 0:
                                if (data.getBoolean("ack", false)) {
                                    mVar.c(null);
                                    return true;
                                }
                                mVar.b(new Exception("Invalid response to one way request", null));
                                return true;
                            default:
                                Bundle bundle = data.getBundle("data");
                                if (bundle == null) {
                                    bundle = Bundle.EMPTY;
                                }
                                mVar.c(bundle);
                                return true;
                        }
                    } finally {
                    }
                }
            }
        });
        Looper.getMainLooper();
        this.f12518b = new Messenger(handler);
        this.f12520d = new ArrayDeque();
        this.f12521e = new SparseArray();
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [r2.n, java.lang.Exception] */
    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i6 = this.f12517a;
            if (i6 != 0) {
                if (i6 != 1 && i6 != 2) {
                    if (i6 != 3) {
                        return;
                    }
                    this.f12517a = 4;
                    return;
                }
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Unbinding service");
                }
                this.f12517a = 4;
                B2.a.a().b((Context) this.f12522f.f12532b, this);
                ?? exc = new Exception(str, securityException);
                Iterator it = this.f12520d.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).b(exc);
                }
                this.f12520d.clear();
                for (int i7 = 0; i7 < this.f12521e.size(); i7++) {
                    ((m) this.f12521e.valueAt(i7)).b(exc);
                }
                this.f12521e.clear();
                return;
            }
            throw new IllegalStateException();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.f12517a == 2 && this.f12520d.isEmpty() && this.f12521e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f12517a = 3;
                B2.a.a().b((Context) this.f12522f.f12532b, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d(m mVar) {
        Throwable th;
        int i6;
        boolean z3;
        B2.a a6;
        Context context;
        try {
            try {
                i6 = this.f12517a;
                z3 = false;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                throw th;
            }
            try {
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            return false;
                        }
                        this.f12520d.add(mVar);
                        ((ScheduledExecutorService) this.f12522f.f12533c).execute(new j(this, 0));
                        return true;
                    }
                    this.f12520d.add(mVar);
                    return true;
                }
                this.f12520d.add(mVar);
                if (this.f12517a == 0) {
                    z3 = true;
                }
                v.j(z3);
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                }
                this.f12517a = 1;
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                intent.setPackage("com.google.android.gms");
                try {
                    a6 = B2.a.a();
                    context = (Context) this.f12522f.f12532b;
                } catch (SecurityException e5) {
                    e = e5;
                }
                try {
                    if (!a6.c(context, context.getClass().getName(), intent, this, 1, null)) {
                        a("Unable to bind to service");
                    } else {
                        ((ScheduledExecutorService) this.f12522f.f12533c).schedule(new j(this, 1), 30L, TimeUnit.SECONDS);
                    }
                } catch (SecurityException e6) {
                    e = e6;
                    b("Unable to bind to service", e);
                    return true;
                }
                return true;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f12522f.f12533c).execute(new RunnableC0225h0(this, 9, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f12522f.f12533c).execute(new j(this, 2));
    }
}
