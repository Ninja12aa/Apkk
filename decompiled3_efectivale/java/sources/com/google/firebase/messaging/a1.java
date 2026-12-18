package com.google.firebase.messaging;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class a1 {

    /* renamed from: i, reason: collision with root package name */
    private static final long f11007i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: a, reason: collision with root package name */
    private final Context f11008a;

    /* renamed from: b, reason: collision with root package name */
    private final i0 f11009b;

    /* renamed from: c, reason: collision with root package name */
    private final d0 f11010c;

    /* renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f11011d;

    /* renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f11013f;

    /* renamed from: h, reason: collision with root package name */
    private final y0 f11015h;

    /* renamed from: e, reason: collision with root package name */
    private final Map f11012e = new k.a();

    /* renamed from: g, reason: collision with root package name */
    private boolean f11014g = false;

    private a1(FirebaseMessaging firebaseMessaging, i0 i0Var, y0 y0Var, d0 d0Var, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f11011d = firebaseMessaging;
        this.f11009b = i0Var;
        this.f11015h = y0Var;
        this.f11010c = d0Var;
        this.f11008a = context;
        this.f11013f = scheduledExecutorService;
    }

    private void a(x0 x0Var, com.google.android.gms.tasks.d dVar) {
        ArrayDeque arrayDeque;
        synchronized (this.f11012e) {
            try {
                String e6 = x0Var.e();
                if (this.f11012e.containsKey(e6)) {
                    arrayDeque = (ArrayDeque) this.f11012e.get(e6);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f11012e.put(e6, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void b(com.google.android.gms.tasks.c cVar) {
        try {
            com.google.android.gms.tasks.f.b(cVar, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException | TimeoutException e6) {
            throw new IOException("SERVICE_NOT_AVAILABLE", e6);
        } catch (ExecutionException e7) {
            Throwable cause = e7.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e7);
            }
            throw ((IOException) cause);
        }
    }

    private void c(String str) {
        b(this.f11010c.j(this.f11011d.c(), str));
    }

    private void d(String str) {
        b(this.f11010c.k(this.f11011d.c(), str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.google.android.gms.tasks.c e(final FirebaseMessaging firebaseMessaging, final i0 i0Var, final d0 d0Var, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return com.google.android.gms.tasks.f.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.z0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return a1.i(context, scheduledExecutorService, firebaseMessaging, i0Var, d0Var);
            }
        });
    }

    static boolean g() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        if (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ a1 i(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, i0 i0Var, d0 d0Var) {
        return new a1(firebaseMessaging, i0Var, y0.b(context, scheduledExecutorService), d0Var, context, scheduledExecutorService);
    }

    private void j(x0 x0Var) {
        synchronized (this.f11012e) {
            try {
                String e6 = x0Var.e();
                if (!this.f11012e.containsKey(e6)) {
                    return;
                }
                ArrayDeque arrayDeque = (ArrayDeque) this.f11012e.get(e6);
                com.google.android.gms.tasks.d dVar = (com.google.android.gms.tasks.d) arrayDeque.poll();
                if (dVar != null) {
                    dVar.c(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.f11012e.remove(e6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o() {
        if (!h()) {
            s(0L);
        }
    }

    boolean f() {
        if (this.f11015h.c() != null) {
            return true;
        }
        return false;
    }

    synchronized boolean h() {
        return this.f11014g;
    }

    boolean k(x0 x0Var) {
        try {
            String b7 = x0Var.b();
            int hashCode = b7.hashCode();
            if (hashCode != 83) {
                if (hashCode == 85 && b7.equals("U")) {
                    d(x0Var.c());
                    if (g()) {
                        new StringBuilder(String.valueOf(x0Var.c()).length() + 35);
                        return true;
                    }
                    return true;
                }
            } else if (b7.equals("S")) {
                c(x0Var.c());
                if (g()) {
                    new StringBuilder(String.valueOf(x0Var.c()).length() + 31);
                    return true;
                }
                return true;
            }
            if (g()) {
                new StringBuilder(x0Var.toString().length() + 24);
                return true;
            }
            return true;
        } catch (IOException e6) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e6.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e6.getMessage())) {
                if (e6.getMessage() == null) {
                    Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                    return false;
                }
                throw e6;
            }
            String message = e6.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 53);
            sb.append("Topic operation failed: ");
            sb.append(message);
            sb.append(". Will retry Topic operation.");
            Log.e("FirebaseMessaging", sb.toString());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(Runnable runnable, long j6) {
        this.f11013f.schedule(runnable, j6, TimeUnit.SECONDS);
    }

    com.google.android.gms.tasks.c m(x0 x0Var) {
        this.f11015h.a(x0Var);
        com.google.android.gms.tasks.d dVar = new com.google.android.gms.tasks.d();
        a(x0Var, dVar);
        return dVar.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void n(boolean z6) {
        this.f11014g = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p() {
        if (f()) {
            o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.google.android.gms.tasks.c q(String str) {
        com.google.android.gms.tasks.c m6 = m(x0.f(str));
        p();
        return m6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r() {
        while (true) {
            synchronized (this) {
                try {
                    x0 c7 = this.f11015h.c();
                    if (c7 == null) {
                        g();
                        return true;
                    }
                    if (!k(c7)) {
                        return false;
                    }
                    this.f11015h.e(c7);
                    j(c7);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(long j6) {
        l(new b1(this, this.f11008a, this.f11009b, Math.min(Math.max(30L, j6 + j6), f11007i)), j6);
        n(true);
    }
}
