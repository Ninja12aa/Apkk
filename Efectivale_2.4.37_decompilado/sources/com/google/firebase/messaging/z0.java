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
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class z0 {

    /* renamed from: i, reason: collision with root package name */
    private static final long f11139i = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: a, reason: collision with root package name */
    private final Context f11140a;

    /* renamed from: b, reason: collision with root package name */
    private final h0 f11141b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f11142c;

    /* renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f11143d;

    /* renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f11145f;

    /* renamed from: h, reason: collision with root package name */
    private final x0 f11147h;

    /* renamed from: e, reason: collision with root package name */
    private final Map f11144e = new k.a();

    /* renamed from: g, reason: collision with root package name */
    private boolean f11146g = false;

    private z0(FirebaseMessaging firebaseMessaging, h0 h0Var, x0 x0Var, c0 c0Var, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f11143d = firebaseMessaging;
        this.f11141b = h0Var;
        this.f11147h = x0Var;
        this.f11142c = c0Var;
        this.f11140a = context;
        this.f11145f = scheduledExecutorService;
    }

    private static void a(com.google.android.gms.tasks.c cVar) {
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

    private void b(String str) {
        a(this.f11142c.j(this.f11143d.c(), str));
    }

    private void c(String str) {
        a(this.f11142c.k(this.f11143d.c(), str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.google.android.gms.tasks.c d(final FirebaseMessaging firebaseMessaging, final h0 h0Var, final c0 c0Var, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return com.google.android.gms.tasks.f.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.y0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return z0.h(context, scheduledExecutorService, firebaseMessaging, h0Var, c0Var);
            }
        });
    }

    static boolean f() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        if (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ z0 h(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, h0 h0Var, c0 c0Var) {
        return new z0(firebaseMessaging, h0Var, x0.a(context, scheduledExecutorService), c0Var, context, scheduledExecutorService);
    }

    private void i(w0 w0Var) {
        synchronized (this.f11144e) {
            try {
                String e6 = w0Var.e();
                if (!this.f11144e.containsKey(e6)) {
                    return;
                }
                ArrayDeque arrayDeque = (ArrayDeque) this.f11144e.get(e6);
                com.google.android.gms.tasks.d dVar = (com.google.android.gms.tasks.d) arrayDeque.poll();
                if (dVar != null) {
                    dVar.c(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.f11144e.remove(e6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void m() {
        if (!g()) {
            p(0L);
        }
    }

    boolean e() {
        if (this.f11147h.b() != null) {
            return true;
        }
        return false;
    }

    synchronized boolean g() {
        return this.f11146g;
    }

    boolean j(w0 w0Var) {
        try {
            String b7 = w0Var.b();
            int hashCode = b7.hashCode();
            if (hashCode != 83) {
                if (hashCode == 85 && b7.equals("U")) {
                    c(w0Var.c());
                    if (f()) {
                        new StringBuilder(String.valueOf(w0Var.c()).length() + 35);
                        return true;
                    }
                    return true;
                }
            } else if (b7.equals("S")) {
                b(w0Var.c());
                if (f()) {
                    new StringBuilder(String.valueOf(w0Var.c()).length() + 31);
                    return true;
                }
                return true;
            }
            if (f()) {
                new StringBuilder(w0Var.toString().length() + 24);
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
    public void k(Runnable runnable, long j6) {
        this.f11145f.schedule(runnable, j6, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void l(boolean z6) {
        this.f11146g = z6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n() {
        if (e()) {
            m();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        while (true) {
            synchronized (this) {
                try {
                    w0 b7 = this.f11147h.b();
                    if (b7 == null) {
                        f();
                        return true;
                    }
                    if (!j(b7)) {
                        return false;
                    }
                    this.f11147h.d(b7);
                    i(b7);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(long j6) {
        k(new a1(this, this.f11140a, this.f11141b, Math.min(Math.max(30L, j6 + j6), f11139i)), j6);
        l(true);
    }
}
