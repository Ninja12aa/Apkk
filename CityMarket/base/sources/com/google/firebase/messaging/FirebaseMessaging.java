package com.google.firebase.messaging;

import W5.C1246k;
import W5.InterfaceC1238c;
import W5.InterfaceC1245j;
import android.annotation.SuppressLint;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p211n5.C3117e;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static E f22232n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f22234p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p183l7.f f22235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final M7.a f22236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f22237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f22238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2476o f22239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final A f22240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f22241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f22242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f22243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f22244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final O7.e f22245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f22246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f22231m = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static N7.b<U4.j> f22233o = new com.google.firebase.concurrent.l(1);

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K7.d f22247a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f22248b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Boolean f22249c;

        public a(K7.d dVar) {
            this.f22247a = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [com.google.firebase.messaging.m] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final synchronized boolean a() {
            try {
                synchronized (this) {
                    try {
                        if (!this.f22248b) {
                            Boolean boolB = b();
                            this.f22249c = boolB;
                            if (boolB == null) {
                                this.f22247a.b(new K7.b() { // from class: com.google.firebase.messaging.m
                                    @Override // K7.b
                                    public final void a(K7.a aVar) {
                                        FirebaseMessaging.a aVar2 = this.f22347a;
                                        if (aVar2.a()) {
                                            E e10 = FirebaseMessaging.f22232n;
                                            FirebaseMessaging firebaseMessaging = FirebaseMessaging.this;
                                            if (firebaseMessaging.j(firebaseMessaging.e())) {
                                                synchronized (firebaseMessaging) {
                                                    if (!firebaseMessaging.f22246l) {
                                                        firebaseMessaging.i(0L);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                });
                            }
                            this.f22248b = true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f22235a.k();
            } catch (Throwable th2) {
                throw th2;
            }
            Boolean bool = this.f22249c;
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f22235a.k();
        }

        public final Boolean b() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            p183l7.f fVar = FirebaseMessaging.this.f22235a;
            fVar.a();
            Context context = fVar.f33069a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.google.firebase.messaging.k] */
    public FirebaseMessaging(final p183l7.f fVar, M7.a aVar, N7.b<U4.j> bVar, K7.d dVar, final s sVar, p pVar, final O7.e eVar, Executor executor, Executor executor2, Executor executor3) {
        this.f22246l = false;
        f22233o = bVar;
        this.f22235a = fVar;
        this.f22236b = aVar;
        this.f22241g = new a(dVar);
        fVar.a();
        final Context context = fVar.f33069a;
        this.f22237c = context;
        C2471j c2471j = new C2471j();
        this.f22244j = sVar;
        this.f22238d = pVar;
        this.f22245k = eVar;
        C2476o c2476o = new C2476o(context, fVar, eVar, pVar, sVar);
        this.f22239e = c2476o;
        this.f22240f = new A(executor);
        this.f22242h = executor2;
        this.f22243i = executor3;
        fVar.a();
        Context context2 = fVar.f33069a;
        if (context2 instanceof Application) {
            ((Application) context2).registerActivityLifecycleCallbacks(c2471j);
        } else {
            Log.w("FirebaseMessaging", "Context " + context2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null && !c2476o.b()) {
            aVar.b();
        }
        if (c2476o.b()) {
            eVar.b(new P7.a() { // from class: com.google.firebase.messaging.k
                @Override // P7.a
                public final void a() {
                    E e10 = FirebaseMessaging.f22232n;
                    FirebaseMessaging firebaseMessaging = this.f22342a;
                    if (firebaseMessaging.e() == null) {
                        return;
                    }
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "FID Change detected! Triggering re-sync");
                    }
                    synchronized (firebaseMessaging) {
                        if (!firebaseMessaging.f22246l) {
                            firebaseMessaging.i(0L);
                        }
                    }
                }
            });
        }
        executor2.execute(new F.E(this, 23));
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new p386y5.b("Firebase-Messaging-Topics-Io"));
        int i10 = K.f22269i;
        W5.m.c(scheduledThreadPoolExecutor, new Callable() { // from class: com.google.firebase.messaging.J
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i11 = K.f22269i;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = scheduledThreadPoolExecutor;
                Context context3 = context;
                return new K(sVar, I.a(context3, scheduledThreadPoolExecutor2), new H(fVar, this, eVar), context3, scheduledThreadPoolExecutor2);
            }
        }).f(executor2, new I9.a(this, 10));
        executor2.execute(new C6.h(this, 19));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FirebaseMessaging(p183l7.f fVar, M7.a aVar, N7.b<W7.g> bVar, N7.b<HeartBeatInfo> bVar2, O7.e eVar, N7.b<U4.j> bVar3, K7.d dVar) {
        this(fVar, aVar, bVar, bVar2, eVar, bVar3, dVar, new s(fVar.f33069a));
        fVar.a();
    }

    public FirebaseMessaging(p183l7.f fVar, M7.a aVar, N7.b<W7.g> bVar, N7.b<HeartBeatInfo> bVar2, O7.e eVar, N7.b<U4.j> bVar3, K7.d dVar, s sVar) {
        this(fVar, aVar, bVar3, dVar, sVar, new p(fVar, sVar, bVar, bVar2, eVar), eVar, Executors.newSingleThreadExecutor(new p386y5.b("Firebase-Messaging-Task")), new ScheduledThreadPoolExecutor(1, new p386y5.b("Firebase-Messaging-Init")), new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new p386y5.b("Firebase-Messaging-File-Io")));
    }

    @SuppressLint({"ThreadPoolCreation"})
    public static void b(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f22234p == null) {
                    f22234p = new ScheduledThreadPoolExecutor(1, new p386y5.b("TAG"));
                }
                f22234p.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public static synchronized E c(Context context) {
        try {
            if (f22232n == null) {
                f22232n = new E(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f22232n;
    }

    @NonNull
    @Keep
    @Deprecated
    public static synchronized FirebaseMessaging getInstance(@NonNull p183l7.f fVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) fVar.c(FirebaseMessaging.class);
        C3247p.i(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String a(final boolean z10) {
        Task taskH;
        final E.a aVarE = e();
        if (!j(aVarE)) {
            if (z10) {
                g(aVarE.f22222a);
            }
            return aVarE.f22222a;
        }
        final String strB = s.b(this.f22235a);
        A a10 = this.f22240f;
        synchronized (a10) {
            taskH = (Task) a10.f22209b.get(strB);
            if (taskH == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + strB);
                }
                C2476o c2476o = this.f22239e;
                taskH = c2476o.c().h(Executors.newSingleThreadExecutor(new p386y5.b("Firebase-Messaging-Task")), new I9.a(c2476o, 11)).m(this.f22243i, new InterfaceC1245j() { // from class: com.google.firebase.messaging.l
                    @Override // W5.InterfaceC1245j
                    public final Task then(Object obj) {
                        FirebaseMessaging firebaseMessaging = this.f22343a;
                        String str = strB;
                        boolean z11 = z10;
                        E.a aVar = aVarE;
                        String str2 = (String) obj;
                        E eC = FirebaseMessaging.c(firebaseMessaging.f22237c);
                        p183l7.f fVar = firebaseMessaging.f22235a;
                        String strG = "[DEFAULT]".equals(fVar.getName()) ? "" : fVar.g();
                        String strA = firebaseMessaging.f22244j.a();
                        synchronized (eC) {
                            String strA2 = E.a.a(System.currentTimeMillis(), str2, strA);
                            if (strA2 != null) {
                                SharedPreferences.Editor editorEdit = eC.f22220a.edit();
                                editorEdit.putString(strG + "|T|" + str + "|*", strA2);
                                editorEdit.commit();
                            }
                        }
                        if (firebaseMessaging.f22239e.b() || z11 || aVar == null || !str2.equals(aVar.f22222a)) {
                            firebaseMessaging.g(str2);
                        }
                        return W5.m.e(str2);
                    }
                }).h(a10.f22208a, new D.e(9, a10, strB));
                a10.f22209b.put(strB, taskH);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + strB);
            }
        }
        try {
            return (String) W5.m.a(taskH);
        } catch (InterruptedException | ExecutionException e10) {
            throw new IOException("FCM Registration failed!", e10);
        }
    }

    @NonNull
    @Deprecated
    public final Task<String> d() {
        if (this.f22239e.b()) {
            return W5.m.d(new IllegalStateException("API disabled. Please use {@link #register()} instead or enable this API by removing {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} from your app's manifest."));
        }
        M7.a aVar = this.f22236b;
        if (aVar != null) {
            return aVar.a();
        }
        C1246k c1246k = new C1246k();
        this.f22242h.execute(new com.google.firebase.crashlytics.internal.common.A(1, this, c1246k));
        return c1246k.f8920a;
    }

    public final E.a e() {
        E.a aVarB;
        E eC = c(this.f22237c);
        p183l7.f fVar = this.f22235a;
        String strG = "[DEFAULT]".equals(fVar.getName()) ? "" : fVar.g();
        String strB = s.b(this.f22235a);
        synchronized (eC) {
            aVarB = E.a.b(eC.f22220a.getString(strG + "|T|" + strB + "|*", null));
        }
        return aVarB;
    }

    public final void f() {
        Task taskD;
        int i10;
        C3117e c3117e = this.f22238d.f22357c;
        if (c3117e.f33632c.b() >= 241100000) {
            p211n5.G gA = p211n5.G.a(c3117e.f33631b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (gA) {
                i10 = gA.f33609d;
                gA.f33609d = i10 + 1;
            }
            taskD = gA.b(new p211n5.F(i10, 5, bundle)).g(C3117e.f33628j, new InterfaceC1238c() { // from class: n5.i
                @Override // W5.InterfaceC1238c
                public final /* synthetic */ Object then(Task task) {
                    Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
                    if (intent != null) {
                        return new C3113a(intent);
                    }
                    return null;
                }
            });
        } else {
            taskD = W5.m.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        taskD.f(this.f22242h, new B.r(this, 16));
    }

    public final void g(String str) {
        p183l7.f fVar = this.f22235a;
        if ("[DEFAULT]".equals(fVar.getName())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + fVar.getName());
            }
            boolean zB = this.f22239e.b();
            Intent intent = new Intent();
            intent.putExtra("token", str);
            if (zB) {
                intent.setAction("com.google.firebase.messaging.FCM_REGISTERED");
            } else {
                intent.setAction("com.google.firebase.messaging.NEW_TOKEN");
            }
            new C2470i(this.f22237c).b(intent);
        }
    }

    public final boolean h() {
        Context context = this.f22237c;
        v.a(context);
        if (!(Build.VERSION.SDK_INT >= 29)) {
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
            return false;
        }
        if (!(Binder.getCallingUid() == context.getApplicationInfo().uid)) {
            Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
            return false;
        }
        if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            return false;
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "GMS core is set for proxying");
        }
        if (this.f22235a.c(p213n7.a.class) != null) {
            return true;
        }
        return r.a() && f22233o != null;
    }

    public final synchronized void i(long j10) {
        b(new F(this, Math.min(Math.max(30L, 2 * j10), f22231m)), j10);
        this.f22246l = true;
    }

    public final boolean j(E.a aVar) {
        String str;
        if (aVar == null) {
            return true;
        }
        String strA = this.f22244j.a();
        if (System.currentTimeMillis() > aVar.f22224c + E.a.f22221d || !strA.equals(aVar.f22223b)) {
            return true;
        }
        boolean zB = this.f22239e.b();
        String str2 = aVar.f22222a;
        if (!zB) {
            return str2.length() <= 22;
        }
        try {
            str = (String) W5.m.a(this.f22245k.getId());
        } catch (InterruptedException | ExecutionException unused) {
            str = null;
        }
        return !str2.equalsIgnoreCase(str);
    }

    @NonNull
    public Task<Void> register() {
        if (!this.f22239e.b()) {
            return W5.m.d(new IllegalStateException("API disabled. Please enable it by adding {@code <meta-data android:name=\"firebase_messaging_installation_id_enabled\" android:value=\"true\" />} to your app's manifest."));
        }
        C1246k c1246k = new C1246k();
        this.f22242h.execute(new RunnableC2457z(1, this, c1246k));
        return c1246k.f8920a;
    }
}
