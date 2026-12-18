package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: d, reason: collision with root package name */
    private static WeakReference f11139d;

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f11140a;

    /* renamed from: b, reason: collision with root package name */
    private u0 f11141b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f11142c;

    private y0(SharedPreferences sharedPreferences, Executor executor) {
        this.f11142c = executor;
        this.f11140a = sharedPreferences;
    }

    public static synchronized y0 b(Context context, Executor executor) {
        y0 y0Var;
        synchronized (y0.class) {
            try {
                WeakReference weakReference = f11139d;
                if (weakReference != null) {
                    y0Var = (y0) weakReference.get();
                } else {
                    y0Var = null;
                }
                if (y0Var == null) {
                    y0 y0Var2 = new y0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                    y0Var2.d();
                    f11139d = new WeakReference(y0Var2);
                    return y0Var2;
                }
                return y0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void d() {
        this.f11141b = u0.d(this.f11140a, "topic_operation_queue", ",", this.f11142c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean a(x0 x0Var) {
        return this.f11141b.b(x0Var.e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized x0 c() {
        return x0.a(this.f11141b.f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean e(x0 x0Var) {
        return this.f11141b.g(x0Var.e());
    }
}
