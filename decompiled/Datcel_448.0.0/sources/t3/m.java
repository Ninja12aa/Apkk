package t3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.internal.cloudmessaging.zzf;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import r0.RunnableC1185c;

/* loaded from: classes.dex */
public final class m implements ServiceConnection {

    /* renamed from: c, reason: collision with root package name */
    public l5.g f16287c;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f16290f;

    /* renamed from: a, reason: collision with root package name */
    public int f16285a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Messenger f16286b = new Messenger(new zzf(Looper.getMainLooper(), new k4.e(this, 1)));

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f16288d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f16289e = new SparseArray();

    public /* synthetic */ m(o oVar) {
        this.f16290f = oVar;
    }

    public final synchronized void a(String str) {
        b(str, null);
    }

    public final synchronized void b(String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i9 = this.f16285a;
            if (i9 == 0) {
                throw new IllegalStateException();
            }
            if (i9 != 1 && i9 != 2) {
                if (i9 != 3) {
                    return;
                }
                this.f16285a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f16285a = 4;
            A3.b.a().b((Context) this.f16290f.f16299c, this);
            E0.l lVar = new E0.l(str, securityException);
            Iterator it = this.f16288d.iterator();
            while (it.hasNext()) {
                ((n) it.next()).b(lVar);
            }
            this.f16288d.clear();
            for (int i10 = 0; i10 < this.f16289e.size(); i10++) {
                ((n) this.f16289e.valueAt(i10)).b(lVar);
            }
            this.f16289e.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            if (this.f16285a == 2 && this.f16288d.isEmpty() && this.f16289e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f16285a = 3;
                A3.b.a().b((Context) this.f16290f.f16299c, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d(n nVar) {
        Throwable th;
        int i9;
        A3.b a2;
        Context context;
        try {
            try {
                i9 = this.f16285a;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                throw th;
            }
            try {
                if (i9 != 0) {
                    if (i9 == 1) {
                        this.f16288d.add(nVar);
                        return true;
                    }
                    if (i9 != 2) {
                        return false;
                    }
                    this.f16288d.add(nVar);
                    ((ScheduledExecutorService) this.f16290f.f16300d).execute(new l(this, 0));
                    return true;
                }
                this.f16288d.add(nVar);
                if (this.f16285a != 0) {
                    throw new IllegalStateException();
                }
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Starting bind to GmsCore");
                }
                this.f16285a = 1;
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                intent.setPackage("com.google.android.gms");
                try {
                    a2 = A3.b.a();
                    context = (Context) this.f16290f.f16299c;
                } catch (SecurityException e9) {
                    e = e9;
                }
                try {
                    if (a2.c(context, context.getClass().getName(), intent, this, 1, null)) {
                        ((ScheduledExecutorService) this.f16290f.f16300d).schedule(new l(this, 1), 30L, TimeUnit.SECONDS);
                    } else {
                        a("Unable to bind to service");
                    }
                } catch (SecurityException e10) {
                    e = e10;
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
        ((ScheduledExecutorService) this.f16290f.f16300d).execute(new RunnableC1185c(this, iBinder, 1));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        ((ScheduledExecutorService) this.f16290f.f16300d).execute(new l(this, 2));
    }
}
