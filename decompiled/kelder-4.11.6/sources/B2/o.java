package B2;

import B.C0009c0;
import B.C0028p;
import F2.C;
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
import com.google.firebase.messaging.Constants;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class o implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public int f359a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Messenger f360b;

    /* renamed from: c, reason: collision with root package name */
    public C0009c0 f361c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f362d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f363e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f364f;

    public o(q qVar) {
        this.f364f = qVar;
        R2.f fVar = new R2.f(Looper.getMainLooper(), new Handler.Callback() { // from class: B2.n
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                int i5 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Received response to request: " + i5);
                }
                o oVar = o.this;
                synchronized (oVar) {
                    try {
                        p pVar = (p) oVar.f363e.get(i5);
                        if (pVar == null) {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i5);
                            return true;
                        }
                        oVar.f363e.remove(i5);
                        oVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            pVar.b(new C0028p("Not supported by GmsCore", (Throwable) null));
                            return true;
                        }
                        switch (pVar.f369e) {
                            case 0:
                                if (data.getBoolean("ack", false)) {
                                    pVar.c(null);
                                    return true;
                                }
                                pVar.b(new C0028p("Invalid response to one way request", (Throwable) null));
                                return true;
                            default:
                                Bundle bundle = data.getBundle(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                                if (bundle == null) {
                                    bundle = Bundle.EMPTY;
                                }
                                pVar.c(bundle);
                                return true;
                        }
                    } finally {
                    }
                }
            }
        });
        Looper.getMainLooper();
        this.f360b = new Messenger(fVar);
        this.f362d = new ArrayDeque();
        this.f363e = new SparseArray();
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i5 = this.f359a;
            if (i5 == 0) {
                throw new IllegalStateException();
            }
            if (i5 != 1 && i5 != 2) {
                if (i5 != 3) {
                    return;
                }
                this.f359a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f359a = 4;
            K2.a.b().c((Context) this.f364f.f374T, this);
            C0028p c0028p = new C0028p(str, securityException);
            Iterator it = this.f362d.iterator();
            while (it.hasNext()) {
                ((p) it.next()).b(c0028p);
            }
            this.f362d.clear();
            for (int i6 = 0; i6 < this.f363e.size(); i6++) {
                ((p) this.f363e.valueAt(i6)).b(c0028p);
            }
            this.f363e.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.f359a == 2 && this.f362d.isEmpty() && this.f363e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f359a = 3;
                K2.a.b().c((Context) this.f364f.f374T, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d(p pVar) {
        int i5 = this.f359a;
        if (i5 != 0) {
            if (i5 == 1) {
                this.f362d.add(pVar);
                return true;
            }
            if (i5 != 2) {
                return false;
            }
            this.f362d.add(pVar);
            ((ScheduledExecutorService) this.f364f.f375U).execute(new m(this, 0));
            return true;
        }
        this.f362d.add(pVar);
        C.j(this.f359a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f359a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (K2.a.b().a((Context) this.f364f.f374T, intent, this, 1)) {
                ((ScheduledExecutorService) this.f364f.f375U).schedule(new m(this, 1), 30L, TimeUnit.SECONDS);
            } else {
                a("Unable to bind to service");
            }
        } catch (SecurityException e6) {
            b("Unable to bind to service", e6);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        ((ScheduledExecutorService) this.f364f.f375U).execute(new H.k(1, this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f364f.f375U).execute(new m(this, 2));
    }
}
