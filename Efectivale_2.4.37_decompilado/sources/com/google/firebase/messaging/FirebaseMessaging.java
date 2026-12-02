package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.firebase.FirebaseApp;
import com.google.firebase.events.EventHandler;
import com.google.firebase.events.Subscriber;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RequestDeduplicator;
import com.google.firebase.messaging.u0;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class FirebaseMessaging {

    /* renamed from: n, reason: collision with root package name */
    private static final long f10951n = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: o, reason: collision with root package name */
    private static u0 f10952o;

    /* renamed from: p, reason: collision with root package name */
    static TransportFactory f10953p;

    /* renamed from: q, reason: collision with root package name */
    static ScheduledExecutorService f10954q;

    /* renamed from: a, reason: collision with root package name */
    private final FirebaseApp f10955a;

    /* renamed from: b, reason: collision with root package name */
    private final FirebaseInstanceIdInternal f10956b;

    /* renamed from: c, reason: collision with root package name */
    private final FirebaseInstallationsApi f10957c;

    /* renamed from: d, reason: collision with root package name */
    private final Context f10958d;

    /* renamed from: e, reason: collision with root package name */
    private final c0 f10959e;

    /* renamed from: f, reason: collision with root package name */
    private final RequestDeduplicator f10960f;

    /* renamed from: g, reason: collision with root package name */
    private final a f10961g;

    /* renamed from: h, reason: collision with root package name */
    private final Executor f10962h;

    /* renamed from: i, reason: collision with root package name */
    private final Executor f10963i;

    /* renamed from: j, reason: collision with root package name */
    private final com.google.android.gms.tasks.c f10964j;

    /* renamed from: k, reason: collision with root package name */
    private final h0 f10965k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10966l;

    /* renamed from: m, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f10967m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        private final Subscriber f10968a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f10969b;

        /* renamed from: c, reason: collision with root package name */
        private EventHandler f10970c;

        /* renamed from: d, reason: collision with root package name */
        private Boolean f10971d;

        a(Subscriber subscriber) {
            this.f10968a = subscriber;
        }

        private Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context j6 = FirebaseMessaging.this.f10955a.j();
            SharedPreferences sharedPreferences = j6.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = j6.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(j6.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
                }
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void a() {
            try {
                if (this.f10969b) {
                    return;
                }
                Boolean d6 = d();
                this.f10971d = d6;
                if (d6 == null) {
                    EventHandler eventHandler = new EventHandler() { // from class: com.google.firebase.messaging.y
                        @Override // com.google.firebase.events.EventHandler
                        public final void a(a4.a aVar) {
                            FirebaseMessaging.a.this.c(aVar);
                        }
                    };
                    this.f10970c = eventHandler;
                    this.f10968a.a(k3.a.class, eventHandler);
                }
                this.f10969b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean b() {
            boolean s6;
            try {
                a();
                Boolean bool = this.f10971d;
                if (bool != null) {
                    s6 = bool.booleanValue();
                } else {
                    s6 = FirebaseMessaging.this.f10955a.s();
                }
            } catch (Throwable th) {
                throw th;
            }
            return s6;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ void c(a4.a aVar) {
            if (b()) {
                FirebaseMessaging.this.v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, TransportFactory transportFactory, Subscriber subscriber) {
        this(firebaseApp, firebaseInstanceIdInternal, provider, provider2, firebaseInstallationsApi, transportFactory, subscriber, new h0(firebaseApp.j()));
    }

    private static synchronized u0 f(Context context) {
        u0 u0Var;
        synchronized (FirebaseMessaging.class) {
            try {
                if (f10952o == null) {
                    f10952o = new u0(context);
                }
                u0Var = f10952o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return u0Var;
    }

    private String g() {
        if ("[DEFAULT]".equals(this.f10955a.l())) {
            return "";
        }
        return this.f10955a.n();
    }

    @NonNull
    @Keep
    static synchronized FirebaseMessaging getInstance(@NonNull FirebaseApp firebaseApp) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) firebaseApp.i(FirebaseMessaging.class);
            t1.e.n(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public static TransportFactory j() {
        return f10953p;
    }

    private void k(String str) {
        if ("[DEFAULT]".equals(this.f10955a.l())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                String valueOf = String.valueOf(this.f10955a.l());
                if (valueOf.length() != 0) {
                    "Invoking onNewToken for app: ".concat(valueOf);
                }
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new n(this.f10958d).g(intent);
        }
    }

    private synchronized void u() {
        if (!this.f10966l) {
            w(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f10956b;
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.c();
        } else if (x(i())) {
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f10956b;
        if (firebaseInstanceIdInternal != null) {
            try {
                return (String) com.google.android.gms.tasks.f.a(firebaseInstanceIdInternal.a());
            } catch (InterruptedException | ExecutionException e6) {
                throw new IOException(e6);
            }
        }
        final u0.a i6 = i();
        if (!x(i6)) {
            return i6.f11111a;
        }
        final String c7 = h0.c(this.f10955a);
        try {
            return (String) com.google.android.gms.tasks.f.a(this.f10960f.a(c7, new RequestDeduplicator.GetTokenRequest() { // from class: com.google.firebase.messaging.v
                @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
                public final com.google.android.gms.tasks.c start() {
                    return FirebaseMessaging.this.o(c7, i6);
                }
            }));
        } catch (InterruptedException | ExecutionException e7) {
            throw new IOException(e7);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Runnable runnable, long j6) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f10954q == null) {
                    f10954q = new ScheduledThreadPoolExecutor(1, new b2.b("TAG"));
                }
                f10954q.schedule(runnable, j6, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Context e() {
        return this.f10958d;
    }

    public com.google.android.gms.tasks.c h() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f10956b;
        if (firebaseInstanceIdInternal != null) {
            return firebaseInstanceIdInternal.a();
        }
        final com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        this.f10962h.execute(new Runnable() { // from class: com.google.firebase.messaging.r
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.p(dVar);
            }
        });
        return dVar.a();
    }

    u0.a i() {
        return f(this.f10958d).d(g(), h0.c(this.f10955a));
    }

    public boolean l() {
        return this.f10961g.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m() {
        return this.f10965k.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ com.google.android.gms.tasks.c n(String str, u0.a aVar, String str2) {
        f(this.f10958d).f(g(), str, str2, this.f10965k.a());
        if (aVar == null || !str2.equals(aVar.f11111a)) {
            k(str2);
        }
        return com.google.android.gms.tasks.f.e(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ com.google.android.gms.tasks.c o(final String str, final u0.a aVar) {
        return this.f10959e.d().p(new Executor() { // from class: com.google.firebase.messaging.s
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new SuccessContinuation() { // from class: com.google.firebase.messaging.t
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final com.google.android.gms.tasks.c a(Object obj) {
                return FirebaseMessaging.this.n(str, aVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void p(com.google.android.gms.tasks.d dVar) {
        try {
            dVar.c(c());
        } catch (Exception e6) {
            dVar.b(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void q() {
        if (l()) {
            v();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void r(z0 z0Var) {
        if (l()) {
            z0Var.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void s() {
        l0.b(this.f10958d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void t(boolean z6) {
        this.f10966l = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void w(long j6) {
        d(new v0(this, Math.min(Math.max(30L, j6 + j6), f10951n)), j6);
        this.f10966l = true;
    }

    boolean x(u0.a aVar) {
        if (aVar != null && !aVar.b(this.f10965k.a())) {
            return false;
        }
        return true;
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, TransportFactory transportFactory, Subscriber subscriber, h0 h0Var) {
        this(firebaseApp, firebaseInstanceIdInternal, firebaseInstallationsApi, transportFactory, subscriber, h0Var, new c0(firebaseApp, h0Var, provider, provider2, firebaseInstallationsApi), o.d(), o.a());
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, FirebaseInstallationsApi firebaseInstallationsApi, TransportFactory transportFactory, Subscriber subscriber, h0 h0Var, c0 c0Var, Executor executor, Executor executor2) {
        this.f10966l = false;
        f10953p = transportFactory;
        this.f10955a = firebaseApp;
        this.f10956b = firebaseInstanceIdInternal;
        this.f10957c = firebaseInstallationsApi;
        this.f10961g = new a(subscriber);
        Context j6 = firebaseApp.j();
        this.f10958d = j6;
        p pVar = new p();
        this.f10967m = pVar;
        this.f10965k = h0Var;
        this.f10963i = executor;
        this.f10959e = c0Var;
        this.f10960f = new RequestDeduplicator(executor);
        this.f10962h = executor2;
        Context j7 = firebaseApp.j();
        if (j7 instanceof Application) {
            ((Application) j7).registerActivityLifecycleCallbacks(pVar);
        } else {
            String valueOf = String.valueOf(j7);
            StringBuilder sb = new StringBuilder(valueOf.length() + 125);
            sb.append("Context ");
            sb.append(valueOf);
            sb.append(" was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
            Log.w("FirebaseMessaging", sb.toString());
        }
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.b(new FirebaseInstanceIdInternal.NewTokenListener() { // from class: com.google.firebase.messaging.u
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.q();
            }
        });
        com.google.android.gms.tasks.c d6 = z0.d(this, h0Var, c0Var, j6, o.e());
        this.f10964j = d6;
        d6.e(executor2, new OnSuccessListener() { // from class: com.google.firebase.messaging.q
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.this.r((z0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.x
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.s();
            }
        });
    }
}
