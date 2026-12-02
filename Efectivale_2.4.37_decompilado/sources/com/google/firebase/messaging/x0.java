package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: d, reason: collision with root package name */
    private static WeakReference f11128d;

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f11129a;

    /* renamed from: b, reason: collision with root package name */
    private t0 f11130b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f11131c;

    private x0(SharedPreferences sharedPreferences, Executor executor) {
        this.f11131c = executor;
        this.f11129a = sharedPreferences;
    }

    public static synchronized x0 a(Context context, Executor executor) {
        x0 x0Var;
        synchronized (x0.class) {
            try {
                WeakReference weakReference = f11128d;
                if (weakReference != null) {
                    x0Var = (x0) weakReference.get();
                } else {
                    x0Var = null;
                }
                if (x0Var == null) {
                    x0 x0Var2 = new x0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                    x0Var2.c();
                    f11128d = new WeakReference(x0Var2);
                    return x0Var2;
                }
                return x0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void c() {
        this.f11130b = t0.c(this.f11129a, "topic_operation_queue", ",", this.f11131c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized w0 b() {
        return w0.a(this.f11130b.e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean d(w0 w0Var) {
        return this.f11130b.f(w0Var.e());
    }
}
