package O3;

import B.C0036y;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3197a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f3198b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f3199c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f3200d;

    /* renamed from: e, reason: collision with root package name */
    public K f3201e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3202f;

    public M(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new D2.a("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f3200d = new ArrayDeque();
        this.f3202f = false;
        Context applicationContext = context.getApplicationContext();
        this.f3197a = applicationContext;
        this.f3198b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f3199c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f3200d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                K k6 = this.f3201e;
                if (k6 != null && k6.isBinderAlive()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                    }
                    this.f3201e.a((L) this.f3200d.poll());
                } else {
                    c();
                    return;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized b3.o b(Intent intent) {
        L l4;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            l4 = new L(intent);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f3199c;
            l4.f3196b.f6233a.i(scheduledThreadPoolExecutor, new C0036y(8, scheduledThreadPoolExecutor.schedule(new A.d(18, l4), 20L, TimeUnit.SECONDS)));
            this.f3200d.add(l4);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return l4.f3196b.f6233a;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[LOOP:0: B:20:0x0053->B:22:0x005b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        M m6;
        ArrayDeque arrayDeque;
        B2.a a6;
        Context context;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder("binder is dead. start connection? ");
            sb.append(!this.f3202f);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (!this.f3202f) {
            this.f3202f = true;
            try {
                a6 = B2.a.a();
                context = this.f3197a;
                m6 = this;
                try {
                } catch (SecurityException e5) {
                    e = e5;
                    Log.e("FirebaseMessaging", "Exception while binding the service", e);
                    m6.f3202f = false;
                    while (true) {
                        arrayDeque = m6.f3200d;
                        if (arrayDeque.isEmpty()) {
                        }
                        ((L) arrayDeque.poll()).f3196b.d(null);
                    }
                }
            } catch (SecurityException e6) {
                e = e6;
                m6 = this;
            }
            if (!a6.c(context, context.getClass().getName(), this.f3198b, m6, 65, null)) {
                Log.e("FirebaseMessaging", "binding to the service failed");
                m6.f3202f = false;
                while (true) {
                    arrayDeque = m6.f3200d;
                    if (arrayDeque.isEmpty()) {
                        ((L) arrayDeque.poll()).f3196b.d(null);
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f3202f = false;
            if (!(iBinder instanceof K)) {
                Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
                ArrayDeque arrayDeque = this.f3200d;
                while (!arrayDeque.isEmpty()) {
                    ((L) arrayDeque.poll()).f3196b.d(null);
                }
                return;
            }
            this.f3201e = (K) iBinder;
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        a();
    }
}
