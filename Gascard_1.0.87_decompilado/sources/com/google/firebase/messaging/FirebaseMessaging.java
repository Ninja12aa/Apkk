package com.google.firebase.messaging;

import A.h;
import E3.c;
import H.C0079i;
import H.Z;
import H3.a;
import O2.AbstractC0291n6;
import O2.AbstractC0329r5;
import O2.AbstractC0339s5;
import O3.A;
import O3.C;
import O3.C0421i;
import O3.C0422j;
import O3.C0423k;
import O3.C0425m;
import O3.G;
import O3.p;
import O3.s;
import O3.u;
import O3.w;
import O3.z;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import b3.i;
import b3.o;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import l3.q;
import r2.C1635b;
import r2.d;
import r2.m;
import t3.f;
import u3.InterfaceC1813a;
import v2.v;
import w3.k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FirebaseMessaging {

    /* renamed from: l, reason: collision with root package name */
    public static A f7086l;

    /* renamed from: n, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f7088n;

    /* renamed from: a, reason: collision with root package name */
    public final f f7089a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f7090b;

    /* renamed from: c, reason: collision with root package name */
    public final q f7091c;

    /* renamed from: d, reason: collision with root package name */
    public final C0421i f7092d;

    /* renamed from: e, reason: collision with root package name */
    public final O3.q f7093e;

    /* renamed from: f, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f7094f;

    /* renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f7095g;

    /* renamed from: h, reason: collision with root package name */
    public final o f7096h;

    /* renamed from: i, reason: collision with root package name */
    public final s f7097i;
    public boolean j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f7085k = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: m, reason: collision with root package name */
    public static a f7087m = new C0423k(0);

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, O3.s] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, l3.q] */
    public FirebaseMessaging(f fVar, a aVar, a aVar2, I3.f fVar2, a aVar3, c cVar) {
        fVar.a();
        Context context = fVar.f13051a;
        final ?? obj = new Object();
        final int i6 = 0;
        obj.f3258b = 0;
        obj.f3259c = context;
        fVar.a();
        C1635b c1635b = new C1635b(fVar.f13051a);
        final ?? obj2 = new Object();
        obj2.f11524H = fVar;
        obj2.f11525L = obj;
        obj2.f11526M = c1635b;
        obj2.f11527Q = aVar;
        obj2.f11528X = aVar2;
        obj2.f11529Y = fVar2;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new D2.a("Firebase-Messaging-Task"));
        final int i7 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new D2.a("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new D2.a("Firebase-Messaging-File-Io"));
        this.j = false;
        f7087m = aVar3;
        this.f7089a = fVar;
        this.f7093e = new O3.q(this, cVar);
        fVar.a();
        final Context context2 = fVar.f13051a;
        this.f7090b = context2;
        C0422j c0422j = new C0422j();
        this.f7097i = obj;
        this.f7091c = obj2;
        this.f7092d = new C0421i(newSingleThreadExecutor);
        this.f7094f = scheduledThreadPoolExecutor;
        this.f7095g = threadPoolExecutor;
        fVar.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(c0422j);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: O3.l

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f3240L;

            {
                this.f3240L = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f3240L;
                        if (firebaseMessaging.f7093e.e()) {
                            firebaseMessaging.k();
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.f3240L;
                        Context context3 = firebaseMessaging2.f7090b;
                        u.c(context3);
                        AbstractC0339s5.b(context3, firebaseMessaging2.f7091c, firebaseMessaging2.j());
                        if (firebaseMessaging2.j()) {
                            firebaseMessaging2.g();
                            return;
                        }
                        return;
                }
            }
        });
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new D2.a("Firebase-Messaging-Topics-Io"));
        int i8 = G.j;
        o c6 = AbstractC0291n6.c(scheduledThreadPoolExecutor2, new Callable() { // from class: O3.F
            /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, O3.E] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                E e5;
                Context context3 = context2;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor3 = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                s sVar = obj;
                l3.q qVar = obj2;
                synchronized (E.class) {
                    try {
                        WeakReference weakReference = E.f3165b;
                        if (weakReference != null) {
                            e5 = (E) weakReference.get();
                        } else {
                            e5 = null;
                        }
                        if (e5 == null) {
                            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                            ?? obj3 = new Object();
                            synchronized (obj3) {
                                obj3.f3166a = C0079i.e(sharedPreferences, scheduledThreadPoolExecutor3);
                            }
                            E.f3165b = new WeakReference(obj3);
                            e5 = obj3;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new G(firebaseMessaging, sVar, e5, qVar, context3, scheduledThreadPoolExecutor3);
            }
        });
        this.f7096h = c6;
        c6.b(scheduledThreadPoolExecutor, new C0425m(this, i6));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: O3.l

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ FirebaseMessaging f3240L;

            {
                this.f3240L = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i7) {
                    case 0:
                        FirebaseMessaging firebaseMessaging = this.f3240L;
                        if (firebaseMessaging.f7093e.e()) {
                            firebaseMessaging.k();
                            return;
                        }
                        return;
                    default:
                        FirebaseMessaging firebaseMessaging2 = this.f3240L;
                        Context context3 = firebaseMessaging2.f7090b;
                        u.c(context3);
                        AbstractC0339s5.b(context3, firebaseMessaging2.f7091c, firebaseMessaging2.j());
                        if (firebaseMessaging2.j()) {
                            firebaseMessaging2.g();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f7088n == null) {
                    f7088n = new ScheduledThreadPoolExecutor(1, new D2.a("TAG"));
                }
                f7088n.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized FirebaseMessaging c() {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = getInstance(f.d());
        }
        return firebaseMessaging;
    }

    public static synchronized A d(Context context) {
        A a6;
        synchronized (FirebaseMessaging.class) {
            try {
                if (f7086l == null) {
                    f7086l = new A(context);
                }
                a6 = f7086l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return a6;
    }

    public static synchronized FirebaseMessaging getInstance(f fVar) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            fVar.a();
            firebaseMessaging = (FirebaseMessaging) fVar.f13054d.a(FirebaseMessaging.class);
            v.h("Firebase Messaging component is not present", firebaseMessaging);
        }
        return firebaseMessaging;
    }

    public final String a() {
        i iVar;
        z f2 = f();
        if (!m(f2)) {
            return f2.f3289a;
        }
        String b6 = s.b(this.f7089a);
        C0421i c0421i = this.f7092d;
        synchronized (c0421i) {
            iVar = (i) ((Y.f) c0421i.f3236b).get(b6);
            if (iVar != null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Joining ongoing request for: " + b6);
                }
            } else {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b6);
                }
                q qVar = this.f7091c;
                iVar = qVar.k(qVar.s(s.b((f) qVar.f11524H), "*", new Bundle())).n(this.f7095g, new Z(this, b6, f2, 1)).l((Executor) c0421i.f3235a, new h(c0421i, 7, b6));
                ((Y.f) c0421i.f3236b).put(b6, iVar);
            }
        }
        try {
            return (String) AbstractC0291n6.a(iVar);
        } catch (InterruptedException | ExecutionException e5) {
            throw new IOException(e5);
        }
    }

    public final String e() {
        f fVar = this.f7089a;
        fVar.a();
        if ("[DEFAULT]".equals(fVar.f13052b)) {
            return "";
        }
        return fVar.f();
    }

    public final z f() {
        z b6;
        A d6 = d(this.f7090b);
        String e5 = e();
        String b7 = s.b(this.f7089a);
        synchronized (d6) {
            b6 = z.b(d6.f3153a.getString(A.a(e5, b7), null));
        }
        return b6;
    }

    public final void g() {
        o d6;
        int i6;
        C1635b c1635b = (C1635b) this.f7091c.f11526M;
        if (c1635b.f12495c.n() >= 241100000) {
            r2.o b6 = r2.o.b(c1635b.f12494b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (b6) {
                i6 = b6.f12531a;
                b6.f12531a = i6 + 1;
            }
            d6 = b6.c(new m(i6, 5, bundle, 1)).k(r2.h.f12508M, d.f12502M);
        } else {
            d6 = AbstractC0291n6.d(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        d6.b(this.f7094f, new C0425m(this, 1));
    }

    public final void h(w wVar) {
        Bundle bundle = wVar.f3280H;
        if (!TextUtils.isEmpty(bundle.getString("google.to"))) {
            Intent intent = new Intent("com.google.android.gcm.intent.SEND");
            Intent intent2 = new Intent();
            intent2.setPackage("com.google.example.invalidpackage");
            Context context = this.f7090b;
            intent.putExtra("app", PendingIntent.getBroadcast(context, 0, intent2, 67108864));
            intent.setPackage("com.google.android.gms");
            intent.putExtras(bundle);
            context.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
            return;
        }
        throw new IllegalArgumentException("Missing 'to'");
    }

    public final void i(boolean z3) {
        O3.q qVar = this.f7093e;
        synchronized (qVar) {
            try {
                qVar.d();
                p pVar = (p) qVar.f3251c;
                if (pVar != null) {
                    ((k) ((c) qVar.f3250b)).c(pVar);
                    qVar.f3251c = null;
                }
                f fVar = ((FirebaseMessaging) qVar.f3253e).f7089a;
                fVar.a();
                SharedPreferences.Editor edit = fVar.f13051a.getSharedPreferences("com.google.firebase.messaging", 0).edit();
                edit.putBoolean("auto_init", z3);
                edit.apply();
                if (z3) {
                    ((FirebaseMessaging) qVar.f3253e).k();
                }
                qVar.f3252d = Boolean.valueOf(z3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean j() {
        Context context = this.f7090b;
        u.c(context);
        if (u.d(context)) {
            f fVar = this.f7089a;
            fVar.a();
            if (fVar.f13054d.a(InterfaceC1813a.class) == null) {
                if (AbstractC0329r5.a() && f7087m != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void k() {
        if (m(f())) {
            synchronized (this) {
                if (!this.j) {
                    l(0L);
                }
            }
        }
    }

    public final synchronized void l(long j) {
        b(new C(this, Math.min(Math.max(30L, 2 * j), f7085k)), j);
        this.j = true;
    }

    public final boolean m(z zVar) {
        if (zVar != null) {
            String a6 = this.f7097i.a();
            if (System.currentTimeMillis() <= zVar.f3291c + z.f3288d && a6.equals(zVar.f3290b)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
