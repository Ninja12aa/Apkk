package J5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class Q implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3886a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f3887b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f3888c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f3889d;

    /* renamed from: e, reason: collision with root package name */
    public O f3890e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3891f;

    public Q(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new C3.a("Firebase-FirebaseInstanceIdServiceConnection"));
        scheduledThreadPoolExecutor.setKeepAliveTime(40L, TimeUnit.SECONDS);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f3889d = new ArrayDeque();
        this.f3891f = false;
        Context applicationContext = context.getApplicationContext();
        this.f3886a = applicationContext;
        this.f3887b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f3888c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.f3889d.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                O o8 = this.f3890e;
                if (o8 == null || !o8.isBinderAlive()) {
                    c();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f3890e.a((P) this.f3889d.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Task b(Intent intent) {
        P p9;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            p9 = new P(intent);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f3888c;
            p9.f3885b.getTask().addOnCompleteListener(scheduledThreadPoolExecutor, new M(scheduledThreadPoolExecutor.schedule(new A6.m(p9, 16), 20L, TimeUnit.SECONDS), 2));
            this.f3889d.add(p9);
            a();
        } catch (Throwable th) {
            throw th;
        }
        return p9.f3885b.getTask();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b A[LOOP:0: B:20:0x0053->B:22:0x005b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        Q q4;
        ArrayDeque arrayDeque;
        A3.b a2;
        Context context;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder("binder is dead. start connection? ");
            sb.append(!this.f3891f);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.f3891f) {
            return;
        }
        this.f3891f = true;
        try {
            a2 = A3.b.a();
            context = this.f3886a;
            q4 = this;
            try {
            } catch (SecurityException e9) {
                e = e9;
                Log.e("FirebaseMessaging", "Exception while binding the service", e);
                q4.f3891f = false;
                while (true) {
                    arrayDeque = q4.f3889d;
                    if (!arrayDeque.isEmpty()) {
                    }
                    ((P) arrayDeque.poll()).f3885b.trySetResult(null);
                }
            }
        } catch (SecurityException e10) {
            e = e10;
            q4 = this;
        }
        if (a2.c(context, context.getClass().getName(), this.f3887b, q4, 65, null)) {
            return;
        }
        Log.e("FirebaseMessaging", "binding to the service failed");
        q4.f3891f = false;
        while (true) {
            arrayDeque = q4.f3889d;
            if (!arrayDeque.isEmpty()) {
                return;
            } else {
                ((P) arrayDeque.poll()).f3885b.trySetResult(null);
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.f3891f = false;
            if (iBinder instanceof O) {
                this.f3890e = (O) iBinder;
                a();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            while (true) {
                ArrayDeque arrayDeque = this.f3889d;
                if (arrayDeque.isEmpty()) {
                    return;
                } else {
                    ((P) arrayDeque.poll()).f3885b.trySetResult(null);
                }
            }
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
