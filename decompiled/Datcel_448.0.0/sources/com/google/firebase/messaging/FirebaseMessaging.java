package com.google.firebase.messaging;

import B5.b;
import C3.a;
import C5.f;
import J5.A;
import J5.C;
import J5.C0132j;
import J5.C0133k;
import J5.C0134l;
import J5.C0136n;
import J5.C0138p;
import J5.D;
import J5.F;
import J5.J;
import J5.s;
import J5.v;
import Q4.i;
import Z4.j;
import android.app.Application;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.crypto.tink.internal.r;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1192f;
import t3.C1269b;
import t3.d;
import t3.n;
import t3.o;
import x.C1427e;
import y5.c;

/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static D l;

    /* renamed from: n, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f10959n;

    /* renamed from: a, reason: collision with root package name */
    public final i f10960a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f10961b;

    /* renamed from: c, reason: collision with root package name */
    public final r f10962c;

    /* renamed from: d, reason: collision with root package name */
    public final C0132j f10963d;

    /* renamed from: e, reason: collision with root package name */
    public final s f10964e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f10965f;

    /* renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f10966g;

    /* renamed from: h, reason: collision with root package name */
    public final Task f10967h;

    /* renamed from: i, reason: collision with root package name */
    public final v f10968i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f10969j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f10958k = TimeUnit.HOURS.toSeconds(8);
    public static b m = new C0134l(0);

    public FirebaseMessaging(i iVar, b bVar, b bVar2, f fVar, b bVar3, c cVar) {
        final int i9 = 1;
        final int i10 = 0;
        iVar.b();
        Context context = iVar.f5448a;
        final v vVar = new v();
        vVar.f3955b = 0;
        vVar.f3956c = context;
        iVar.b();
        C1269b c1269b = new C1269b(iVar.f5448a);
        final r rVar = new r();
        rVar.f10776a = iVar;
        rVar.f10777b = vVar;
        rVar.f10778c = c1269b;
        rVar.f10779d = bVar;
        rVar.f10780e = bVar2;
        rVar.f10781f = fVar;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new a("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new a("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a("Firebase-Messaging-File-Io"));
        this.f10969j = false;
        m = bVar3;
        this.f10960a = iVar;
        this.f10964e = new s(this, cVar);
        iVar.b();
        final Context context2 = iVar.f5448a;
        this.f10961b = context2;
        C0133k c0133k = new C0133k();
        this.f10968i = vVar;
        this.f10962c = rVar;
        this.f10963d = new C0132j(newSingleThreadExecutor);
        this.f10965f = scheduledThreadPoolExecutor;
        this.f10966g = threadPoolExecutor;
        iVar.b();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(c0133k);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: J5.m

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f3931b;

            {
                this.f3931b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f3931b;
                        if (firebaseMessaging.f10964e.b()) {
                            firebaseMessaging.k();
                            break;
                        }
                        break;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.f3931b;
                        Context context3 = firebaseMessaging2.f10961b;
                        p8.a.m(context3);
                        AbstractC1192f.q(context3, firebaseMessaging2.f10962c, firebaseMessaging2.j());
                        if (firebaseMessaging2.j()) {
                            firebaseMessaging2.g();
                            break;
                        }
                        break;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new a("Firebase-Messaging-Topics-Io"));
        int i11 = J.f3859j;
        Task call = Tasks.call(scheduledThreadPoolExecutor2, new Callable() { // from class: J5.I
            @Override // java.util.concurrent.Callable
            public final Object call() {
                H h9;
                Context context3 = context2;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                v vVar2 = vVar;
                com.google.crypto.tink.internal.r rVar2 = rVar;
                synchronized (H.class) {
                    try {
                        WeakReference weakReference = H.f3850c;
                        h9 = weakReference != null ? (H) weakReference.get() : null;
                        if (h9 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            H h10 = new H(sharedPreferences, scheduledThreadPoolExecutor3);
                            synchronized (h10) {
                                h10.f3851a = C4.k.j(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            H.f3850c = new WeakReference(h10);
                            h9 = h10;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new J(firebaseMessaging, vVar2, h9, rVar2, context3, scheduledThreadPoolExecutor3);
            }
        });
        this.f10967h = call;
        call.addOnSuccessListener(scheduledThreadPoolExecutor, new C0136n(this, i10));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: J5.m

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f3931b;

            {
                this.f3931b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i9) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f3931b;
                        if (firebaseMessaging.f10964e.b()) {
                            firebaseMessaging.k();
                            break;
                        }
                        break;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.f3931b;
                        Context context3 = firebaseMessaging2.f10961b;
                        p8.a.m(context3);
                        AbstractC1192f.q(context3, firebaseMessaging2.f10962c, firebaseMessaging2.j());
                        if (firebaseMessaging2.j()) {
                            firebaseMessaging2.g();
                            break;
                        }
                        break;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j9) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f10959n == null) {
                    f10959n = new ScheduledThreadPoolExecutor(1, new a("TAG"));
                }
                f10959n.schedule(runnable, j9, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized FirebaseMessaging c() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = getInstance(i.f());
        }
        return firebaseMessaging;
    }

    public static synchronized D d(Context context) {
        D d4;
        synchronized (FirebaseMessaging.class) {
            try {
                if (l == null) {
                    l = new D(context);
                }
                d4 = l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return d4;
    }

    @Keep
    public static synchronized FirebaseMessaging getInstance(i iVar) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) iVar.d(FirebaseMessaging.class);
            com.google.android.gms.common.internal.D.h(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        C f9 = f();
        if (!m(f9)) {
            return f9.f3835a;
        }
        String b9 = v.b(this.f10960a);
        C0132j c0132j = this.f10963d;
        synchronized (c0132j) {
            task = (Task) ((C1427e) c0132j.f3927b).get(b9);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b9);
                }
                r rVar = this.f10962c;
                task = rVar.g(rVar.n(v.b((i) rVar.f10776a), "*", new Bundle())).onSuccessTask(this.f10966g, new C0138p(this, b9, f9, 0)).continueWithTask((ExecutorService) c0132j.f3926a, new D0.b(3, c0132j, b9));
                ((C1427e) c0132j.f3927b).put(b9, task);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + b9);
            }
        }
        try {
            return (String) Tasks.await(task);
        } catch (InterruptedException | ExecutionException e9) {
            throw new IOException(e9);
        }
    }

    public final String e() {
        i iVar = this.f10960a;
        iVar.b();
        return "[DEFAULT]".equals(iVar.f5449b) ? StringUtils.EMPTY : iVar.h();
    }

    public final C f() {
        C b9;
        D d4 = d(this.f10961b);
        String e9 = e();
        String b10 = v.b(this.f10960a);
        synchronized (d4) {
            b9 = C.b(d4.f3838a.getString(D.a(e9, b10), null));
        }
        return b9;
    }

    public final void g() {
        Task forException;
        int i9;
        C1269b c1269b = (C1269b) this.f10962c.f10778c;
        if (c1269b.f16261c.i() >= 241100000) {
            o e9 = o.e(c1269b.f16260b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (e9) {
                i9 = e9.f16298b;
                e9.f16298b = i9 + 1;
            }
            forException = e9.f(new n(i9, 5, bundle, 1)).continueWith(t3.i.f16276c, d.f16268c);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.f10965f, new C0136n(this, 1));
    }

    public final void h(A a2) {
        if (TextUtils.isEmpty(a2.f3825a.getString("google.to"))) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        Context context = this.f10961b;
        intent.putExtra("app", PendingIntent.getBroadcast(context, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        intent.putExtras(a2.f3825a);
        context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public final void i(boolean z8) {
        s sVar = this.f10964e;
        synchronized (sVar) {
            try {
                sVar.a();
                J5.r rVar = (J5.r) sVar.f3946c;
                if (rVar != null) {
                    ((j) ((c) sVar.f3945b)).c(rVar);
                    sVar.f3946c = null;
                }
                i iVar = ((FirebaseMessaging) sVar.f3948e).f10960a;
                iVar.b();
                SharedPreferences.Editor edit = iVar.f5448a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                edit.putBoolean("auto_init", z8);
                edit.apply();
                if (z8) {
                    ((FirebaseMessaging) sVar.f3948e).k();
                }
                sVar.f3947d = Boolean.valueOf(z8);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j() {
        String notificationDelegate;
        Context context = this.f10961b;
        p8.a.m(context);
        if (Build.VERSION.SDK_INT >= 29) {
            if (!(Binder.getCallingUid() == context.getApplicationInfo().uid)) {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
                return false;
            }
            notificationDelegate = ((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate();
            if ("com.google.android.gms".equals(notificationDelegate)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "GMS core is set for proxying");
                }
                if (this.f10960a.d(R4.a.class) != null || (AbstractC1032b.o() && m != null)) {
                    return true;
                }
            }
        } else if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
            return false;
        }
        return false;
    }

    public final void k() {
        if (m(f())) {
            synchronized (this) {
                if (!this.f10969j) {
                    l(0L);
                }
            }
        }
    }

    public final synchronized void l(long j9) {
        b(new F(this, Math.min(Math.max(30L, 2 * j9), f10958k)), j9);
        this.f10969j = true;
    }

    public final boolean m(C c3) {
        if (c3 != null) {
            return System.currentTimeMillis() > c3.f3837c + C.f3834d || !this.f10968i.a().equals(c3.f3836b);
        }
        return true;
    }
}
