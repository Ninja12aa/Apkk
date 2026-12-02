package com.google.firebase;

import a2.m;
import a2.n;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.os.l;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.k;
import com.google.firebase.components.t;
import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Provider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import k3.i;
import r1.u;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class FirebaseApp {

    /* renamed from: k, reason: collision with root package name */
    private static final Object f10248k = new Object();

    /* renamed from: l, reason: collision with root package name */
    private static final Executor f10249l = new c();

    /* renamed from: m, reason: collision with root package name */
    static final Map f10250m = new k.a();

    /* renamed from: a, reason: collision with root package name */
    private final Context f10251a;

    /* renamed from: b, reason: collision with root package name */
    private final String f10252b;

    /* renamed from: c, reason: collision with root package name */
    private final i f10253c;

    /* renamed from: d, reason: collision with root package name */
    private final k f10254d;

    /* renamed from: g, reason: collision with root package name */
    private final t f10257g;

    /* renamed from: h, reason: collision with root package name */
    private final Provider f10258h;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f10255e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f10256f = new AtomicBoolean();

    /* renamed from: i, reason: collision with root package name */
    private final List f10259i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final List f10260j = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @KeepForSdk
    /* loaded from: classes.dex */
    public interface BackgroundStateChangeListener {
        void a(boolean z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b implements BackgroundDetector.BackgroundStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        private static AtomicReference f10261a = new AtomicReference();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (m.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f10261a.get() == null) {
                    b bVar = new b();
                    if (u.a(f10261a, null, bVar)) {
                        BackgroundDetector.c(application);
                        BackgroundDetector.b().a(bVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
        public void a(boolean z6) {
            synchronized (FirebaseApp.f10248k) {
                try {
                    ArrayList arrayList = new ArrayList(FirebaseApp.f10250m.values());
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        FirebaseApp firebaseApp = (FirebaseApp) obj;
                        if (firebaseApp.f10255e.get()) {
                            firebaseApp.v(z6);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class c implements Executor {

        /* renamed from: b, reason: collision with root package name */
        private static final Handler f10262b = new Handler(Looper.getMainLooper());

        private c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f10262b.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d extends BroadcastReceiver {

        /* renamed from: b, reason: collision with root package name */
        private static AtomicReference f10263b = new AtomicReference();

        /* renamed from: a, reason: collision with root package name */
        private final Context f10264a;

        public d(Context context) {
            this.f10264a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f10263b.get() == null) {
                d dVar = new d(context);
                if (u.a(f10263b, null, dVar)) {
                    context.registerReceiver(dVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f10264a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (FirebaseApp.f10248k) {
                try {
                    Iterator it = FirebaseApp.f10250m.values().iterator();
                    while (it.hasNext()) {
                        ((FirebaseApp) it.next()).o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected FirebaseApp(final Context context, String str, i iVar) {
        this.f10251a = (Context) e.m(context);
        this.f10252b = e.g(str);
        this.f10253c = (i) e.m(iVar);
        i4.c.b("Firebase");
        i4.c.b("ComponentDiscovery");
        List b7 = ComponentDiscovery.c(context, ComponentDiscoveryService.class).b();
        i4.c.a();
        i4.c.b("Runtime");
        k e6 = k.i(f10249l).d(b7).c(new FirebaseCommonRegistrar()).b(com.google.firebase.components.d.o(context, Context.class, new Class[0])).b(com.google.firebase.components.d.o(this, FirebaseApp.class, new Class[0])).b(com.google.firebase.components.d.o(iVar, i.class, new Class[0])).f(new i4.b()).e();
        this.f10254d = e6;
        i4.c.a();
        this.f10257g = new t(new Provider() { // from class: k3.b
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return FirebaseApp.b(FirebaseApp.this, context);
            }
        });
        this.f10258h = e6.b(com.google.firebase.heartbeatinfo.a.class);
        g(new BackgroundStateChangeListener() { // from class: k3.c
            @Override // com.google.firebase.FirebaseApp.BackgroundStateChangeListener
            public final void a(boolean z6) {
                FirebaseApp.a(FirebaseApp.this, z6);
            }
        });
        i4.c.a();
    }

    public static /* synthetic */ void a(FirebaseApp firebaseApp, boolean z6) {
        if (!z6) {
            ((com.google.firebase.heartbeatinfo.a) firebaseApp.f10258h.get()).i();
        } else {
            firebaseApp.getClass();
        }
    }

    public static /* synthetic */ f4.a b(FirebaseApp firebaseApp, Context context) {
        return new f4.a(context, firebaseApp.n(), (Publisher) firebaseApp.f10254d.a(Publisher.class));
    }

    private void h() {
        e.r(!this.f10256f.get(), "FirebaseApp was deleted");
    }

    public static FirebaseApp k() {
        FirebaseApp firebaseApp;
        synchronized (f10248k) {
            try {
                firebaseApp = (FirebaseApp) f10250m.get("[DEFAULT]");
                if (firebaseApp == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + n.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return firebaseApp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!l.a(this.f10251a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            d.b(this.f10251a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.f10254d.l(t());
        ((com.google.firebase.heartbeatinfo.a) this.f10258h.get()).i();
    }

    public static FirebaseApp p(Context context) {
        synchronized (f10248k) {
            try {
                if (f10250m.containsKey("[DEFAULT]")) {
                    return k();
                }
                i a7 = i.a(context);
                if (a7 == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return q(context, a7);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static FirebaseApp q(Context context, i iVar) {
        return r(context, iVar, "[DEFAULT]");
    }

    public static FirebaseApp r(Context context, i iVar, String str) {
        FirebaseApp firebaseApp;
        b.c(context);
        String u6 = u(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f10248k) {
            Map map = f10250m;
            e.r(!map.containsKey(u6), "FirebaseApp name " + u6 + " already exists!");
            e.n(context, "Application context cannot be null.");
            firebaseApp = new FirebaseApp(context, u6, iVar);
            map.put(u6, firebaseApp);
        }
        firebaseApp.o();
        return firebaseApp;
    }

    private static String u(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(boolean z6) {
        Iterator it = this.f10259i.iterator();
        while (it.hasNext()) {
            ((BackgroundStateChangeListener) it.next()).a(z6);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseApp)) {
            return false;
        }
        return this.f10252b.equals(((FirebaseApp) obj).l());
    }

    public void g(BackgroundStateChangeListener backgroundStateChangeListener) {
        h();
        if (this.f10255e.get() && BackgroundDetector.b().d()) {
            backgroundStateChangeListener.a(true);
        }
        this.f10259i.add(backgroundStateChangeListener);
    }

    public int hashCode() {
        return this.f10252b.hashCode();
    }

    public Object i(Class cls) {
        h();
        return this.f10254d.a(cls);
    }

    public Context j() {
        h();
        return this.f10251a;
    }

    public String l() {
        h();
        return this.f10252b;
    }

    public i m() {
        h();
        return this.f10253c;
    }

    public String n() {
        return a2.c.c(l().getBytes(Charset.defaultCharset())) + "+" + a2.c.c(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return ((f4.a) this.f10257g.get()).b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return t1.d.c(this).a("name", this.f10252b).a("options", this.f10253c).toString();
    }
}
