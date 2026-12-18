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
import com.google.firebase.messaging.v0;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class FirebaseMessaging {

    /* renamed from: n, reason: collision with root package name */
    private static final long f10951n = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: o, reason: collision with root package name */
    private static v0 f10952o;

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
    private final d0 f10959e;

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
    private final i0 f10965k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10966l;

    /* renamed from: m, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f10967m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
                    EventHandler eventHandler = new EventHandler() { // from class: com.google.firebase.messaging.z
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
                FirebaseMessaging.this.x();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, TransportFactory transportFactory, Subscriber subscriber) {
        this(firebaseApp, firebaseInstanceIdInternal, provider, provider2, firebaseInstallationsApi, transportFactory, subscriber, new i0(firebaseApp.j()));
    }

    public static synchronized FirebaseMessaging f() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = getInstance(FirebaseApp.k());
        }
        return firebaseMessaging;
    }

    private static synchronized v0 g(Context context) {
        v0 v0Var;
        synchronized (FirebaseMessaging.class) {
            try {
                if (f10952o == null) {
                    f10952o = new v0(context);
                }
                v0Var = f10952o;
            } catch (Throwable th) {
                throw th;
            }
        }
        return v0Var;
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

    private String h() {
        if ("[DEFAULT]".equals(this.f10955a.l())) {
            return "";
        }
        return this.f10955a.n();
    }

    public static TransportFactory k() {
        return f10953p;
    }

    private void l(String str) {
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

    private synchronized void w() {
        if (!this.f10966l) {
            z(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f10956b;
        if (firebaseInstanceIdInternal != null) {
            firebaseInstanceIdInternal.c();
        } else if (A(j())) {
            w();
        }
    }

    boolean A(v0.a aVar) {
        if (aVar != null && !aVar.b(this.f10965k.a())) {
            return false;
        }
        return true;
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
        final v0.a j6 = j();
        if (!A(j6)) {
            return j6.f11122a;
        }
        final String c7 = i0.c(this.f10955a);
        try {
            return (String) com.google.android.gms.tasks.f.a(this.f10960f.a(c7, new RequestDeduplicator.GetTokenRequest() { // from class: com.google.firebase.messaging.w
                @Override // com.google.firebase.messaging.RequestDeduplicator.GetTokenRequest
                public final com.google.android.gms.tasks.c start() {
                    return FirebaseMessaging.this.p(c7, j6);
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

    public com.google.android.gms.tasks.c i() {
        FirebaseInstanceIdInternal firebaseInstanceIdInternal = this.f10956b;
        if (firebaseInstanceIdInternal != null) {
            return firebaseInstanceIdInternal.a();
        }
        final com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        this.f10962h.execute(new Runnable() { // from class: com.google.firebase.messaging.r
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.q(dVar);
            }
        });
        return dVar.a();
    }

    v0.a j() {
        return g(this.f10958d).d(h(), i0.c(this.f10955a));
    }

    public boolean m() {
        return this.f10961g.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n() {
        return this.f10965k.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ com.google.android.gms.tasks.c o(String str, v0.a aVar, String str2) {
        g(this.f10958d).f(h(), str, str2, this.f10965k.a());
        if (aVar == null || !str2.equals(aVar.f11122a)) {
            l(str2);
        }
        return com.google.android.gms.tasks.f.e(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ com.google.android.gms.tasks.c p(final String str, final v0.a aVar) {
        return this.f10959e.d().p(new Executor() { // from class: com.google.firebase.messaging.s
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        }, new SuccessContinuation() { // from class: com.google.firebase.messaging.t
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final com.google.android.gms.tasks.c a(Object obj) {
                return FirebaseMessaging.this.o(str, aVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void q(com.google.android.gms.tasks.d dVar) {
        try {
            dVar.c(c());
        } catch (Exception e6) {
            dVar.b(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void r() {
        if (m()) {
            x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void s(a1 a1Var) {
        if (m()) {
            a1Var.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ void t() {
        m0.b(this.f10958d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void v(boolean z6) {
        this.f10966l = z6;
    }

    public com.google.android.gms.tasks.c y(final String str) {
        return this.f10964j.o(new SuccessContinuation() { // from class: com.google.firebase.messaging.u
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final com.google.android.gms.tasks.c a(Object obj) {
                com.google.android.gms.tasks.c q6;
                q6 = ((a1) obj).q(str);
                return q6;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void z(long j6) {
        d(new w0(this, Math.min(Math.max(30L, j6 + j6), f10951n)), j6);
        this.f10966l = true;
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, Provider provider, Provider provider2, FirebaseInstallationsApi firebaseInstallationsApi, TransportFactory transportFactory, Subscriber subscriber, i0 i0Var) {
        this(firebaseApp, firebaseInstanceIdInternal, firebaseInstallationsApi, transportFactory, subscriber, i0Var, new d0(firebaseApp, i0Var, provider, provider2, firebaseInstallationsApi), o.d(), o.a());
    }

    FirebaseMessaging(FirebaseApp firebaseApp, FirebaseInstanceIdInternal firebaseInstanceIdInternal, FirebaseInstallationsApi firebaseInstallationsApi, TransportFactory transportFactory, Subscriber subscriber, i0 i0Var, d0 d0Var, Executor executor, Executor executor2) {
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
        this.f10965k = i0Var;
        this.f10963i = executor;
        this.f10959e = d0Var;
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
            firebaseInstanceIdInternal.b(new FirebaseInstanceIdInternal.NewTokenListener() { // from class: com.google.firebase.messaging.v
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.x
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.r();
            }
        });
        com.google.android.gms.tasks.c e6 = a1.e(this, i0Var, d0Var, j6, o.e());
        this.f10964j = e6;
        e6.e(executor2, new OnSuccessListener() { // from class: com.google.firebase.messaging.q
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.this.s((a1) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.y
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.this.t();
            }
        });
    }
}
