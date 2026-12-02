package com.google.firebase.installations;

import android.text.TextUtils;
import com.google.firebase.FirebaseApp;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.g;
import com.google.firebase.installations.internal.FidListener;
import d4.d;
import d4.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class f implements FirebaseInstallationsApi {

    /* renamed from: m, reason: collision with root package name */
    private static final Object f10920m = new Object();

    /* renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f10921n = new a();

    /* renamed from: a, reason: collision with root package name */
    private final FirebaseApp f10922a;

    /* renamed from: b, reason: collision with root package name */
    private final d4.c f10923b;

    /* renamed from: c, reason: collision with root package name */
    private final c4.c f10924c;

    /* renamed from: d, reason: collision with root package name */
    private final m f10925d;

    /* renamed from: e, reason: collision with root package name */
    private final c4.b f10926e;

    /* renamed from: f, reason: collision with root package name */
    private final l f10927f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f10928g;

    /* renamed from: h, reason: collision with root package name */
    private final ExecutorService f10929h;

    /* renamed from: i, reason: collision with root package name */
    private final ExecutorService f10930i;

    /* renamed from: j, reason: collision with root package name */
    private String f10931j;

    /* renamed from: k, reason: collision with root package name */
    private Set f10932k;

    /* renamed from: l, reason: collision with root package name */
    private final List f10933l;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ThreadFactory {

        /* renamed from: b, reason: collision with root package name */
        private final AtomicInteger f10934b = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f10934b.getAndIncrement())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10935a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f10936b;

        static {
            int[] iArr = new int[f.b.values().length];
            f10936b = iArr;
            try {
                iArr[f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10936b[f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10936b[f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f10935a = iArr2;
            try {
                iArr2[d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f10935a[d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(FirebaseApp firebaseApp, Provider provider) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f10921n), firebaseApp, new d4.c(firebaseApp.j(), provider), new c4.c(firebaseApp), m.c(), new c4.b(firebaseApp), new l());
    }

    private com.google.android.gms.tasks.c e() {
        com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        g(new i(this.f10925d, dVar));
        return dVar.a();
    }

    private com.google.android.gms.tasks.c f() {
        com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        g(new j(dVar));
        return dVar.a();
    }

    private void g(StateListener stateListener) {
        synchronized (this.f10928g) {
            this.f10933l.add(stateListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(boolean z6) {
        c4.d v6;
        c4.d p6 = p();
        try {
            if (!p6.i() && !p6.l()) {
                if (!z6 && !this.f10925d.f(p6)) {
                    return;
                }
                v6 = j(p6);
                s(v6);
                z(p6, v6);
                if (v6.k()) {
                    y(v6.d());
                }
                if (!v6.i()) {
                    w(new g(g.a.BAD_CONFIG));
                    return;
                } else if (v6.j()) {
                    w(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                    return;
                } else {
                    x(v6);
                    return;
                }
            }
            v6 = v(p6);
            s(v6);
            z(p6, v6);
            if (v6.k()) {
            }
            if (!v6.i()) {
            }
        } catch (g e6) {
            w(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i(final boolean z6) {
        c4.d q6 = q();
        if (z6) {
            q6 = q6.p();
        }
        x(q6);
        this.f10930i.execute(new Runnable() { // from class: com.google.firebase.installations.e
            @Override // java.lang.Runnable
            public final void run() {
                f.this.h(z6);
            }
        });
    }

    private c4.d j(c4.d dVar) {
        d4.f e6 = this.f10923b.e(k(), dVar.d(), r(), dVar.f());
        int i6 = b.f10936b[e6.b().ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    y(null);
                    return dVar.r();
                }
                throw new g("Firebase Installations Service is unavailable. Please try again later.", g.a.UNAVAILABLE);
            }
            return dVar.q("BAD CONFIG");
        }
        return dVar.o(e6.c(), e6.d(), this.f10925d.b());
    }

    private synchronized String m() {
        return this.f10931j;
    }

    public static f n() {
        return o(FirebaseApp.k());
    }

    public static f o(FirebaseApp firebaseApp) {
        boolean z6;
        if (firebaseApp != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.b(z6, "Null is not a valid value of FirebaseApp.");
        return (f) firebaseApp.i(FirebaseInstallationsApi.class);
    }

    /* JADX WARN: Finally extract failed */
    private c4.d p() {
        c4.d d6;
        synchronized (f10920m) {
            try {
                com.google.firebase.installations.b a7 = com.google.firebase.installations.b.a(this.f10922a.j(), "generatefid.lock");
                try {
                    d6 = this.f10924c.d();
                    if (a7 != null) {
                        a7.b();
                    }
                } catch (Throwable th) {
                    if (a7 != null) {
                        a7.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d6;
    }

    /* JADX WARN: Finally extract failed */
    private c4.d q() {
        c4.d d6;
        synchronized (f10920m) {
            try {
                com.google.firebase.installations.b a7 = com.google.firebase.installations.b.a(this.f10922a.j(), "generatefid.lock");
                try {
                    d6 = this.f10924c.d();
                    if (d6.j()) {
                        d6 = this.f10924c.b(d6.t(u(d6)));
                    }
                    if (a7 != null) {
                        a7.b();
                    }
                } catch (Throwable th) {
                    if (a7 != null) {
                        a7.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return d6;
    }

    /* JADX WARN: Finally extract failed */
    private void s(c4.d dVar) {
        synchronized (f10920m) {
            try {
                com.google.firebase.installations.b a7 = com.google.firebase.installations.b.a(this.f10922a.j(), "generatefid.lock");
                try {
                    this.f10924c.b(dVar);
                    if (a7 != null) {
                        a7.b();
                    }
                } catch (Throwable th) {
                    if (a7 != null) {
                        a7.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void t() {
        t1.e.h(l(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        t1.e.h(r(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        t1.e.h(k(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        t1.e.b(m.h(l()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        t1.e.b(m.g(k()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String u(c4.d dVar) {
        if ((!this.f10922a.l().equals("CHIME_ANDROID_SDK") && !this.f10922a.t()) || !dVar.m()) {
            return this.f10927f.a();
        }
        String f6 = this.f10926e.f();
        if (TextUtils.isEmpty(f6)) {
            return this.f10927f.a();
        }
        return f6;
    }

    private c4.d v(c4.d dVar) {
        String str;
        if (dVar.d() != null && dVar.d().length() == 11) {
            str = this.f10926e.i();
        } else {
            str = null;
        }
        d4.d d6 = this.f10923b.d(k(), dVar.d(), r(), l(), str);
        int i6 = b.f10935a[d6.e().ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                return dVar.q("BAD CONFIG");
            }
            throw new g("Firebase Installations Service is unavailable. Please try again later.", g.a.UNAVAILABLE);
        }
        return dVar.s(d6.c(), d6.d(), this.f10925d.b(), d6.b().c(), d6.b().d());
    }

    private void w(Exception exc) {
        synchronized (this.f10928g) {
            try {
                Iterator it = this.f10933l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void x(c4.d dVar) {
        synchronized (this.f10928g) {
            try {
                Iterator it = this.f10933l.iterator();
                while (it.hasNext()) {
                    if (((StateListener) it.next()).a(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void y(String str) {
        this.f10931j = str;
    }

    private synchronized void z(c4.d dVar, c4.d dVar2) {
        if (this.f10932k.size() != 0 && !dVar.d().equals(dVar2.d())) {
            Iterator it = this.f10932k.iterator();
            while (it.hasNext()) {
                ((FidListener) it.next()).a(dVar2.d());
            }
        }
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    public com.google.android.gms.tasks.c a(final boolean z6) {
        t();
        com.google.android.gms.tasks.c e6 = e();
        this.f10929h.execute(new Runnable() { // from class: com.google.firebase.installations.d
            @Override // java.lang.Runnable
            public final void run() {
                f.this.i(z6);
            }
        });
        return e6;
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    public com.google.android.gms.tasks.c getId() {
        t();
        String m6 = m();
        if (m6 != null) {
            return com.google.android.gms.tasks.f.e(m6);
        }
        com.google.android.gms.tasks.c f6 = f();
        this.f10929h.execute(new Runnable() { // from class: com.google.firebase.installations.c
            @Override // java.lang.Runnable
            public final void run() {
                f.this.i(false);
            }
        });
        return f6;
    }

    String k() {
        return this.f10922a.m().b();
    }

    String l() {
        return this.f10922a.m().c();
    }

    String r() {
        return this.f10922a.m().e();
    }

    f(ExecutorService executorService, FirebaseApp firebaseApp, d4.c cVar, c4.c cVar2, m mVar, c4.b bVar, l lVar) {
        this.f10928g = new Object();
        this.f10932k = new HashSet();
        this.f10933l = new ArrayList();
        this.f10922a = firebaseApp;
        this.f10923b = cVar;
        this.f10924c = cVar2;
        this.f10925d = mVar;
        this.f10926e = bVar;
        this.f10927f = lVar;
        this.f10929h = executorService;
        this.f10930i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f10921n);
    }
}
